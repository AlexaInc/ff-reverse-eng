package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class CodedInputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    private static volatile int defaultRecursionLimit = 100;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    com.google.protobuf.CodedInputStreamReader wrapper;

    private static final class ArrayDecoder extends com.google.protobuf.CodedInputStream {
        private final byte[] buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private int limit;
        private int pos;
        private int startPos;

        private void recomputeBufferSizeAfterLimit() {
            int i9 = this.limit + this.bufferSizeAfterLimit;
            this.limit = i9;
            int i10 = i9 - this.startPos;
            int i11 = this.currentLimit;
            if (i10 <= i11) {
                this.bufferSizeAfterLimit = 0;
                return;
            }
            int i12 = i10 - i11;
            this.bufferSizeAfterLimit = i12;
            this.limit = i9 - i12;
        }

        private void skipRawVarint() throws java.io.IOException {
            if (this.limit - this.pos >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.buffer;
                int i10 = this.pos;
                this.pos = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != i9) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z9) {
            this.enableAliasing = z9;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i9 = this.currentLimit;
            if (i9 == Integer.MAX_VALUE) {
                return -1;
            }
            return i9 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.pos - this.startPos;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return this.pos == this.limit;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i9) {
            this.currentLimit = i9;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (i9 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i9 + getTotalBytesRead();
            if (totalBytesRead < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.parseFailure();
            }
            int i10 = this.currentLimit;
            if (totalBytesRead > i10) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = totalBytesRead;
            recomputeBufferSizeAfterLimit();
            return i10;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                int i9 = this.limit;
                int i10 = this.pos;
                if (readRawVarint32 <= i9 - i10) {
                    java.nio.ByteBuffer wrap = (this.immutable || !this.enableAliasing) ? java.nio.ByteBuffer.wrap(java.util.Arrays.copyOfRange(this.buffer, i10, i10 + readRawVarint32)) : java.nio.ByteBuffer.wrap(this.buffer, i10, readRawVarint32).slice();
                    this.pos += readRawVarint32;
                    return wrap;
                }
            }
            if (readRawVarint32 == 0) {
                return com.google.protobuf.Internal.EMPTY_BYTE_BUFFER;
            }
            if (readRawVarint32 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public com.google.protobuf.ByteString readBytes() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                int i9 = this.limit;
                int i10 = this.pos;
                if (readRawVarint32 <= i9 - i10) {
                    com.google.protobuf.ByteString wrap = (this.immutable && this.enableAliasing) ? com.google.protobuf.ByteString.wrap(this.buffer, i10, readRawVarint32) : com.google.protobuf.ByteString.copyFrom(this.buffer, i10, readRawVarint32);
                    this.pos += readRawVarint32;
                    return wrap;
                }
            }
            return readRawVarint32 == 0 ? com.google.protobuf.ByteString.EMPTY : com.google.protobuf.ByteString.wrap(readRawBytes(readRawVarint32));
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i9, com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(pushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            int i9 = this.pos;
            if (i9 == this.limit) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.buffer;
            this.pos = i9 + 1;
            return bArr[i9];
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i9) throws java.io.IOException {
            if (i9 > 0) {
                int i10 = this.limit;
                int i11 = this.pos;
                if (i9 <= i10 - i11) {
                    int i12 = i9 + i11;
                    this.pos = i12;
                    return java.util.Arrays.copyOfRange(this.buffer, i11, i12);
                }
            }
            if (i9 > 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (i9 == 0) {
                return com.google.protobuf.Internal.EMPTY_BYTE_ARRAY;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            int i9 = this.pos;
            if (this.limit - i9 < 4) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.buffer;
            this.pos = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            int i9 = this.pos;
            if (this.limit - i9 < 8) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.buffer;
            this.pos = i9 + 8;
            return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws java.io.IOException {
            int i9;
            int i10 = this.pos;
            int i11 = this.limit;
            if (i11 != i10) {
                byte[] bArr = this.buffer;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.pos = i12;
                    return b9;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b9;
                    if (i14 < 0) {
                        i9 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            i9 = i16 ^ 16256;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                i9 = (-2080896) ^ i18;
                            } else {
                                i15 = i10 + 5;
                                byte b10 = bArr[i17];
                                int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i17 = i10 + 6;
                                    if (bArr[i15] < 0) {
                                        i15 = i10 + 7;
                                        if (bArr[i17] < 0) {
                                            i17 = i10 + 8;
                                            if (bArr[i15] < 0) {
                                                i15 = i10 + 9;
                                                if (bArr[i17] < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i15] >= 0) {
                                                        i13 = i20;
                                                        i9 = i19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i19;
                                }
                                i9 = i19;
                            }
                            i13 = i17;
                        }
                        i13 = i15;
                    }
                    this.pos = i13;
                    return i9;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws java.io.IOException {
            long j9;
            long j10;
            long j11;
            long j12;
            int i9 = this.pos;
            int i10 = this.limit;
            if (i10 != i9) {
                byte[] bArr = this.buffer;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.pos = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        j9 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            j9 = i15 ^ 16256;
                            i12 = i14;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                j12 = (-2080896) ^ i17;
                            } else {
                                long j13 = i17;
                                i12 = i9 + 5;
                                long j14 = j13 ^ (bArr[i16] << 28);
                                if (j14 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    i16 = i9 + 6;
                                    long j15 = j14 ^ (bArr[i12] << 35);
                                    if (j15 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        i12 = i9 + 7;
                                        j14 = j15 ^ (bArr[i16] << 42);
                                        if (j14 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            i16 = i9 + 8;
                                            j15 = j14 ^ (bArr[i12] << 49);
                                            if (j15 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                i12 = i9 + 9;
                                                long j16 = (j15 ^ (bArr[i16] << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    int i18 = i9 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i12 = i18;
                                                    }
                                                }
                                                j9 = j16;
                                            }
                                        }
                                    }
                                    j12 = j10 ^ j15;
                                }
                                j9 = j11 ^ j14;
                            }
                            i12 = i16;
                            j9 = j12;
                        }
                    }
                    this.pos = i12;
                    return j9;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((readRawByte() & 128) == 0) {
                    return j9;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                int i9 = this.limit;
                int i10 = this.pos;
                if (readRawVarint32 <= i9 - i10) {
                    java.lang.String str = new java.lang.String(this.buffer, i10, readRawVarint32, com.google.protobuf.Internal.UTF_8);
                    this.pos += readRawVarint32;
                    return str;
                }
            }
            if (readRawVarint32 == 0) {
                return "";
            }
            if (readRawVarint32 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                int i9 = this.limit;
                int i10 = this.pos;
                if (readRawVarint32 <= i9 - i10) {
                    java.lang.String decodeUtf8 = com.google.protobuf.Utf8.decodeUtf8(this.buffer, i10, readRawVarint32);
                    this.pos += readRawVarint32;
                    return decodeUtf8;
                }
            }
            if (readRawVarint32 == 0) {
                return "";
            }
            if (readRawVarint32 <= 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int readRawVarint32 = readRawVarint32();
            this.lastTag = readRawVarint32;
            if (com.google.protobuf.WireFormat.getTagFieldNumber(readRawVarint32) != 0) {
                return this.lastTag;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(int i9, com.google.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(i9, builder, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag));
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i9) throws java.io.IOException {
            if (i9 >= 0) {
                int i10 = this.limit;
                int i11 = this.pos;
                if (i9 <= i10 - i11) {
                    this.pos = i11 + i9;
                    return;
                }
            }
            if (i9 >= 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
        }

        private ArrayDecoder(byte[] bArr, int i9, int i10, boolean z9) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = bArr;
            this.limit = i10 + i9;
            this.pos = i9;
            this.startPos = i9;
            this.immutable = z9;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag, codedOutputStream));
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readGroup(int i9, com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
            return parsePartialFrom;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                long readInt64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeUInt64NoTag(readInt64);
                return true;
            }
            if (tagWireType == 1) {
                long readRawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed64NoTag(readRawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                com.google.protobuf.ByteString readBytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeBytesNoTag(readBytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i9);
                skipMessage(codedOutputStream);
                int makeTag = com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4);
                checkLastTagWas(makeTag);
                codedOutputStream.writeUInt32NoTag(makeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int readRawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed32NoTag(readRawLittleEndian32);
                return true;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readMessage(com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() == 0) {
                popLimit(pushLimit);
                return parsePartialFrom;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class IterableDirectByteBufferDecoder extends com.google.protobuf.CodedInputStream {
        private int bufferSizeAfterCurrentLimit;
        private long currentAddress;
        private java.nio.ByteBuffer currentByteBuffer;
        private long currentByteBufferLimit;
        private long currentByteBufferPos;
        private long currentByteBufferStartPos;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private final java.lang.Iterable<java.nio.ByteBuffer> input;
        private final java.util.Iterator<java.nio.ByteBuffer> iterator;
        private int lastTag;
        private int startOffset;
        private int totalBufferSize;
        private int totalBytesRead;

        private long currentRemaining() {
            return this.currentByteBufferLimit - this.currentByteBufferPos;
        }

        private void getNextByteBuffer() throws com.google.protobuf.InvalidProtocolBufferException {
            if (!this.iterator.hasNext()) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            tryGetNextByteBuffer();
        }

        private void readRawBytesTo(byte[] bArr, int i9, int i10) throws java.io.IOException {
            if (i10 < 0 || i10 > remaining()) {
                if (i10 > 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
                if (i10 != 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
                }
                return;
            }
            int i11 = i10;
            while (i11 > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int min = java.lang.Math.min(i11, (int) currentRemaining());
                long j9 = min;
                com.google.protobuf.UnsafeUtil.copyMemory(this.currentByteBufferPos, bArr, (i10 - i11) + i9, j9);
                i11 -= min;
                this.currentByteBufferPos += j9;
            }
        }

        private void recomputeBufferSizeAfterLimit() {
            int i9 = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
            this.totalBufferSize = i9;
            int i10 = i9 - this.startOffset;
            int i11 = this.currentLimit;
            if (i10 <= i11) {
                this.bufferSizeAfterCurrentLimit = 0;
                return;
            }
            int i12 = i10 - i11;
            this.bufferSizeAfterCurrentLimit = i12;
            this.totalBufferSize = i9 - i12;
        }

        private int remaining() {
            return (int) (((this.totalBufferSize - this.totalBytesRead) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
        }

        private void skipRawVarint() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private java.nio.ByteBuffer slice(int i9, int i10) throws java.io.IOException {
            int position = this.currentByteBuffer.position();
            int limit = this.currentByteBuffer.limit();
            java.nio.ByteBuffer byteBuffer = this.currentByteBuffer;
            try {
                try {
                    byteBuffer.position(i9);
                    byteBuffer.limit(i10);
                    return this.currentByteBuffer.slice();
                } catch (java.lang.IllegalArgumentException unused) {
                    throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                byteBuffer.position(position);
                byteBuffer.limit(limit);
            }
        }

        private void tryGetNextByteBuffer() {
            java.nio.ByteBuffer next = this.iterator.next();
            this.currentByteBuffer = next;
            this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
            long position = next.position();
            this.currentByteBufferPos = position;
            this.currentByteBufferStartPos = position;
            this.currentByteBufferLimit = this.currentByteBuffer.limit();
            long addressOffset = com.google.protobuf.UnsafeUtil.addressOffset(this.currentByteBuffer);
            this.currentAddress = addressOffset;
            this.currentByteBufferPos += addressOffset;
            this.currentByteBufferStartPos += addressOffset;
            this.currentByteBufferLimit += addressOffset;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != i9) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z9) {
            this.enableAliasing = z9;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i9 = this.currentLimit;
            if (i9 == Integer.MAX_VALUE) {
                return -1;
            }
            return i9 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (((this.totalBytesRead - this.startOffset) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return (((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos == ((long) this.totalBufferSize);
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i9) {
            this.currentLimit = i9;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (i9 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i9 + getTotalBytesRead();
            int i10 = this.currentLimit;
            if (totalBytesRead > i10) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = totalBytesRead;
            recomputeBufferSizeAfterLimit();
            return i10;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                long j9 = readRawVarint32;
                if (j9 <= currentRemaining()) {
                    if (this.immutable || !this.enableAliasing) {
                        byte[] bArr = new byte[readRawVarint32];
                        com.google.protobuf.UnsafeUtil.copyMemory(this.currentByteBufferPos, bArr, 0L, j9);
                        this.currentByteBufferPos += j9;
                        return java.nio.ByteBuffer.wrap(bArr);
                    }
                    long j10 = this.currentByteBufferPos + j9;
                    this.currentByteBufferPos = j10;
                    long j11 = this.currentAddress;
                    return slice((int) ((j10 - j11) - j9), (int) (j10 - j11));
                }
            }
            if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
                byte[] bArr2 = new byte[readRawVarint32];
                readRawBytesTo(bArr2, 0, readRawVarint32);
                return java.nio.ByteBuffer.wrap(bArr2);
            }
            if (readRawVarint32 == 0) {
                return com.google.protobuf.Internal.EMPTY_BYTE_BUFFER;
            }
            if (readRawVarint32 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public com.google.protobuf.ByteString readBytes() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                long j9 = readRawVarint32;
                long j10 = this.currentByteBufferLimit;
                long j11 = this.currentByteBufferPos;
                if (j9 <= j10 - j11) {
                    if (this.immutable && this.enableAliasing) {
                        int i9 = (int) (j11 - this.currentAddress);
                        com.google.protobuf.ByteString wrap = com.google.protobuf.ByteString.wrap(slice(i9, readRawVarint32 + i9));
                        this.currentByteBufferPos += j9;
                        return wrap;
                    }
                    byte[] bArr = new byte[readRawVarint32];
                    com.google.protobuf.UnsafeUtil.copyMemory(j11, bArr, 0L, j9);
                    this.currentByteBufferPos += j9;
                    return com.google.protobuf.ByteString.wrap(bArr);
                }
            }
            if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
                if (readRawVarint32 == 0) {
                    return com.google.protobuf.ByteString.EMPTY;
                }
                if (readRawVarint32 < 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
                }
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.immutable || !this.enableAliasing) {
                byte[] bArr2 = new byte[readRawVarint32];
                readRawBytesTo(bArr2, 0, readRawVarint32);
                return com.google.protobuf.ByteString.wrap(bArr2);
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (readRawVarint32 > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int min = java.lang.Math.min(readRawVarint32, (int) currentRemaining());
                int i10 = (int) (this.currentByteBufferPos - this.currentAddress);
                arrayList.add(com.google.protobuf.ByteString.wrap(slice(i10, i10 + min)));
                readRawVarint32 -= min;
                this.currentByteBufferPos += min;
            }
            return com.google.protobuf.ByteString.copyFrom(arrayList);
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i9, com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(pushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            if (currentRemaining() == 0) {
                getNextByteBuffer();
            }
            long j9 = this.currentByteBufferPos;
            this.currentByteBufferPos = 1 + j9;
            return com.google.protobuf.UnsafeUtil.getByte(j9);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i9) throws java.io.IOException {
            if (i9 >= 0) {
                long j9 = i9;
                if (j9 <= currentRemaining()) {
                    byte[] bArr = new byte[i9];
                    com.google.protobuf.UnsafeUtil.copyMemory(this.currentByteBufferPos, bArr, 0L, j9);
                    this.currentByteBufferPos += j9;
                    return bArr;
                }
            }
            if (i9 >= 0 && i9 <= remaining()) {
                byte[] bArr2 = new byte[i9];
                readRawBytesTo(bArr2, 0, i9);
                return bArr2;
            }
            if (i9 > 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (i9 == 0) {
                return com.google.protobuf.Internal.EMPTY_BYTE_ARRAY;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            if (currentRemaining() < 4) {
                return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
            }
            long j9 = this.currentByteBufferPos;
            this.currentByteBufferPos = 4 + j9;
            return ((com.google.protobuf.UnsafeUtil.getByte(j9 + 3) & 255) << 24) | (com.google.protobuf.UnsafeUtil.getByte(j9) & 255) | ((com.google.protobuf.UnsafeUtil.getByte(1 + j9) & 255) << 8) | ((com.google.protobuf.UnsafeUtil.getByte(2 + j9) & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            if (currentRemaining() < 8) {
                return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24) | ((readRawByte() & 255) << 32) | ((readRawByte() & 255) << 40) | ((readRawByte() & 255) << 48) | ((readRawByte() & 255) << 56);
            }
            this.currentByteBufferPos = 8 + this.currentByteBufferPos;
            return ((com.google.protobuf.UnsafeUtil.getByte(r0 + 7) & 255) << 56) | ((com.google.protobuf.UnsafeUtil.getByte(6 + r0) & 255) << 48) | ((com.google.protobuf.UnsafeUtil.getByte(4 + r0) & 255) << 32) | ((com.google.protobuf.UnsafeUtil.getByte(2 + r0) & 255) << 16) | (com.google.protobuf.UnsafeUtil.getByte(r0) & 255) | ((com.google.protobuf.UnsafeUtil.getByte(1 + r0) & 255) << 8) | ((com.google.protobuf.UnsafeUtil.getByte(3 + r0) & 255) << 24) | ((com.google.protobuf.UnsafeUtil.getByte(5 + r0) & 255) << 40);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws java.io.IOException {
            int i9;
            long j9 = this.currentByteBufferPos;
            if (this.currentByteBufferLimit != j9) {
                long j10 = j9 + 1;
                byte b9 = com.google.protobuf.UnsafeUtil.getByte(j9);
                if (b9 >= 0) {
                    this.currentByteBufferPos++;
                    return b9;
                }
                if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                    long j11 = 2 + j9;
                    int i10 = (com.google.protobuf.UnsafeUtil.getByte(j10) << 7) ^ b9;
                    if (i10 < 0) {
                        i9 = i10 ^ (-128);
                    } else {
                        long j12 = 3 + j9;
                        int i11 = (com.google.protobuf.UnsafeUtil.getByte(j11) << 14) ^ i10;
                        if (i11 >= 0) {
                            i9 = i11 ^ 16256;
                        } else {
                            long j13 = 4 + j9;
                            int i12 = i11 ^ (com.google.protobuf.UnsafeUtil.getByte(j12) << 21);
                            if (i12 < 0) {
                                i9 = (-2080896) ^ i12;
                            } else {
                                j12 = 5 + j9;
                                byte b10 = com.google.protobuf.UnsafeUtil.getByte(j13);
                                int i13 = (i12 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    j13 = 6 + j9;
                                    if (com.google.protobuf.UnsafeUtil.getByte(j12) < 0) {
                                        j12 = 7 + j9;
                                        if (com.google.protobuf.UnsafeUtil.getByte(j13) < 0) {
                                            j13 = 8 + j9;
                                            if (com.google.protobuf.UnsafeUtil.getByte(j12) < 0) {
                                                j12 = 9 + j9;
                                                if (com.google.protobuf.UnsafeUtil.getByte(j13) < 0) {
                                                    long j14 = j9 + 10;
                                                    if (com.google.protobuf.UnsafeUtil.getByte(j12) >= 0) {
                                                        i9 = i13;
                                                        j11 = j14;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i13;
                                }
                                i9 = i13;
                            }
                            j11 = j13;
                        }
                        j11 = j12;
                    }
                    this.currentByteBufferPos = j11;
                    return i9;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws java.io.IOException {
            long j9;
            long j10;
            long j11;
            long j12 = this.currentByteBufferPos;
            if (this.currentByteBufferLimit != j12) {
                long j13 = j12 + 1;
                byte b9 = com.google.protobuf.UnsafeUtil.getByte(j12);
                if (b9 >= 0) {
                    this.currentByteBufferPos++;
                    return b9;
                }
                if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                    long j14 = 2 + j12;
                    int i9 = (com.google.protobuf.UnsafeUtil.getByte(j13) << 7) ^ b9;
                    if (i9 < 0) {
                        j9 = i9 ^ (-128);
                    } else {
                        long j15 = 3 + j12;
                        int i10 = (com.google.protobuf.UnsafeUtil.getByte(j14) << 14) ^ i9;
                        if (i10 >= 0) {
                            j9 = i10 ^ 16256;
                            j14 = j15;
                        } else {
                            long j16 = 4 + j12;
                            int i11 = i10 ^ (com.google.protobuf.UnsafeUtil.getByte(j15) << 21);
                            if (i11 < 0) {
                                j9 = (-2080896) ^ i11;
                                j14 = j16;
                            } else {
                                long j17 = 5 + j12;
                                long j18 = (com.google.protobuf.UnsafeUtil.getByte(j16) << 28) ^ i11;
                                if (j18 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    long j19 = 6 + j12;
                                    long j20 = j18 ^ (com.google.protobuf.UnsafeUtil.getByte(j17) << 35);
                                    if (j20 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        j17 = 7 + j12;
                                        j18 = j20 ^ (com.google.protobuf.UnsafeUtil.getByte(j19) << 42);
                                        if (j18 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j12;
                                            j20 = j18 ^ (com.google.protobuf.UnsafeUtil.getByte(j17) << 49);
                                            if (j20 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                j17 = 9 + j12;
                                                long j21 = (j20 ^ (com.google.protobuf.UnsafeUtil.getByte(j19) << 56)) ^ 71499008037633920L;
                                                if (j21 < 0) {
                                                    long j22 = j12 + 10;
                                                    if (com.google.protobuf.UnsafeUtil.getByte(j17) >= 0) {
                                                        j14 = j22;
                                                        j9 = j21;
                                                    }
                                                } else {
                                                    j9 = j21;
                                                    j14 = j17;
                                                }
                                            }
                                        }
                                    }
                                    j9 = j10 ^ j20;
                                    j14 = j19;
                                }
                                j9 = j11 ^ j18;
                                j14 = j17;
                            }
                        }
                    }
                    this.currentByteBufferPos = j14;
                    return j9;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((readRawByte() & 128) == 0) {
                    return j9;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                long j9 = readRawVarint32;
                long j10 = this.currentByteBufferLimit;
                long j11 = this.currentByteBufferPos;
                if (j9 <= j10 - j11) {
                    byte[] bArr = new byte[readRawVarint32];
                    com.google.protobuf.UnsafeUtil.copyMemory(j11, bArr, 0L, j9);
                    java.lang.String str = new java.lang.String(bArr, com.google.protobuf.Internal.UTF_8);
                    this.currentByteBufferPos += j9;
                    return str;
                }
            }
            if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
                byte[] bArr2 = new byte[readRawVarint32];
                readRawBytesTo(bArr2, 0, readRawVarint32);
                return new java.lang.String(bArr2, com.google.protobuf.Internal.UTF_8);
            }
            if (readRawVarint32 == 0) {
                return "";
            }
            if (readRawVarint32 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                long j9 = readRawVarint32;
                long j10 = this.currentByteBufferLimit;
                long j11 = this.currentByteBufferPos;
                if (j9 <= j10 - j11) {
                    java.lang.String decodeUtf8 = com.google.protobuf.Utf8.decodeUtf8(this.currentByteBuffer, (int) (j11 - this.currentByteBufferStartPos), readRawVarint32);
                    this.currentByteBufferPos += j9;
                    return decodeUtf8;
                }
            }
            if (readRawVarint32 >= 0 && readRawVarint32 <= remaining()) {
                byte[] bArr = new byte[readRawVarint32];
                readRawBytesTo(bArr, 0, readRawVarint32);
                return com.google.protobuf.Utf8.decodeUtf8(bArr, 0, readRawVarint32);
            }
            if (readRawVarint32 == 0) {
                return "";
            }
            if (readRawVarint32 <= 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int readRawVarint32 = readRawVarint32();
            this.lastTag = readRawVarint32;
            if (com.google.protobuf.WireFormat.getTagFieldNumber(readRawVarint32) != 0) {
                return this.lastTag;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(int i9, com.google.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(i9, builder, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startOffset = (int) ((this.totalBytesRead + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag));
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i9) throws java.io.IOException {
            if (i9 < 0 || i9 > ((this.totalBufferSize - this.totalBytesRead) - this.currentByteBufferPos) + this.currentByteBufferStartPos) {
                if (i9 >= 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            while (i9 > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int min = java.lang.Math.min(i9, (int) currentRemaining());
                i9 -= min;
                this.currentByteBufferPos += min;
            }
        }

        private IterableDirectByteBufferDecoder(java.lang.Iterable<java.nio.ByteBuffer> iterable, int i9, boolean z9) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.totalBufferSize = i9;
            this.input = iterable;
            this.iterator = iterable.iterator();
            this.immutable = z9;
            this.totalBytesRead = 0;
            this.startOffset = 0;
            if (i9 != 0) {
                tryGetNextByteBuffer();
                return;
            }
            this.currentByteBuffer = com.google.protobuf.Internal.EMPTY_BYTE_BUFFER;
            this.currentByteBufferPos = 0L;
            this.currentByteBufferStartPos = 0L;
            this.currentByteBufferLimit = 0L;
            this.currentAddress = 0L;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag, codedOutputStream));
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readGroup(int i9, com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
            return parsePartialFrom;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                long readInt64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeUInt64NoTag(readInt64);
                return true;
            }
            if (tagWireType == 1) {
                long readRawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed64NoTag(readRawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                com.google.protobuf.ByteString readBytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeBytesNoTag(readBytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i9);
                skipMessage(codedOutputStream);
                int makeTag = com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4);
                checkLastTagWas(makeTag);
                codedOutputStream.writeUInt32NoTag(makeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int readRawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed32NoTag(readRawLittleEndian32);
                return true;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readMessage(com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() == 0) {
                popLimit(pushLimit);
                return parsePartialFrom;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class StreamDecoder extends com.google.protobuf.CodedInputStream {
        private final byte[] buffer;
        private int bufferSize;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private final java.io.InputStream input;
        private int lastTag;
        private int pos;
        private com.google.protobuf.CodedInputStream.StreamDecoder.RefillCallback refillCallback;
        private int totalBytesRetired;

        private interface RefillCallback {
            void onRefill();
        }

        private class SkippedDataSink implements com.google.protobuf.CodedInputStream.StreamDecoder.RefillCallback {
            private java.io.ByteArrayOutputStream byteArrayStream;
            private int lastPos;

            private SkippedDataSink() {
                this.lastPos = com.google.protobuf.CodedInputStream.StreamDecoder.this.pos;
            }

            java.nio.ByteBuffer getSkippedData() {
                java.io.ByteArrayOutputStream byteArrayOutputStream = this.byteArrayStream;
                if (byteArrayOutputStream == null) {
                    return java.nio.ByteBuffer.wrap(com.google.protobuf.CodedInputStream.StreamDecoder.this.buffer, this.lastPos, com.google.protobuf.CodedInputStream.StreamDecoder.this.pos - this.lastPos);
                }
                byteArrayOutputStream.write(com.google.protobuf.CodedInputStream.StreamDecoder.this.buffer, this.lastPos, com.google.protobuf.CodedInputStream.StreamDecoder.this.pos);
                return java.nio.ByteBuffer.wrap(this.byteArrayStream.toByteArray());
            }

            @Override // com.google.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.byteArrayStream == null) {
                    this.byteArrayStream = new java.io.ByteArrayOutputStream();
                }
                this.byteArrayStream.write(com.google.protobuf.CodedInputStream.StreamDecoder.this.buffer, this.lastPos, com.google.protobuf.CodedInputStream.StreamDecoder.this.pos - this.lastPos);
                this.lastPos = 0;
            }
        }

        private static int available(java.io.InputStream inputStream) throws java.io.IOException {
            try {
                return inputStream.available();
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                e9.setThrownFromInputStream();
                throw e9;
            }
        }

        private static int read(java.io.InputStream inputStream, byte[] bArr, int i9, int i10) throws java.io.IOException {
            try {
                return inputStream.read(bArr, i9, i10);
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                e9.setThrownFromInputStream();
                throw e9;
            }
        }

        private com.google.protobuf.ByteString readBytesSlowPath(int i9) throws java.io.IOException {
            byte[] readRawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(i9);
            if (readRawBytesSlowPathOneChunk != null) {
                return com.google.protobuf.ByteString.copyFrom(readRawBytesSlowPathOneChunk);
            }
            int i10 = this.pos;
            int i11 = this.bufferSize;
            int i12 = i11 - i10;
            this.totalBytesRetired += i11;
            this.pos = 0;
            this.bufferSize = 0;
            java.util.List<byte[]> readRawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(i9 - i12);
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.buffer, i10, bArr, 0, i12);
            for (byte[] bArr2 : readRawBytesSlowPathRemainingChunks) {
                java.lang.System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
                i12 += bArr2.length;
            }
            return com.google.protobuf.ByteString.wrap(bArr);
        }

        private byte[] readRawBytesSlowPath(int i9, boolean z9) throws java.io.IOException {
            byte[] readRawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(i9);
            if (readRawBytesSlowPathOneChunk != null) {
                return z9 ? (byte[]) readRawBytesSlowPathOneChunk.clone() : readRawBytesSlowPathOneChunk;
            }
            int i10 = this.pos;
            int i11 = this.bufferSize;
            int i12 = i11 - i10;
            this.totalBytesRetired += i11;
            this.pos = 0;
            this.bufferSize = 0;
            java.util.List<byte[]> readRawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(i9 - i12);
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.buffer, i10, bArr, 0, i12);
            for (byte[] bArr2 : readRawBytesSlowPathRemainingChunks) {
                java.lang.System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
                i12 += bArr2.length;
            }
            return bArr;
        }

        private byte[] readRawBytesSlowPathOneChunk(int i9) throws java.io.IOException {
            if (i9 == 0) {
                return com.google.protobuf.Internal.EMPTY_BYTE_ARRAY;
            }
            if (i9 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int i10 = this.totalBytesRetired;
            int i11 = this.pos;
            int i12 = i10 + i11 + i9;
            if (i12 - this.sizeLimit > 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i13 = this.currentLimit;
            if (i12 > i13) {
                skipRawBytes((i13 - i10) - i11);
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            int i14 = this.bufferSize - i11;
            int i15 = i9 - i14;
            if (i15 >= 4096 && i15 > available(this.input)) {
                return null;
            }
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.buffer, this.pos, bArr, 0, i14);
            this.totalBytesRetired += this.bufferSize;
            this.pos = 0;
            this.bufferSize = 0;
            while (i14 < i9) {
                int read = read(this.input, bArr, i14, i9 - i14);
                if (read == -1) {
                    throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
                this.totalBytesRetired += read;
                i14 += read;
            }
            return bArr;
        }

        private java.util.List<byte[]> readRawBytesSlowPathRemainingChunks(int i9) throws java.io.IOException {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (i9 > 0) {
                int min = java.lang.Math.min(i9, 4096);
                byte[] bArr = new byte[min];
                int i10 = 0;
                while (i10 < min) {
                    int read = this.input.read(bArr, i10, min - i10);
                    if (read == -1) {
                        throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.totalBytesRetired += read;
                    i10 += read;
                }
                i9 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void recomputeBufferSizeAfterLimit() {
            int i9 = this.bufferSize + this.bufferSizeAfterLimit;
            this.bufferSize = i9;
            int i10 = this.totalBytesRetired + i9;
            int i11 = this.currentLimit;
            if (i10 <= i11) {
                this.bufferSizeAfterLimit = 0;
                return;
            }
            int i12 = i10 - i11;
            this.bufferSizeAfterLimit = i12;
            this.bufferSize = i9 - i12;
        }

        private void refillBuffer(int i9) throws java.io.IOException {
            if (tryRefillBuffer(i9)) {
                return;
            }
            if (i9 <= (this.sizeLimit - this.totalBytesRetired) - this.pos) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.sizeLimitExceeded();
        }

        private static long skip(java.io.InputStream inputStream, long j9) throws java.io.IOException {
            try {
                return inputStream.skip(j9);
            } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
                e9.setThrownFromInputStream();
                throw e9;
            }
        }

        private void skipRawBytesSlowPath(int i9) throws java.io.IOException {
            if (i9 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int i10 = this.totalBytesRetired;
            int i11 = this.pos;
            int i12 = i10 + i11 + i9;
            int i13 = this.currentLimit;
            if (i12 > i13) {
                skipRawBytes((i13 - i10) - i11);
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            int i14 = 0;
            if (this.refillCallback == null) {
                this.totalBytesRetired = i10 + i11;
                int i15 = this.bufferSize - i11;
                this.bufferSize = 0;
                this.pos = 0;
                i14 = i15;
                while (i14 < i9) {
                    try {
                        long j9 = i9 - i14;
                        long skip = skip(this.input, j9);
                        if (skip < 0 || skip > j9) {
                            throw new java.lang.IllegalStateException(this.input.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                        }
                        if (skip == 0) {
                            break;
                        } else {
                            i14 += (int) skip;
                        }
                    } finally {
                        this.totalBytesRetired += i14;
                        recomputeBufferSizeAfterLimit();
                    }
                }
            }
            if (i14 >= i9) {
                return;
            }
            int i16 = this.bufferSize;
            int i17 = i16 - this.pos;
            this.pos = i16;
            refillBuffer(1);
            while (true) {
                int i18 = i9 - i17;
                int i19 = this.bufferSize;
                if (i18 <= i19) {
                    this.pos = i18;
                    return;
                } else {
                    i17 += i19;
                    this.pos = i19;
                    refillBuffer(1);
                }
            }
        }

        private void skipRawVarint() throws java.io.IOException {
            if (this.bufferSize - this.pos >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.buffer;
                int i10 = this.pos;
                this.pos = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private boolean tryRefillBuffer(int i9) throws java.io.IOException {
            int i10 = this.pos;
            if (i10 + i9 <= this.bufferSize) {
                throw new java.lang.IllegalStateException("refillBuffer() called when " + i9 + " bytes were already available in buffer");
            }
            int i11 = this.sizeLimit;
            int i12 = this.totalBytesRetired;
            if (i9 > (i11 - i12) - i10 || i12 + i10 + i9 > this.currentLimit) {
                return false;
            }
            com.google.protobuf.CodedInputStream.StreamDecoder.RefillCallback refillCallback = this.refillCallback;
            if (refillCallback != null) {
                refillCallback.onRefill();
            }
            int i13 = this.pos;
            if (i13 > 0) {
                int i14 = this.bufferSize;
                if (i14 > i13) {
                    byte[] bArr = this.buffer;
                    java.lang.System.arraycopy(bArr, i13, bArr, 0, i14 - i13);
                }
                this.totalBytesRetired += i13;
                this.bufferSize -= i13;
                this.pos = 0;
            }
            java.io.InputStream inputStream = this.input;
            byte[] bArr2 = this.buffer;
            int i15 = this.bufferSize;
            int read = read(inputStream, bArr2, i15, java.lang.Math.min(bArr2.length - i15, (this.sizeLimit - this.totalBytesRetired) - i15));
            if (read == 0 || read < -1 || read > this.buffer.length) {
                throw new java.lang.IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            }
            if (read <= 0) {
                return false;
            }
            this.bufferSize += read;
            recomputeBufferSizeAfterLimit();
            if (this.bufferSize >= i9) {
                return true;
            }
            return tryRefillBuffer(i9);
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != i9) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z9) {
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i9 = this.currentLimit;
            if (i9 == Integer.MAX_VALUE) {
                return -1;
            }
            return i9 - (this.totalBytesRetired + this.pos);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.totalBytesRetired + this.pos;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return this.pos == this.bufferSize && !tryRefillBuffer(1);
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i9) {
            this.currentLimit = i9;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (i9 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int i10 = i9 + this.totalBytesRetired + this.pos;
            int i11 = this.currentLimit;
            if (i10 > i11) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = i10;
            recomputeBufferSizeAfterLimit();
            return i11;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            int i9 = this.bufferSize;
            int i10 = this.pos;
            if (readRawVarint32 > i9 - i10 || readRawVarint32 <= 0) {
                return readRawBytesSlowPath(readRawVarint32, false);
            }
            byte[] copyOfRange = java.util.Arrays.copyOfRange(this.buffer, i10, i10 + readRawVarint32);
            this.pos += readRawVarint32;
            return copyOfRange;
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            int i9 = this.bufferSize;
            int i10 = this.pos;
            if (readRawVarint32 > i9 - i10 || readRawVarint32 <= 0) {
                return readRawVarint32 == 0 ? com.google.protobuf.Internal.EMPTY_BYTE_BUFFER : java.nio.ByteBuffer.wrap(readRawBytesSlowPath(readRawVarint32, true));
            }
            java.nio.ByteBuffer wrap = java.nio.ByteBuffer.wrap(java.util.Arrays.copyOfRange(this.buffer, i10, i10 + readRawVarint32));
            this.pos += readRawVarint32;
            return wrap;
        }

        @Override // com.google.protobuf.CodedInputStream
        public com.google.protobuf.ByteString readBytes() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            int i9 = this.bufferSize;
            int i10 = this.pos;
            if (readRawVarint32 > i9 - i10 || readRawVarint32 <= 0) {
                return readRawVarint32 == 0 ? com.google.protobuf.ByteString.EMPTY : readBytesSlowPath(readRawVarint32);
            }
            com.google.protobuf.ByteString copyFrom = com.google.protobuf.ByteString.copyFrom(this.buffer, i10, readRawVarint32);
            this.pos += readRawVarint32;
            return copyFrom;
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i9, com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(pushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            if (this.pos == this.bufferSize) {
                refillBuffer(1);
            }
            byte[] bArr = this.buffer;
            int i9 = this.pos;
            this.pos = i9 + 1;
            return bArr[i9];
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i9) throws java.io.IOException {
            int i10 = this.pos;
            if (i9 > this.bufferSize - i10 || i9 <= 0) {
                return readRawBytesSlowPath(i9, false);
            }
            int i11 = i9 + i10;
            this.pos = i11;
            return java.util.Arrays.copyOfRange(this.buffer, i10, i11);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            int i9 = this.pos;
            if (this.bufferSize - i9 < 4) {
                refillBuffer(4);
                i9 = this.pos;
            }
            byte[] bArr = this.buffer;
            this.pos = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            int i9 = this.pos;
            if (this.bufferSize - i9 < 8) {
                refillBuffer(8);
                i9 = this.pos;
            }
            byte[] bArr = this.buffer;
            this.pos = i9 + 8;
            return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws java.io.IOException {
            int i9;
            int i10 = this.pos;
            int i11 = this.bufferSize;
            if (i11 != i10) {
                byte[] bArr = this.buffer;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.pos = i12;
                    return b9;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b9;
                    if (i14 < 0) {
                        i9 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            i9 = i16 ^ 16256;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                i9 = (-2080896) ^ i18;
                            } else {
                                i15 = i10 + 5;
                                byte b10 = bArr[i17];
                                int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i17 = i10 + 6;
                                    if (bArr[i15] < 0) {
                                        i15 = i10 + 7;
                                        if (bArr[i17] < 0) {
                                            i17 = i10 + 8;
                                            if (bArr[i15] < 0) {
                                                i15 = i10 + 9;
                                                if (bArr[i17] < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i15] >= 0) {
                                                        i13 = i20;
                                                        i9 = i19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i19;
                                }
                                i9 = i19;
                            }
                            i13 = i17;
                        }
                        i13 = i15;
                    }
                    this.pos = i13;
                    return i9;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws java.io.IOException {
            long j9;
            long j10;
            long j11;
            long j12;
            int i9 = this.pos;
            int i10 = this.bufferSize;
            if (i10 != i9) {
                byte[] bArr = this.buffer;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.pos = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        j9 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            j9 = i15 ^ 16256;
                            i12 = i14;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                j12 = (-2080896) ^ i17;
                            } else {
                                long j13 = i17;
                                i12 = i9 + 5;
                                long j14 = j13 ^ (bArr[i16] << 28);
                                if (j14 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    i16 = i9 + 6;
                                    long j15 = j14 ^ (bArr[i12] << 35);
                                    if (j15 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        i12 = i9 + 7;
                                        j14 = j15 ^ (bArr[i16] << 42);
                                        if (j14 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            i16 = i9 + 8;
                                            j15 = j14 ^ (bArr[i12] << 49);
                                            if (j15 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                i12 = i9 + 9;
                                                long j16 = (j15 ^ (bArr[i16] << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    int i18 = i9 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i12 = i18;
                                                    }
                                                }
                                                j9 = j16;
                                            }
                                        }
                                    }
                                    j12 = j10 ^ j15;
                                }
                                j9 = j11 ^ j14;
                            }
                            i12 = i16;
                            j9 = j12;
                        }
                    }
                    this.pos = i12;
                    return j9;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((readRawByte() & 128) == 0) {
                    return j9;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0) {
                int i9 = this.bufferSize;
                int i10 = this.pos;
                if (readRawVarint32 <= i9 - i10) {
                    java.lang.String str = new java.lang.String(this.buffer, i10, readRawVarint32, com.google.protobuf.Internal.UTF_8);
                    this.pos += readRawVarint32;
                    return str;
                }
            }
            if (readRawVarint32 == 0) {
                return "";
            }
            if (readRawVarint32 > this.bufferSize) {
                return new java.lang.String(readRawBytesSlowPath(readRawVarint32, false), com.google.protobuf.Internal.UTF_8);
            }
            refillBuffer(readRawVarint32);
            java.lang.String str2 = new java.lang.String(this.buffer, this.pos, readRawVarint32, com.google.protobuf.Internal.UTF_8);
            this.pos += readRawVarint32;
            return str2;
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            byte[] readRawBytesSlowPath;
            int readRawVarint32 = readRawVarint32();
            int i9 = this.pos;
            int i10 = this.bufferSize;
            if (readRawVarint32 <= i10 - i9 && readRawVarint32 > 0) {
                readRawBytesSlowPath = this.buffer;
                this.pos = i9 + readRawVarint32;
            } else {
                if (readRawVarint32 == 0) {
                    return "";
                }
                i9 = 0;
                if (readRawVarint32 <= i10) {
                    refillBuffer(readRawVarint32);
                    readRawBytesSlowPath = this.buffer;
                    this.pos = readRawVarint32;
                } else {
                    readRawBytesSlowPath = readRawBytesSlowPath(readRawVarint32, false);
                }
            }
            return com.google.protobuf.Utf8.decodeUtf8(readRawBytesSlowPath, i9, readRawVarint32);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int readRawVarint32 = readRawVarint32();
            this.lastTag = readRawVarint32;
            if (com.google.protobuf.WireFormat.getTagFieldNumber(readRawVarint32) != 0) {
                return this.lastTag;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(int i9, com.google.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(i9, builder, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.totalBytesRetired = -this.pos;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag));
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i9) throws java.io.IOException {
            int i10 = this.bufferSize;
            int i11 = this.pos;
            if (i9 > i10 - i11 || i9 < 0) {
                skipRawBytesSlowPath(i9);
            } else {
                this.pos = i11 + i9;
            }
        }

        private StreamDecoder(java.io.InputStream inputStream, int i9) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.refillCallback = null;
            com.google.protobuf.Internal.checkNotNull(inputStream, "input");
            this.input = inputStream;
            this.buffer = new byte[i9];
            this.bufferSize = 0;
            this.pos = 0;
            this.totalBytesRetired = 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag, codedOutputStream));
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readGroup(int i9, com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
            return parsePartialFrom;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                long readInt64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeUInt64NoTag(readInt64);
                return true;
            }
            if (tagWireType == 1) {
                long readRawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed64NoTag(readRawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                com.google.protobuf.ByteString readBytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeBytesNoTag(readBytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i9);
                skipMessage(codedOutputStream);
                int makeTag = com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4);
                checkLastTagWas(makeTag);
                codedOutputStream.writeUInt32NoTag(makeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int readRawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed32NoTag(readRawLittleEndian32);
                return true;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readMessage(com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() == 0) {
                popLimit(pushLimit);
                return parsePartialFrom;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class UnsafeDirectNioDecoder extends com.google.protobuf.CodedInputStream {
        private final long address;
        private final java.nio.ByteBuffer buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private long limit;
        private long pos;
        private long startPos;

        private int bufferPos(long j9) {
            return (int) (j9 - this.address);
        }

        static boolean isSupported() {
            return com.google.protobuf.UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private void recomputeBufferSizeAfterLimit() {
            long j9 = this.limit + this.bufferSizeAfterLimit;
            this.limit = j9;
            int i9 = (int) (j9 - this.startPos);
            int i10 = this.currentLimit;
            if (i9 <= i10) {
                this.bufferSizeAfterLimit = 0;
                return;
            }
            int i11 = i9 - i10;
            this.bufferSizeAfterLimit = i11;
            this.limit = j9 - i11;
        }

        private int remaining() {
            return (int) (this.limit - this.pos);
        }

        private void skipRawVarint() throws java.io.IOException {
            if (remaining() >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                long j9 = this.pos;
                this.pos = 1 + j9;
                if (com.google.protobuf.UnsafeUtil.getByte(j9) >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws java.io.IOException {
            for (int i9 = 0; i9 < 10; i9++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private java.nio.ByteBuffer slice(long j9, long j10) throws java.io.IOException {
            int position = this.buffer.position();
            int limit = this.buffer.limit();
            java.nio.ByteBuffer byteBuffer = this.buffer;
            try {
                try {
                    byteBuffer.position(bufferPos(j9));
                    byteBuffer.limit(bufferPos(j10));
                    return this.buffer.slice();
                } catch (java.lang.IllegalArgumentException e9) {
                    com.google.protobuf.InvalidProtocolBufferException truncatedMessage = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                    truncatedMessage.initCause(e9);
                    throw truncatedMessage;
                }
            } finally {
                byteBuffer.position(position);
                byteBuffer.limit(limit);
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != i9) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z9) {
            this.enableAliasing = z9;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i9 = this.currentLimit;
            if (i9 == Integer.MAX_VALUE) {
                return -1;
            }
            return i9 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (this.pos - this.startPos);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return this.pos == this.limit;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i9) {
            this.currentLimit = i9;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (i9 < 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i9 + getTotalBytesRead();
            int i10 = this.currentLimit;
            if (totalBytesRead > i10) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = totalBytesRead;
            recomputeBufferSizeAfterLimit();
            return i10;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
                if (readRawVarint32 == 0) {
                    return com.google.protobuf.Internal.EMPTY_BYTE_BUFFER;
                }
                if (readRawVarint32 < 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
                }
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.immutable || !this.enableAliasing) {
                byte[] bArr = new byte[readRawVarint32];
                long j9 = readRawVarint32;
                com.google.protobuf.UnsafeUtil.copyMemory(this.pos, bArr, 0L, j9);
                this.pos += j9;
                return java.nio.ByteBuffer.wrap(bArr);
            }
            long j10 = this.pos;
            long j11 = readRawVarint32;
            java.nio.ByteBuffer slice = slice(j10, j10 + j11);
            this.pos += j11;
            return slice;
        }

        @Override // com.google.protobuf.CodedInputStream
        public com.google.protobuf.ByteString readBytes() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
                if (readRawVarint32 == 0) {
                    return com.google.protobuf.ByteString.EMPTY;
                }
                if (readRawVarint32 < 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
                }
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.immutable && this.enableAliasing) {
                long j9 = this.pos;
                long j10 = readRawVarint32;
                java.nio.ByteBuffer slice = slice(j9, j9 + j10);
                this.pos += j10;
                return com.google.protobuf.ByteString.wrap(slice);
            }
            byte[] bArr = new byte[readRawVarint32];
            long j11 = readRawVarint32;
            com.google.protobuf.UnsafeUtil.copyMemory(this.pos, bArr, 0L, j11);
            this.pos += j11;
            return com.google.protobuf.ByteString.wrap(bArr);
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i9, com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(pushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            long j9 = this.pos;
            if (j9 == this.limit) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.pos = 1 + j9;
            return com.google.protobuf.UnsafeUtil.getByte(j9);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i9) throws java.io.IOException {
            if (i9 < 0 || i9 > remaining()) {
                if (i9 > 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
                if (i9 == 0) {
                    return com.google.protobuf.Internal.EMPTY_BYTE_ARRAY;
                }
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            byte[] bArr = new byte[i9];
            long j9 = this.pos;
            long j10 = i9;
            slice(j9, j9 + j10).get(bArr);
            this.pos += j10;
            return bArr;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            long j9 = this.pos;
            if (this.limit - j9 < 4) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.pos = 4 + j9;
            return ((com.google.protobuf.UnsafeUtil.getByte(j9 + 3) & 255) << 24) | (com.google.protobuf.UnsafeUtil.getByte(j9) & 255) | ((com.google.protobuf.UnsafeUtil.getByte(1 + j9) & 255) << 8) | ((com.google.protobuf.UnsafeUtil.getByte(2 + j9) & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            long j9 = this.pos;
            if (this.limit - j9 < 8) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.pos = 8 + j9;
            return ((com.google.protobuf.UnsafeUtil.getByte(j9 + 7) & 255) << 56) | (com.google.protobuf.UnsafeUtil.getByte(j9) & 255) | ((com.google.protobuf.UnsafeUtil.getByte(1 + j9) & 255) << 8) | ((com.google.protobuf.UnsafeUtil.getByte(2 + j9) & 255) << 16) | ((com.google.protobuf.UnsafeUtil.getByte(3 + j9) & 255) << 24) | ((com.google.protobuf.UnsafeUtil.getByte(4 + j9) & 255) << 32) | ((com.google.protobuf.UnsafeUtil.getByte(5 + j9) & 255) << 40) | ((com.google.protobuf.UnsafeUtil.getByte(6 + j9) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r3) < 0) goto L34;
         */
        @Override // com.google.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int readRawVarint32() throws java.io.IOException {
            /*
                r10 = this;
                long r0 = r10.pos
                long r2 = r10.limit
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.protobuf.UnsafeUtil.getByte(r0)
                if (r4 < 0) goto L16
                r10.pos = r2
                return r4
            L16:
                long r5 = r10.limit
                long r5 = r5 - r2
                r7 = 9
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.protobuf.UnsafeUtil.getByte(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.UnsafeUtil.getByte(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.UnsafeUtil.getByte(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.UnsafeUtil.getByte(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.UnsafeUtil.getByte(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.UnsafeUtil.getByte(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.UnsafeUtil.getByte(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.protobuf.UnsafeUtil.getByte(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r10.readRawVarint64SlowPath()
                int r1 = (int) r0
                return r1
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r10.pos = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.CodedInputStream.UnsafeDirectNioDecoder.readRawVarint32():int");
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws java.io.IOException {
            long j9;
            long j10;
            long j11;
            int i9;
            long j12 = this.pos;
            if (this.limit != j12) {
                long j13 = 1 + j12;
                byte b9 = com.google.protobuf.UnsafeUtil.getByte(j12);
                if (b9 >= 0) {
                    this.pos = j13;
                    return b9;
                }
                if (this.limit - j13 >= 9) {
                    long j14 = 2 + j12;
                    int i10 = (com.google.protobuf.UnsafeUtil.getByte(j13) << 7) ^ b9;
                    if (i10 >= 0) {
                        long j15 = 3 + j12;
                        int i11 = i10 ^ (com.google.protobuf.UnsafeUtil.getByte(j14) << 14);
                        if (i11 >= 0) {
                            j9 = i11 ^ 16256;
                            j14 = j15;
                        } else {
                            j14 = 4 + j12;
                            int i12 = i11 ^ (com.google.protobuf.UnsafeUtil.getByte(j15) << 21);
                            if (i12 < 0) {
                                i9 = (-2080896) ^ i12;
                            } else {
                                long j16 = 5 + j12;
                                long j17 = i12 ^ (com.google.protobuf.UnsafeUtil.getByte(j14) << 28);
                                if (j17 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    long j18 = 6 + j12;
                                    long j19 = j17 ^ (com.google.protobuf.UnsafeUtil.getByte(j16) << 35);
                                    if (j19 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        j16 = 7 + j12;
                                        j17 = j19 ^ (com.google.protobuf.UnsafeUtil.getByte(j18) << 42);
                                        if (j17 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j12;
                                            j19 = j17 ^ (com.google.protobuf.UnsafeUtil.getByte(j16) << 49);
                                            if (j19 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                long j20 = 9 + j12;
                                                long j21 = (j19 ^ (com.google.protobuf.UnsafeUtil.getByte(j18) << 56)) ^ 71499008037633920L;
                                                if (j21 < 0) {
                                                    long j22 = j12 + 10;
                                                    if (com.google.protobuf.UnsafeUtil.getByte(j20) >= 0) {
                                                        j14 = j22;
                                                        j9 = j21;
                                                    }
                                                } else {
                                                    j9 = j21;
                                                    j14 = j20;
                                                }
                                            }
                                        }
                                    }
                                    j9 = j10 ^ j19;
                                    j14 = j18;
                                }
                                j9 = j11 ^ j17;
                                j14 = j16;
                            }
                        }
                        this.pos = j14;
                        return j9;
                    }
                    i9 = i10 ^ (-128);
                    j9 = i9;
                    this.pos = j14;
                    return j9;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((readRawByte() & 128) == 0) {
                    return j9;
                }
            }
            throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return com.google.protobuf.CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
                if (readRawVarint32 == 0) {
                    return "";
                }
                if (readRawVarint32 < 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
                }
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[readRawVarint32];
            long j9 = readRawVarint32;
            com.google.protobuf.UnsafeUtil.copyMemory(this.pos, bArr, 0L, j9);
            java.lang.String str = new java.lang.String(bArr, com.google.protobuf.Internal.UTF_8);
            this.pos += j9;
            return str;
        }

        @Override // com.google.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
                java.lang.String decodeUtf8 = com.google.protobuf.Utf8.decodeUtf8(this.buffer, bufferPos(this.pos), readRawVarint32);
                this.pos += readRawVarint32;
                return decodeUtf8;
            }
            if (readRawVarint32 == 0) {
                return "";
            }
            if (readRawVarint32 <= 0) {
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int readRawVarint32 = readRawVarint32();
            this.lastTag = readRawVarint32;
            if (com.google.protobuf.WireFormat.getTagFieldNumber(readRawVarint32) != 0) {
                return this.lastTag;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(int i9, com.google.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(i9, builder, com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag));
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i9) throws java.io.IOException {
            if (i9 >= 0 && i9 <= remaining()) {
                this.pos += i9;
            } else {
                if (i9 >= 0) {
                    throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
                throw com.google.protobuf.InvalidProtocolBufferException.negativeSize();
            }
        }

        private UnsafeDirectNioDecoder(java.nio.ByteBuffer byteBuffer, boolean z9) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = byteBuffer;
            long addressOffset = com.google.protobuf.UnsafeUtil.addressOffset(byteBuffer);
            this.address = addressOffset;
            this.limit = byteBuffer.limit() + addressOffset;
            long position = addressOffset + byteBuffer.position();
            this.pos = position;
            this.startPos = position;
            this.immutable = z9;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipMessage(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int readTag;
            do {
                readTag = readTag();
                if (readTag == 0) {
                    return;
                }
            } while (skipField(readTag, codedOutputStream));
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readGroup(int i9, com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(com.google.protobuf.WireFormat.makeTag(i9, 4));
            this.recursionDepth--;
            return parsePartialFrom;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i9, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException {
            int tagWireType = com.google.protobuf.WireFormat.getTagWireType(i9);
            if (tagWireType == 0) {
                long readInt64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeUInt64NoTag(readInt64);
                return true;
            }
            if (tagWireType == 1) {
                long readRawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed64NoTag(readRawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                com.google.protobuf.ByteString readBytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeBytesNoTag(readBytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i9);
                skipMessage(codedOutputStream);
                int makeTag = com.google.protobuf.WireFormat.makeTag(com.google.protobuf.WireFormat.getTagFieldNumber(i9), 4);
                checkLastTagWas(makeTag);
                codedOutputStream.writeUInt32NoTag(makeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int readRawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i9);
                codedOutputStream.writeFixed32NoTag(readRawLittleEndian32);
                return true;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.protobuf.CodedInputStream
        public <T extends com.google.protobuf.MessageLite> T readMessage(com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            int readRawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int pushLimit = pushLimit(readRawVarint32);
            this.recursionDepth++;
            T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() == 0) {
                popLimit(pushLimit);
                return parsePartialFrom;
            }
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public static int decodeZigZag32(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    public static long decodeZigZag64(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    public static com.google.protobuf.CodedInputStream newInstance(java.io.InputStream inputStream) {
        return newInstance(inputStream, 4096);
    }

    public static int readRawVarint32(int i9, java.io.InputStream inputStream) throws java.io.IOException {
        if ((i9 & 128) == 0) {
            return i9;
        }
        int i10 = i9 & 127;
        int i11 = 7;
        while (i11 < 32) {
            int read = inputStream.read();
            if (read == -1) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            i10 |= (read & 127) << i11;
            if ((read & 128) == 0) {
                return i10;
            }
            i11 += 7;
        }
        while (i11 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if ((read2 & 128) == 0) {
                return i10;
            }
            i11 += 7;
        }
        throw com.google.protobuf.InvalidProtocolBufferException.malformedVarint();
    }

    public abstract void checkLastTagWas(int i9) throws com.google.protobuf.InvalidProtocolBufferException;

    public void checkRecursionLimit() throws com.google.protobuf.InvalidProtocolBufferException {
        if (this.recursionDepth >= this.recursionLimit) {
            throw com.google.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    final void discardUnknownFields() {
        this.shouldDiscardUnknownFields = true;
    }

    public abstract void enableAliasing(boolean z9);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws java.io.IOException;

    public abstract void popLimit(int i9);

    public abstract int pushLimit(int i9) throws com.google.protobuf.InvalidProtocolBufferException;

    public abstract boolean readBool() throws java.io.IOException;

    public abstract byte[] readByteArray() throws java.io.IOException;

    public abstract java.nio.ByteBuffer readByteBuffer() throws java.io.IOException;

    public abstract com.google.protobuf.ByteString readBytes() throws java.io.IOException;

    public abstract double readDouble() throws java.io.IOException;

    public abstract int readEnum() throws java.io.IOException;

    public abstract int readFixed32() throws java.io.IOException;

    public abstract long readFixed64() throws java.io.IOException;

    public abstract float readFloat() throws java.io.IOException;

    public abstract <T extends com.google.protobuf.MessageLite> T readGroup(int i9, com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException;

    public abstract void readGroup(int i9, com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException;

    public abstract int readInt32() throws java.io.IOException;

    public abstract long readInt64() throws java.io.IOException;

    public abstract <T extends com.google.protobuf.MessageLite> T readMessage(com.google.protobuf.Parser<T> parser, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException;

    public abstract void readMessage(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException;

    public abstract byte readRawByte() throws java.io.IOException;

    public abstract byte[] readRawBytes(int i9) throws java.io.IOException;

    public abstract int readRawLittleEndian32() throws java.io.IOException;

    public abstract long readRawLittleEndian64() throws java.io.IOException;

    public abstract int readRawVarint32() throws java.io.IOException;

    public abstract long readRawVarint64() throws java.io.IOException;

    abstract long readRawVarint64SlowPath() throws java.io.IOException;

    public abstract int readSFixed32() throws java.io.IOException;

    public abstract long readSFixed64() throws java.io.IOException;

    public abstract int readSInt32() throws java.io.IOException;

    public abstract long readSInt64() throws java.io.IOException;

    public abstract java.lang.String readString() throws java.io.IOException;

    public abstract java.lang.String readStringRequireUtf8() throws java.io.IOException;

    public abstract int readTag() throws java.io.IOException;

    public abstract int readUInt32() throws java.io.IOException;

    public abstract long readUInt64() throws java.io.IOException;

    @java.lang.Deprecated
    public abstract void readUnknownGroup(int i9, com.google.protobuf.MessageLite.Builder builder) throws java.io.IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int i9) {
        if (i9 >= 0) {
            int i10 = this.recursionLimit;
            this.recursionLimit = i9;
            return i10;
        }
        throw new java.lang.IllegalArgumentException("Recursion limit cannot be negative: " + i9);
    }

    public final int setSizeLimit(int i9) {
        if (i9 >= 0) {
            int i10 = this.sizeLimit;
            this.sizeLimit = i9;
            return i10;
        }
        throw new java.lang.IllegalArgumentException("Size limit cannot be negative: " + i9);
    }

    final boolean shouldDiscardUnknownFields() {
        return this.shouldDiscardUnknownFields;
    }

    public abstract boolean skipField(int i9) throws java.io.IOException;

    @java.lang.Deprecated
    public abstract boolean skipField(int i9, com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException;

    public abstract void skipMessage() throws java.io.IOException;

    public abstract void skipMessage(com.google.protobuf.CodedOutputStream codedOutputStream) throws java.io.IOException;

    public abstract void skipRawBytes(int i9) throws java.io.IOException;

    final void unsetDiscardUnknownFields() {
        this.shouldDiscardUnknownFields = false;
    }

    private CodedInputStream() {
        this.recursionLimit = defaultRecursionLimit;
        this.sizeLimit = Integer.MAX_VALUE;
        this.shouldDiscardUnknownFields = false;
    }

    public static com.google.protobuf.CodedInputStream newInstance(java.io.InputStream inputStream, int i9) {
        if (i9 > 0) {
            return inputStream == null ? newInstance(com.google.protobuf.Internal.EMPTY_BYTE_ARRAY) : new com.google.protobuf.CodedInputStream.StreamDecoder(inputStream, i9);
        }
        throw new java.lang.IllegalArgumentException("bufferSize must be > 0");
    }

    public static com.google.protobuf.CodedInputStream newInstance(java.lang.Iterable<java.nio.ByteBuffer> iterable) {
        if (!com.google.protobuf.CodedInputStream.UnsafeDirectNioDecoder.isSupported()) {
            return newInstance(new com.google.protobuf.IterableByteBufferInputStream(iterable));
        }
        return newInstance(iterable, false);
    }

    static int readRawVarint32(java.io.InputStream inputStream) throws java.io.IOException {
        int read = inputStream.read();
        if (read != -1) {
            return readRawVarint32(read, inputStream);
        }
        throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
    }

    static com.google.protobuf.CodedInputStream newInstance(java.lang.Iterable<java.nio.ByteBuffer> iterable, boolean z9) {
        int i9 = 0;
        int i10 = 0;
        for (java.nio.ByteBuffer byteBuffer : iterable) {
            i10 += byteBuffer.remaining();
            if (byteBuffer.hasArray()) {
                i9 |= 1;
            } else {
                i9 = byteBuffer.isDirect() ? i9 | 2 : i9 | 4;
            }
        }
        if (i9 == 2) {
            return new com.google.protobuf.CodedInputStream.IterableDirectByteBufferDecoder(iterable, i10, z9);
        }
        return newInstance(new com.google.protobuf.IterableByteBufferInputStream(iterable));
    }

    public static com.google.protobuf.CodedInputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public static com.google.protobuf.CodedInputStream newInstance(byte[] bArr, int i9, int i10) {
        return newInstance(bArr, i9, i10, false);
    }

    static com.google.protobuf.CodedInputStream newInstance(byte[] bArr, int i9, int i10, boolean z9) {
        com.google.protobuf.CodedInputStream.ArrayDecoder arrayDecoder = new com.google.protobuf.CodedInputStream.ArrayDecoder(bArr, i9, i10, z9);
        try {
            arrayDecoder.pushLimit(i10);
            return arrayDecoder;
        } catch (com.google.protobuf.InvalidProtocolBufferException e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public static com.google.protobuf.CodedInputStream newInstance(java.nio.ByteBuffer byteBuffer) {
        return newInstance(byteBuffer, false);
    }

    static com.google.protobuf.CodedInputStream newInstance(java.nio.ByteBuffer byteBuffer, boolean z9) {
        if (byteBuffer.hasArray()) {
            return newInstance(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z9);
        }
        if (byteBuffer.isDirect() && com.google.protobuf.CodedInputStream.UnsafeDirectNioDecoder.isSupported()) {
            return new com.google.protobuf.CodedInputStream.UnsafeDirectNioDecoder(byteBuffer, z9);
        }
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.duplicate().get(bArr);
        return newInstance(bArr, 0, remaining, true);
    }
}
