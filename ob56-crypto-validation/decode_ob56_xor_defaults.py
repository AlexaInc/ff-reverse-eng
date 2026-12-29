#!/usr/bin/env python3
"""Decode the OB56 NetworkCryptologyUtil XOR field-default records.

This is a bounded, artifact-specific reader for metadata v31.  It does not
modify the metadata or infer values from unrelated type indices.
"""
from __future__ import annotations

import mmap
import struct
from pathlib import Path

METADATA = Path('/home/user/ff_ob56/full/meta/assets/bin/Data/Managed/Metadata/global-metadata.dat')
SECTION_NAMES = [
    'stringLiteral', 'stringLiteralData', 'string', 'events', 'properties',
    'methods', 'parameterDefaultValues', 'fieldDefaultValues',
    'fieldAndParameterDefaultValueData', 'fieldMarshaledSizes', 'parameters',
    'fields', 'genericParameters', 'genericParameterConstraints',
    'genericContainers', 'nestedTypes', 'interfaces', 'vtableMethods',
    'interfaceOffsets', 'typeDefinitions', 'images', 'assemblies', 'fieldRefs',
    'referencedAssemblies', 'attributeData', 'attributeDataRange',
    'unresolvedVirtualCallParameterTypes', 'unresolvedVirtualCallParameterRanges',
    'windowsRuntimeTypeNames', 'windowsRuntimeStrings', 'exportedTypeDefinitions',
]


def compressed_u32(data: bytes, offset: int) -> tuple[int, int]:
    first = data[offset]
    offset += 1
    if first & 0x80 == 0:
        return first, offset
    if first & 0xC0 == 0x80:
        return ((first & ~0x80) << 8) | data[offset], offset + 1
    if first & 0xE0 == 0xC0:
        value = ((first & ~0xC0) << 24) | (data[offset] << 16) | (data[offset + 1] << 8) | data[offset + 2]
        return value, offset + 3
    if first == 0xF0:
        return struct.unpack_from('<I', data, offset)[0], offset + 4
    if first == 0xFE:
        return 0xFFFFFFFE, offset
    if first == 0xFF:
        return 0xFFFFFFFF, offset
    raise ValueError(f'invalid compressed integer prefix {first:#x} at {offset - 1}')


def compressed_i32(data: bytes, offset: int) -> tuple[int, int]:
    encoded, offset = compressed_u32(data, offset)
    if encoded == 0xFFFFFFFF:
        return -0x80000000, offset
    negative = encoded & 1
    encoded >>= 1
    return (-(encoded + 1) if negative else encoded), offset


def main():
    with METADATA.open('rb') as file:
        metadata = mmap.mmap(file.fileno(), 0, access=mmap.ACCESS_READ)
        magic, version = struct.unpack_from('<Ii', metadata, 0)
        assert magic == 0xFAB11BAF and version == 31, (hex(magic), version)
        sections = {name: struct.unpack_from('<Ii', metadata, 8 + i * 8)
                    for i, name in enumerate(SECTION_NAMES)}
        string_offset, string_size = sections['string']
        fields_offset, _ = sections['fields']
        types_offset, types_size = sections['typeDefinitions']
        defaults_offset, defaults_size = sections['fieldDefaultValues']
        data_offset, data_size = sections['fieldAndParameterDefaultValueData']
        assert types_size % 88 == 0 and defaults_size % 12 == 0

        def string(index: int) -> str:
            assert 0 <= index < string_size
            end = metadata.find(b'\0', string_offset + index, string_offset + string_size)
            return metadata[string_offset + index:end].decode('utf-8', 'replace')

        type_index = 39157
        type_record = types_offset + type_index * 88
        name_index, namespace_index = struct.unpack_from('<II', metadata, type_record)
        field_start = struct.unpack_from('<i', metadata, type_record + 32)[0]
        field_count = struct.unpack_from('<8H', metadata, type_record + 64)[2]
        fields = {}
        for local_index in range(field_count):
            record = fields_offset + (field_start + local_index) * 12
            field_name_index, field_type_index, token = struct.unpack_from('<III', metadata, record)
            fields[field_start + local_index] = (string(field_name_index), field_type_index, token)

        records = {}
        for offset in range(0, defaults_size, 12):
            field_index, default_type_index, data_index = struct.unpack_from('<iii', metadata, defaults_offset + offset)
            if field_index in fields:
                records[field_index] = (offset, default_type_index, data_index)

        print(string(namespace_index) + '.' + string(name_index))
        for field_index, (field_name, field_type_index, token) in sorted(fields.items()):
            if field_index not in records:
                print(f'  {field_name}: no field-default record')
                continue
            record_offset, default_type_index, data_index = records[field_index]
            start = data_offset + data_index
            if default_type_index == 38947:  # compressed I4 in this artifact
                value, end = compressed_i32(metadata, start)
                encoding = f'compressed-I4[{end - start}]'
            elif default_type_index == 71522:  # compressed U4 in this artifact
                value, end = compressed_u32(metadata, start)
                encoding = f'compressed-U4[{end - start}]'
            elif default_type_index == 71546:  # raw U8
                value = struct.unpack_from('<Q', metadata, start)[0]
                end = start + 8
                encoding = 'raw-U8[8]'
            else:
                print(f'  {field_name}: unsupported default typeIndex {default_type_index}')
                continue
            assert end <= data_offset + data_size
            print(f'  {field_name}: {value:#x} ({value}) typeIndex={default_type_index} '
                  f'dataIndex={data_index} recordOffset={record_offset} {encoding}')


if __name__ == '__main__':
    main()
