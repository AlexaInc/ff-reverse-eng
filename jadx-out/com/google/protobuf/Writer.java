package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
interface Writer {

    public enum FieldOrder {
        ASCENDING,
        DESCENDING
    }

    com.google.protobuf.Writer.FieldOrder fieldOrder();

    void writeBool(int i9, boolean z9) throws java.io.IOException;

    void writeBoolList(int i9, java.util.List<java.lang.Boolean> list, boolean z9) throws java.io.IOException;

    void writeBytes(int i9, com.google.protobuf.ByteString byteString) throws java.io.IOException;

    void writeBytesList(int i9, java.util.List<com.google.protobuf.ByteString> list) throws java.io.IOException;

    void writeDouble(int i9, double d9) throws java.io.IOException;

    void writeDoubleList(int i9, java.util.List<java.lang.Double> list, boolean z9) throws java.io.IOException;

    @java.lang.Deprecated
    void writeEndGroup(int i9) throws java.io.IOException;

    void writeEnum(int i9, int i10) throws java.io.IOException;

    void writeEnumList(int i9, java.util.List<java.lang.Integer> list, boolean z9) throws java.io.IOException;

    void writeFixed32(int i9, int i10) throws java.io.IOException;

    void writeFixed32List(int i9, java.util.List<java.lang.Integer> list, boolean z9) throws java.io.IOException;

    void writeFixed64(int i9, long j9) throws java.io.IOException;

    void writeFixed64List(int i9, java.util.List<java.lang.Long> list, boolean z9) throws java.io.IOException;

    void writeFloat(int i9, float f9) throws java.io.IOException;

    void writeFloatList(int i9, java.util.List<java.lang.Float> list, boolean z9) throws java.io.IOException;

    @java.lang.Deprecated
    void writeGroup(int i9, java.lang.Object obj) throws java.io.IOException;

    @java.lang.Deprecated
    void writeGroup(int i9, java.lang.Object obj, com.google.protobuf.Schema schema) throws java.io.IOException;

    @java.lang.Deprecated
    void writeGroupList(int i9, java.util.List<?> list) throws java.io.IOException;

    @java.lang.Deprecated
    void writeGroupList(int i9, java.util.List<?> list, com.google.protobuf.Schema schema) throws java.io.IOException;

    void writeInt32(int i9, int i10) throws java.io.IOException;

    void writeInt32List(int i9, java.util.List<java.lang.Integer> list, boolean z9) throws java.io.IOException;

    void writeInt64(int i9, long j9) throws java.io.IOException;

    void writeInt64List(int i9, java.util.List<java.lang.Long> list, boolean z9) throws java.io.IOException;

    <K, V> void writeMap(int i9, com.google.protobuf.MapEntryLite.Metadata<K, V> metadata, java.util.Map<K, V> map) throws java.io.IOException;

    void writeMessage(int i9, java.lang.Object obj) throws java.io.IOException;

    void writeMessage(int i9, java.lang.Object obj, com.google.protobuf.Schema schema) throws java.io.IOException;

    void writeMessageList(int i9, java.util.List<?> list) throws java.io.IOException;

    void writeMessageList(int i9, java.util.List<?> list, com.google.protobuf.Schema schema) throws java.io.IOException;

    void writeMessageSetItem(int i9, java.lang.Object obj) throws java.io.IOException;

    void writeSFixed32(int i9, int i10) throws java.io.IOException;

    void writeSFixed32List(int i9, java.util.List<java.lang.Integer> list, boolean z9) throws java.io.IOException;

    void writeSFixed64(int i9, long j9) throws java.io.IOException;

    void writeSFixed64List(int i9, java.util.List<java.lang.Long> list, boolean z9) throws java.io.IOException;

    void writeSInt32(int i9, int i10) throws java.io.IOException;

    void writeSInt32List(int i9, java.util.List<java.lang.Integer> list, boolean z9) throws java.io.IOException;

    void writeSInt64(int i9, long j9) throws java.io.IOException;

    void writeSInt64List(int i9, java.util.List<java.lang.Long> list, boolean z9) throws java.io.IOException;

    @java.lang.Deprecated
    void writeStartGroup(int i9) throws java.io.IOException;

    void writeString(int i9, java.lang.String str) throws java.io.IOException;

    void writeStringList(int i9, java.util.List<java.lang.String> list) throws java.io.IOException;

    void writeUInt32(int i9, int i10) throws java.io.IOException;

    void writeUInt32List(int i9, java.util.List<java.lang.Integer> list, boolean z9) throws java.io.IOException;

    void writeUInt64(int i9, long j9) throws java.io.IOException;

    void writeUInt64List(int i9, java.util.List<java.lang.Long> list, boolean z9) throws java.io.IOException;
}
