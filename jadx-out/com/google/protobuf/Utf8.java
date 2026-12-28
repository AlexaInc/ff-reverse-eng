package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class Utf8 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    static final int COMPLETE = 0;
    static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final com.google.protobuf.Utf8.Processor processor;

    private static class DecodeUtil {
        private DecodeUtil() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleFourBytes(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (isNotTrailingByte(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || isNotTrailingByte(b11) || isNotTrailingByte(b12)) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
            }
            int trailingByteValue = ((b9 & 7) << 18) | (trailingByteValue(b10) << 12) | (trailingByteValue(b11) << 6) | trailingByteValue(b12);
            cArr[i9] = highSurrogate(trailingByteValue);
            cArr[i9 + 1] = lowSurrogate(trailingByteValue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleOneByte(byte b9, char[] cArr, int i9) {
            cArr[i9] = (char) b9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleThreeBytes(byte b9, byte b10, byte b11, char[] cArr, int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (isNotTrailingByte(b10) || ((b9 == -32 && b10 < -96) || ((b9 == -19 && b10 >= -96) || isNotTrailingByte(b11)))) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i9] = (char) (((b9 & 15) << 12) | (trailingByteValue(b10) << 6) | trailingByteValue(b11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleTwoBytes(byte b9, byte b10, char[] cArr, int i9) throws com.google.protobuf.InvalidProtocolBufferException {
            if (b9 < -62 || isNotTrailingByte(b10)) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i9] = (char) (((b9 & 31) << 6) | trailingByteValue(b10));
        }

        private static char highSurrogate(int i9) {
            return (char) ((i9 >>> 10) + 55232);
        }

        private static boolean isNotTrailingByte(byte b9) {
            return b9 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isOneByte(byte b9) {
            return b9 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isThreeBytes(byte b9) {
            return b9 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isTwoBytes(byte b9) {
            return b9 < -32;
        }

        private static char lowSurrogate(int i9) {
            return (char) ((i9 & 1023) + 56320);
        }

        private static int trailingByteValue(byte b9) {
            return b9 & 63;
        }
    }

    static abstract class Processor {
        Processor() {
        }

        final java.lang.String decodeUtf8(java.nio.ByteBuffer byteBuffer, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return decodeUtf8(byteBuffer.array(), byteBuffer.arrayOffset() + i9, i10);
            }
            return byteBuffer.isDirect() ? decodeUtf8Direct(byteBuffer, i9, i10) : decodeUtf8Default(byteBuffer, i9, i10);
        }

        abstract java.lang.String decodeUtf8(byte[] bArr, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException;

        final java.lang.String decodeUtf8Default(java.nio.ByteBuffer byteBuffer, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            if ((i9 | i10 | ((byteBuffer.limit() - i9) - i10)) < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException(java.lang.String.format("buffer limit=%d, index=%d, limit=%d", java.lang.Integer.valueOf(byteBuffer.limit()), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
            }
            int i11 = i9 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i9 < i11) {
                byte b9 = byteBuffer.get(i9);
                if (!com.google.protobuf.Utf8.DecodeUtil.isOneByte(b9)) {
                    break;
                }
                i9++;
                com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b9, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i9 < i11) {
                int i14 = i9 + 1;
                byte b10 = byteBuffer.get(i9);
                if (com.google.protobuf.Utf8.DecodeUtil.isOneByte(b10)) {
                    int i15 = i13 + 1;
                    com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b10, cArr, i13);
                    while (i14 < i11) {
                        byte b11 = byteBuffer.get(i14);
                        if (!com.google.protobuf.Utf8.DecodeUtil.isOneByte(b11)) {
                            break;
                        }
                        i14++;
                        com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b11, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i9 = i14;
                } else if (com.google.protobuf.Utf8.DecodeUtil.isTwoBytes(b10)) {
                    if (i14 >= i11) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    i9 += 2;
                    com.google.protobuf.Utf8.DecodeUtil.handleTwoBytes(b10, byteBuffer.get(i14), cArr, i13);
                    i13++;
                } else if (com.google.protobuf.Utf8.DecodeUtil.isThreeBytes(b10)) {
                    if (i14 >= i11 - 1) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i16 = i9 + 2;
                    i9 += 3;
                    com.google.protobuf.Utf8.DecodeUtil.handleThreeBytes(b10, byteBuffer.get(i14), byteBuffer.get(i16), cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b12 = byteBuffer.get(i14);
                    int i17 = i9 + 3;
                    byte b13 = byteBuffer.get(i9 + 2);
                    i9 += 4;
                    com.google.protobuf.Utf8.DecodeUtil.handleFourBytes(b10, b12, b13, byteBuffer.get(i17), cArr, i13);
                    i13 += 2;
                }
            }
            return new java.lang.String(cArr, 0, i13);
        }

        abstract java.lang.String decodeUtf8Direct(java.nio.ByteBuffer byteBuffer, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException;

        abstract int encodeUtf8(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10);

        final void encodeUtf8(java.lang.CharSequence charSequence, java.nio.ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int arrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(com.google.protobuf.Utf8.encode(charSequence, byteBuffer.array(), byteBuffer.position() + arrayOffset, byteBuffer.remaining()) - arrayOffset);
            } else if (byteBuffer.isDirect()) {
                encodeUtf8Direct(charSequence, byteBuffer);
            } else {
                encodeUtf8Default(charSequence, byteBuffer);
            }
        }

        final void encodeUtf8Default(java.lang.CharSequence charSequence, java.nio.ByteBuffer byteBuffer) {
            int i9;
            int length = charSequence.length();
            int position = byteBuffer.position();
            int i10 = 0;
            while (i10 < length) {
                try {
                    char charAt = charSequence.charAt(i10);
                    if (charAt >= 128) {
                        break;
                    }
                    byteBuffer.put(position + i10, (byte) charAt);
                    i10++;
                } catch (java.lang.IndexOutOfBoundsException unused) {
                    throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i10) + " at index " + (byteBuffer.position() + java.lang.Math.max(i10, (position - byteBuffer.position()) + 1)));
                }
            }
            if (i10 == length) {
                byteBuffer.position(position + i10);
                return;
            }
            position += i10;
            while (i10 < length) {
                char charAt2 = charSequence.charAt(i10);
                if (charAt2 < 128) {
                    byteBuffer.put(position, (byte) charAt2);
                } else if (charAt2 < 2048) {
                    int i11 = position + 1;
                    try {
                        byteBuffer.put(position, (byte) ((charAt2 >>> 6) | 192));
                        byteBuffer.put(i11, (byte) ((charAt2 & '?') | 128));
                        position = i11;
                    } catch (java.lang.IndexOutOfBoundsException unused2) {
                        position = i11;
                        throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i10) + " at index " + (byteBuffer.position() + java.lang.Math.max(i10, (position - byteBuffer.position()) + 1)));
                    }
                } else {
                    if (charAt2 >= 55296 && 57343 >= charAt2) {
                        int i12 = i10 + 1;
                        if (i12 != length) {
                            try {
                                char charAt3 = charSequence.charAt(i12);
                                if (java.lang.Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = java.lang.Character.toCodePoint(charAt2, charAt3);
                                    int i13 = position + 1;
                                    try {
                                        byteBuffer.put(position, (byte) ((codePoint >>> 18) | 240));
                                        i9 = position + 2;
                                    } catch (java.lang.IndexOutOfBoundsException unused3) {
                                        position = i13;
                                        i10 = i12;
                                        throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i10) + " at index " + (byteBuffer.position() + java.lang.Math.max(i10, (position - byteBuffer.position()) + 1)));
                                    }
                                    try {
                                        byteBuffer.put(i13, (byte) (((codePoint >>> 12) & 63) | 128));
                                        position += 3;
                                        byteBuffer.put(i9, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(position, (byte) ((codePoint & 63) | 128));
                                        i10 = i12;
                                    } catch (java.lang.IndexOutOfBoundsException unused4) {
                                        i10 = i12;
                                        position = i9;
                                        throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i10) + " at index " + (byteBuffer.position() + java.lang.Math.max(i10, (position - byteBuffer.position()) + 1)));
                                    }
                                } else {
                                    i10 = i12;
                                }
                            } catch (java.lang.IndexOutOfBoundsException unused5) {
                            }
                        }
                        throw new com.google.protobuf.Utf8.UnpairedSurrogateException(i10, length);
                    }
                    int i14 = position + 1;
                    byteBuffer.put(position, (byte) ((charAt2 >>> '\f') | 224));
                    position += 2;
                    byteBuffer.put(i14, (byte) (((charAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(position, (byte) ((charAt2 & '?') | 128));
                }
                i10++;
                position++;
            }
            byteBuffer.position(position);
        }

        abstract void encodeUtf8Direct(java.lang.CharSequence charSequence, java.nio.ByteBuffer byteBuffer);

        final boolean isValidUtf8(byte[] bArr, int i9, int i10) {
            return partialIsValidUtf8(0, bArr, i9, i10) == 0;
        }

        final int partialIsValidUtf8(int i9, java.nio.ByteBuffer byteBuffer, int i10, int i11) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? partialIsValidUtf8Direct(i9, byteBuffer, i10, i11) : partialIsValidUtf8Default(i9, byteBuffer, i10, i11);
            }
            int arrayOffset = byteBuffer.arrayOffset();
            return partialIsValidUtf8(i9, byteBuffer.array(), i10 + arrayOffset, arrayOffset + i11);
        }

        abstract int partialIsValidUtf8(int i9, byte[] bArr, int i10, int i11);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final int partialIsValidUtf8Default(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L92
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1e
                r7 = -62
                if (r0 < r7) goto L1d
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
                goto L1d
            L1a:
                r9 = r7
                goto L92
            L1d:
                return r2
            L1e:
                r4 = -16
                if (r0 >= r4) goto L4f
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L38
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r7 < r10) goto L35
                int r7 = com.google.protobuf.Utf8.access$000(r0, r9)
                return r7
            L35:
                r5 = r9
                r9 = r7
                r7 = r5
            L38:
                if (r7 > r3) goto L4e
                r4 = -96
                if (r0 != r1) goto L40
                if (r7 < r4) goto L4e
            L40:
                r1 = -19
                if (r0 != r1) goto L46
                if (r7 >= r4) goto L4e
            L46:
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
            L4e:
                return r2
            L4f:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L64
                int r7 = r9 + 1
                byte r1 = r8.get(r9)
                if (r7 < r10) goto L62
                int r7 = com.google.protobuf.Utf8.access$000(r0, r1)
                return r7
            L62:
                r9 = 0
                goto L6a
            L64:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L6a:
                if (r9 != 0) goto L7c
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r9 < r10) goto L79
                int r7 = com.google.protobuf.Utf8.access$100(r0, r1, r7)
                return r7
            L79:
                r5 = r9
                r9 = r7
                r7 = r5
            L7c:
                if (r1 > r3) goto L91
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L91
                if (r9 > r3) goto L91
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r7 <= r3) goto L92
            L91:
                return r2
            L92:
                int r7 = partialIsValidUtf8(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.Processor.partialIsValidUtf8Default(int, java.nio.ByteBuffer, int, int):int");
        }

        abstract int partialIsValidUtf8Direct(int i9, java.nio.ByteBuffer byteBuffer, int i10, int i11);

        final boolean isValidUtf8(java.nio.ByteBuffer byteBuffer, int i9, int i10) {
            return partialIsValidUtf8(0, byteBuffer, i9, i10) == 0;
        }

        private static int partialIsValidUtf8(java.nio.ByteBuffer byteBuffer, int i9, int i10) {
            int estimateConsecutiveAscii = i9 + com.google.protobuf.Utf8.estimateConsecutiveAscii(byteBuffer, i9, i10);
            while (estimateConsecutiveAscii < i10) {
                int i11 = estimateConsecutiveAscii + 1;
                byte b9 = byteBuffer.get(estimateConsecutiveAscii);
                if (b9 >= 0) {
                    estimateConsecutiveAscii = i11;
                } else if (b9 < -32) {
                    if (i11 >= i10) {
                        return b9;
                    }
                    if (b9 < -62 || byteBuffer.get(i11) > -65) {
                        return -1;
                    }
                    estimateConsecutiveAscii += 2;
                } else {
                    if (b9 >= -16) {
                        if (i11 >= i10 - 2) {
                            return com.google.protobuf.Utf8.incompleteStateFor(byteBuffer, b9, i11, i10 - i11);
                        }
                        int i12 = estimateConsecutiveAscii + 2;
                        byte b10 = byteBuffer.get(i11);
                        if (b10 <= -65 && (((b9 << 28) + (b10 + 112)) >> 30) == 0) {
                            int i13 = estimateConsecutiveAscii + 3;
                            if (byteBuffer.get(i12) <= -65) {
                                estimateConsecutiveAscii += 4;
                                if (byteBuffer.get(i13) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i11 >= i10 - 1) {
                        return com.google.protobuf.Utf8.incompleteStateFor(byteBuffer, b9, i11, i10 - i11);
                    }
                    int i14 = estimateConsecutiveAscii + 2;
                    byte b11 = byteBuffer.get(i11);
                    if (b11 > -65 || ((b9 == -32 && b11 < -96) || ((b9 == -19 && b11 >= -96) || byteBuffer.get(i14) > -65))) {
                        return -1;
                    }
                    estimateConsecutiveAscii += 3;
                }
            }
            return 0;
        }
    }

    static class UnpairedSurrogateException extends java.lang.IllegalArgumentException {
        UnpairedSurrogateException(int i9, int i10) {
            super("Unpaired surrogate at index " + i9 + " of " + i10);
        }
    }

    static {
        processor = (!com.google.protobuf.Utf8.UnsafeProcessor.isAvailable() || com.google.protobuf.Android.isOnAndroidDevice()) ? new com.google.protobuf.Utf8.SafeProcessor() : new com.google.protobuf.Utf8.UnsafeProcessor();
    }

    private Utf8() {
    }

    static java.lang.String decodeUtf8(java.nio.ByteBuffer byteBuffer, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
        return processor.decodeUtf8(byteBuffer, i9, i10);
    }

    static int encode(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10) {
        return processor.encodeUtf8(charSequence, bArr, i9, i10);
    }

    static void encodeUtf8(java.lang.CharSequence charSequence, java.nio.ByteBuffer byteBuffer) {
        processor.encodeUtf8(charSequence, byteBuffer);
    }

    static int encodedLength(java.lang.CharSequence charSequence) {
        int length = charSequence.length();
        int i9 = 0;
        while (i9 < length && charSequence.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 < length) {
                char charAt = charSequence.charAt(i9);
                if (charAt >= 2048) {
                    i10 += encodedLengthGeneral(charSequence, i9);
                    break;
                }
                i10 += (127 - charAt) >>> 31;
                i9++;
            } else {
                break;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        throw new java.lang.IllegalArgumentException("UTF-8 length does not fit in int: " + (i10 + 4294967296L));
    }

    private static int encodedLengthGeneral(java.lang.CharSequence charSequence, int i9) {
        int length = charSequence.length();
        int i10 = 0;
        while (i9 < length) {
            char charAt = charSequence.charAt(i9);
            if (charAt < 2048) {
                i10 += (127 - charAt) >>> 31;
            } else {
                i10 += 2;
                if (55296 <= charAt && charAt <= 57343) {
                    if (java.lang.Character.codePointAt(charSequence, i9) < 65536) {
                        throw new com.google.protobuf.Utf8.UnpairedSurrogateException(i9, length);
                    }
                    i9++;
                }
            }
            i9++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int estimateConsecutiveAscii(java.nio.ByteBuffer byteBuffer, int i9, int i10) {
        int i11 = i10 - 7;
        int i12 = i9;
        while (i12 < i11 && (byteBuffer.getLong(i12) & ASCII_MASK_LONG) == 0) {
            i12 += 8;
        }
        return i12 - i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i9) {
        if (i9 > -12) {
            return -1;
        }
        return i9;
    }

    static boolean isValidUtf8(byte[] bArr) {
        return processor.isValidUtf8(bArr, 0, bArr.length);
    }

    static int partialIsValidUtf8(int i9, byte[] bArr, int i10, int i11) {
        return processor.partialIsValidUtf8(i9, bArr, i10, i11);
    }

    static java.lang.String decodeUtf8(byte[] bArr, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
        return processor.decodeUtf8(bArr, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i9, int i10) {
        if (i9 > -12 || i10 > -65) {
            return -1;
        }
        return i9 ^ (i10 << 8);
    }

    static boolean isValidUtf8(byte[] bArr, int i9, int i10) {
        return processor.isValidUtf8(bArr, i9, i10);
    }

    static int partialIsValidUtf8(int i9, java.nio.ByteBuffer byteBuffer, int i10, int i11) {
        return processor.partialIsValidUtf8(i9, byteBuffer, i10, i11);
    }

    static final class UnsafeProcessor extends com.google.protobuf.Utf8.Processor {
        UnsafeProcessor() {
        }

        static boolean isAvailable() {
            return com.google.protobuf.UnsafeUtil.hasUnsafeArrayOperations() && com.google.protobuf.UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j9, int i9) {
            int i10 = 0;
            if (i9 < 16) {
                return 0;
            }
            int i11 = 8 - (((int) j9) & 7);
            while (i10 < i11) {
                long j10 = 1 + j9;
                if (com.google.protobuf.UnsafeUtil.getByte(bArr, j9) < 0) {
                    return i10;
                }
                i10++;
                j9 = j10;
            }
            while (true) {
                int i12 = i10 + 8;
                if (i12 > i9 || (com.google.protobuf.UnsafeUtil.getLong((java.lang.Object) bArr, com.google.protobuf.UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + j9) & com.google.protobuf.Utf8.ASCII_MASK_LONG) != 0) {
                    break;
                }
                j9 += 8;
                i10 = i12;
            }
            while (i10 < i9) {
                long j11 = j9 + 1;
                if (com.google.protobuf.UnsafeUtil.getByte(bArr, j9) < 0) {
                    return i10;
                }
                i10++;
                j9 = j11;
            }
            return i9;
        }

        private static int unsafeIncompleteStateFor(byte[] bArr, int i9, long j9, int i10) {
            if (i10 == 0) {
                return com.google.protobuf.Utf8.incompleteStateFor(i9);
            }
            if (i10 == 1) {
                return com.google.protobuf.Utf8.incompleteStateFor(i9, com.google.protobuf.UnsafeUtil.getByte(bArr, j9));
            }
            if (i10 == 2) {
                return com.google.protobuf.Utf8.incompleteStateFor(i9, com.google.protobuf.UnsafeUtil.getByte(bArr, j9), com.google.protobuf.UnsafeUtil.getByte(bArr, j9 + 1));
            }
            throw new java.lang.AssertionError();
        }

        @Override // com.google.protobuf.Utf8.Processor
        java.lang.String decodeUtf8(byte[] bArr, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            java.nio.charset.Charset charset = com.google.protobuf.Internal.UTF_8;
            java.lang.String str = new java.lang.String(bArr, i9, i10, charset);
            if (str.contains("�") && !java.util.Arrays.equals(str.getBytes(charset), java.util.Arrays.copyOfRange(bArr, i9, i10 + i9))) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
            }
            return str;
        }

        @Override // com.google.protobuf.Utf8.Processor
        java.lang.String decodeUtf8Direct(java.nio.ByteBuffer byteBuffer, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            if ((i9 | i10 | ((byteBuffer.limit() - i9) - i10)) < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException(java.lang.String.format("buffer limit=%d, index=%d, limit=%d", java.lang.Integer.valueOf(byteBuffer.limit()), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
            }
            long addressOffset = com.google.protobuf.UnsafeUtil.addressOffset(byteBuffer) + i9;
            long j9 = i10 + addressOffset;
            char[] cArr = new char[i10];
            int i11 = 0;
            while (addressOffset < j9) {
                byte b9 = com.google.protobuf.UnsafeUtil.getByte(addressOffset);
                if (!com.google.protobuf.Utf8.DecodeUtil.isOneByte(b9)) {
                    break;
                }
                addressOffset++;
                com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b9, cArr, i11);
                i11++;
            }
            int i12 = i11;
            while (addressOffset < j9) {
                long j10 = addressOffset + 1;
                byte b10 = com.google.protobuf.UnsafeUtil.getByte(addressOffset);
                if (com.google.protobuf.Utf8.DecodeUtil.isOneByte(b10)) {
                    int i13 = i12 + 1;
                    com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b10, cArr, i12);
                    while (j10 < j9) {
                        byte b11 = com.google.protobuf.UnsafeUtil.getByte(j10);
                        if (!com.google.protobuf.Utf8.DecodeUtil.isOneByte(b11)) {
                            break;
                        }
                        j10++;
                        com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b11, cArr, i13);
                        i13++;
                    }
                    i12 = i13;
                    addressOffset = j10;
                } else if (com.google.protobuf.Utf8.DecodeUtil.isTwoBytes(b10)) {
                    if (j10 >= j9) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    addressOffset += 2;
                    com.google.protobuf.Utf8.DecodeUtil.handleTwoBytes(b10, com.google.protobuf.UnsafeUtil.getByte(j10), cArr, i12);
                    i12++;
                } else if (com.google.protobuf.Utf8.DecodeUtil.isThreeBytes(b10)) {
                    if (j10 >= j9 - 1) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j11 = 2 + addressOffset;
                    addressOffset += 3;
                    com.google.protobuf.Utf8.DecodeUtil.handleThreeBytes(b10, com.google.protobuf.UnsafeUtil.getByte(j10), com.google.protobuf.UnsafeUtil.getByte(j11), cArr, i12);
                    i12++;
                } else {
                    if (j10 >= j9 - 2) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b12 = com.google.protobuf.UnsafeUtil.getByte(j10);
                    long j12 = addressOffset + 3;
                    byte b13 = com.google.protobuf.UnsafeUtil.getByte(2 + addressOffset);
                    addressOffset += 4;
                    com.google.protobuf.Utf8.DecodeUtil.handleFourBytes(b10, b12, b13, com.google.protobuf.UnsafeUtil.getByte(j12), cArr, i12);
                    i12 += 2;
                }
            }
            return new java.lang.String(cArr, 0, i12);
        }

        @Override // com.google.protobuf.Utf8.Processor
        int encodeUtf8(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10) {
            long j9;
            long j10;
            long j11;
            int i11;
            char charAt;
            long j12 = i9;
            long j13 = i10 + j12;
            int length = charSequence.length();
            if (length > i10 || bArr.length - i10 < i9) {
                throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i9 + i10));
            }
            int i12 = 0;
            while (true) {
                j9 = 1;
                if (i12 >= length || (charAt = charSequence.charAt(i12)) >= 128) {
                    break;
                }
                com.google.protobuf.UnsafeUtil.putByte(bArr, j12, (byte) charAt);
                i12++;
                j12 = 1 + j12;
            }
            if (i12 == length) {
                return (int) j12;
            }
            while (i12 < length) {
                char charAt2 = charSequence.charAt(i12);
                if (charAt2 < 128 && j12 < j13) {
                    com.google.protobuf.UnsafeUtil.putByte(bArr, j12, (byte) charAt2);
                    j11 = j13;
                    j10 = j9;
                    j12 += j9;
                } else if (charAt2 >= 2048 || j12 > j13 - 2) {
                    j10 = j9;
                    if ((charAt2 >= 55296 && 57343 >= charAt2) || j12 > j13 - 3) {
                        j11 = j13;
                        if (j12 > j11 - 4) {
                            if (55296 <= charAt2 && charAt2 <= 57343 && ((i11 = i12 + 1) == length || !java.lang.Character.isSurrogatePair(charAt2, charSequence.charAt(i11)))) {
                                throw new com.google.protobuf.Utf8.UnpairedSurrogateException(i12, length);
                            }
                            throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + j12);
                        }
                        int i13 = i12 + 1;
                        if (i13 != length) {
                            char charAt3 = charSequence.charAt(i13);
                            if (java.lang.Character.isSurrogatePair(charAt2, charAt3)) {
                                int codePoint = java.lang.Character.toCodePoint(charAt2, charAt3);
                                com.google.protobuf.UnsafeUtil.putByte(bArr, j12, (byte) ((codePoint >>> 18) | 240));
                                com.google.protobuf.UnsafeUtil.putByte(bArr, j12 + j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j14 = j12 + 3;
                                com.google.protobuf.UnsafeUtil.putByte(bArr, j12 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j12 += 4;
                                com.google.protobuf.UnsafeUtil.putByte(bArr, j14, (byte) ((codePoint & 63) | 128));
                                i12 = i13;
                            } else {
                                i12 = i13;
                            }
                        }
                        throw new com.google.protobuf.Utf8.UnpairedSurrogateException(i12 - 1, length);
                    }
                    com.google.protobuf.UnsafeUtil.putByte(bArr, j12, (byte) ((charAt2 >>> '\f') | 480));
                    j11 = j13;
                    long j15 = j12 + 2;
                    com.google.protobuf.UnsafeUtil.putByte(bArr, j12 + j10, (byte) (((charAt2 >>> 6) & 63) | 128));
                    j12 += 3;
                    com.google.protobuf.UnsafeUtil.putByte(bArr, j15, (byte) ((charAt2 & '?') | 128));
                } else {
                    j10 = j9;
                    long j16 = j12 + j10;
                    com.google.protobuf.UnsafeUtil.putByte(bArr, j12, (byte) ((charAt2 >>> 6) | 960));
                    j12 += 2;
                    com.google.protobuf.UnsafeUtil.putByte(bArr, j16, (byte) ((charAt2 & '?') | 128));
                    j11 = j13;
                }
                i12++;
                j9 = j10;
                j13 = j11;
            }
            return (int) j12;
        }

        @Override // com.google.protobuf.Utf8.Processor
        void encodeUtf8Direct(java.lang.CharSequence charSequence, java.nio.ByteBuffer byteBuffer) {
            long j9;
            char c9;
            long j10;
            long j11;
            long j12;
            int i9;
            char charAt;
            long addressOffset = com.google.protobuf.UnsafeUtil.addressOffset(byteBuffer);
            long position = byteBuffer.position() + addressOffset;
            long limit = byteBuffer.limit() + addressOffset;
            int length = charSequence.length();
            if (length > limit - position) {
                throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + byteBuffer.limit());
            }
            int i10 = 0;
            while (true) {
                j9 = 1;
                c9 = 128;
                if (i10 >= length || (charAt = charSequence.charAt(i10)) >= 128) {
                    break;
                }
                com.google.protobuf.UnsafeUtil.putByte(position, (byte) charAt);
                i10++;
                position = 1 + position;
            }
            if (i10 == length) {
                byteBuffer.position((int) (position - addressOffset));
                return;
            }
            while (i10 < length) {
                char charAt2 = charSequence.charAt(i10);
                if (charAt2 >= c9 || position >= limit) {
                    j10 = j9;
                    if (charAt2 < 2048 && position <= limit - 2) {
                        long j13 = position + j10;
                        com.google.protobuf.UnsafeUtil.putByte(position, (byte) ((charAt2 >>> 6) | 960));
                        position += 2;
                        com.google.protobuf.UnsafeUtil.putByte(j13, (byte) ((charAt2 & '?') | 128));
                        j11 = addressOffset;
                        j12 = limit;
                    } else {
                        if ((charAt2 >= 55296 && 57343 >= charAt2) || position > limit - 3) {
                            j11 = addressOffset;
                            j12 = limit;
                            if (position > j12 - 4) {
                                if (55296 <= charAt2 && charAt2 <= 57343 && ((i9 = i10 + 1) == length || !java.lang.Character.isSurrogatePair(charAt2, charSequence.charAt(i9)))) {
                                    throw new com.google.protobuf.Utf8.UnpairedSurrogateException(i10, length);
                                }
                                throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + position);
                            }
                            int i11 = i10 + 1;
                            if (i11 != length) {
                                char charAt3 = charSequence.charAt(i11);
                                if (java.lang.Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = java.lang.Character.toCodePoint(charAt2, charAt3);
                                    com.google.protobuf.UnsafeUtil.putByte(position, (byte) ((codePoint >>> 18) | 240));
                                    com.google.protobuf.UnsafeUtil.putByte(position + j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j14 = position + 3;
                                    com.google.protobuf.UnsafeUtil.putByte(position + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    position += 4;
                                    com.google.protobuf.UnsafeUtil.putByte(j14, (byte) ((codePoint & 63) | 128));
                                    i10 = i11;
                                } else {
                                    i10 = i11;
                                }
                            }
                            throw new com.google.protobuf.Utf8.UnpairedSurrogateException(i10 - 1, length);
                        }
                        com.google.protobuf.UnsafeUtil.putByte(position, (byte) ((charAt2 >>> '\f') | 480));
                        j11 = addressOffset;
                        long j15 = position + 2;
                        j12 = limit;
                        com.google.protobuf.UnsafeUtil.putByte(position + j10, (byte) (((charAt2 >>> 6) & 63) | 128));
                        position += 3;
                        com.google.protobuf.UnsafeUtil.putByte(j15, (byte) ((charAt2 & '?') | 128));
                    }
                } else {
                    com.google.protobuf.UnsafeUtil.putByte(position, (byte) charAt2);
                    j11 = addressOffset;
                    j12 = limit;
                    position += j9;
                    j10 = j9;
                }
                i10++;
                j9 = j10;
                addressOffset = j11;
                limit = j12;
                c9 = 128;
            }
            byteBuffer.position((int) (position - addressOffset));
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r13, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x009e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r13, r1) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int partialIsValidUtf8(int r12, byte[] r13, int r14, int r15) {
            /*
                Method dump skipped, instructions count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r1) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r1) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a3, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r1) > (-65)) goto L57;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int partialIsValidUtf8Direct(int r11, java.nio.ByteBuffer r12, int r13, int r14) {
            /*
                Method dump skipped, instructions count: 212
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8Direct(int, java.nio.ByteBuffer, int, int):int");
        }

        private static int unsafeEstimateConsecutiveAscii(long j9, int i9) {
            if (i9 < 16) {
                return 0;
            }
            int i10 = (int) ((-j9) & 7);
            int i11 = i10;
            while (i11 > 0) {
                long j10 = 1 + j9;
                if (com.google.protobuf.UnsafeUtil.getByte(j9) < 0) {
                    return i10 - i11;
                }
                i11--;
                j9 = j10;
            }
            int i12 = i9 - i10;
            while (i12 >= 8 && (com.google.protobuf.UnsafeUtil.getLong(j9) & com.google.protobuf.Utf8.ASCII_MASK_LONG) == 0) {
                j9 += 8;
                i12 -= 8;
            }
            return i9 - i12;
        }

        private static int unsafeIncompleteStateFor(long j9, int i9, int i10) {
            if (i10 == 0) {
                return com.google.protobuf.Utf8.incompleteStateFor(i9);
            }
            if (i10 == 1) {
                return com.google.protobuf.Utf8.incompleteStateFor(i9, com.google.protobuf.UnsafeUtil.getByte(j9));
            }
            if (i10 == 2) {
                return com.google.protobuf.Utf8.incompleteStateFor(i9, com.google.protobuf.UnsafeUtil.getByte(j9), com.google.protobuf.UnsafeUtil.getByte(j9 + 1));
            }
            throw new java.lang.AssertionError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x0039, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static int partialIsValidUtf8(byte[] r10, long r11, int r13) {
            /*
                int r0 = unsafeEstimateConsecutiveAscii(r10, r11, r13)
                int r13 = r13 - r0
                long r0 = (long) r0
                long r11 = r11 + r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r13 <= 0) goto L1a
                long r4 = r11 + r2
                byte r1 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r1 < 0) goto L19
                int r13 = r13 + (-1)
                r11 = r4
                goto L9
            L19:
                r11 = r4
            L1a:
                if (r13 != 0) goto L1d
                return r0
            L1d:
                int r0 = r13 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r13 = r13 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r11
                byte r11 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r11 <= r6) goto L37
                goto L39
            L37:
                r11 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = unsafeIncompleteStateFor(r10, r1, r11, r0)
                return r10
            L48:
                int r13 = r13 + (-3)
                long r2 = r2 + r11
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r11 = r11 + r8
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = unsafeIncompleteStateFor(r10, r1, r11, r0)
                return r10
            L6d:
                int r13 = r13 + (-4)
                long r2 = r2 + r11
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r11)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r11
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r11 = r11 + r0
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10, r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(byte[], long, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x0039, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static int partialIsValidUtf8(long r10, int r12) {
            /*
                int r0 = unsafeEstimateConsecutiveAscii(r10, r12)
                long r1 = (long) r0
                long r10 = r10 + r1
                int r12 = r12 - r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r12 <= 0) goto L1a
                long r4 = r10 + r2
                byte r1 = com.google.protobuf.UnsafeUtil.getByte(r10)
                if (r1 < 0) goto L19
                int r12 = r12 + (-1)
                r10 = r4
                goto L9
            L19:
                r10 = r4
            L1a:
                if (r12 != 0) goto L1d
                return r0
            L1d:
                int r0 = r12 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r12 = r12 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r10
                byte r10 = com.google.protobuf.UnsafeUtil.getByte(r10)
                if (r10 <= r6) goto L37
                goto L39
            L37:
                r10 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = unsafeIncompleteStateFor(r10, r1, r0)
                return r10
            L48:
                int r12 = r12 + (-3)
                long r2 = r2 + r10
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r10 = r10 + r8
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = unsafeIncompleteStateFor(r10, r1, r0)
                return r10
            L6d:
                int r12 = r12 + (-4)
                long r2 = r2 + r10
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r10)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r10
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r10 = r10 + r0
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(long, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i9, int i10, int i11) {
        if (i9 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i9 ^ (i10 << 8)) ^ (i11 << 16);
    }

    static boolean isValidUtf8(java.nio.ByteBuffer byteBuffer) {
        return processor.isValidUtf8(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(byte[] bArr, int i9, int i10) {
        byte b9 = bArr[i9 - 1];
        int i11 = i10 - i9;
        if (i11 == 0) {
            return incompleteStateFor(b9);
        }
        if (i11 == 1) {
            return incompleteStateFor(b9, bArr[i9]);
        }
        if (i11 == 2) {
            return incompleteStateFor(b9, bArr[i9], bArr[i9 + 1]);
        }
        throw new java.lang.AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11) {
        if (i11 == 0) {
            return incompleteStateFor(i9);
        }
        if (i11 == 1) {
            return incompleteStateFor(i9, byteBuffer.get(i10));
        }
        if (i11 == 2) {
            return incompleteStateFor(i9, byteBuffer.get(i10), byteBuffer.get(i10 + 1));
        }
        throw new java.lang.AssertionError();
    }

    static final class SafeProcessor extends com.google.protobuf.Utf8.Processor {
        SafeProcessor() {
        }

        private static int partialIsValidUtf8NonAscii(byte[] bArr, int i9, int i10) {
            while (i9 < i10) {
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 < 0) {
                    if (b9 < -32) {
                        if (i11 >= i10) {
                            return b9;
                        }
                        if (b9 >= -62) {
                            i9 += 2;
                            if (bArr[i11] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b9 >= -16) {
                        if (i11 >= i10 - 2) {
                            return com.google.protobuf.Utf8.incompleteStateFor(bArr, i11, i10);
                        }
                        int i12 = i9 + 2;
                        byte b10 = bArr[i11];
                        if (b10 <= -65 && (((b9 << 28) + (b10 + 112)) >> 30) == 0) {
                            int i13 = i9 + 3;
                            if (bArr[i12] <= -65) {
                                i9 += 4;
                                if (bArr[i13] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i11 >= i10 - 1) {
                        return com.google.protobuf.Utf8.incompleteStateFor(bArr, i11, i10);
                    }
                    int i14 = i9 + 2;
                    byte b11 = bArr[i11];
                    if (b11 <= -65 && ((b9 != -32 || b11 >= -96) && (b9 != -19 || b11 < -96))) {
                        i9 += 3;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                i9 = i11;
            }
            return 0;
        }

        @Override // com.google.protobuf.Utf8.Processor
        java.lang.String decodeUtf8(byte[] bArr, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException(java.lang.String.format("buffer length=%d, index=%d, size=%d", java.lang.Integer.valueOf(bArr.length), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
            }
            int i11 = i9 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i9 < i11) {
                byte b9 = bArr[i9];
                if (!com.google.protobuf.Utf8.DecodeUtil.isOneByte(b9)) {
                    break;
                }
                i9++;
                com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b9, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i9 < i11) {
                int i14 = i9 + 1;
                byte b10 = bArr[i9];
                if (com.google.protobuf.Utf8.DecodeUtil.isOneByte(b10)) {
                    int i15 = i13 + 1;
                    com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b10, cArr, i13);
                    while (i14 < i11) {
                        byte b11 = bArr[i14];
                        if (!com.google.protobuf.Utf8.DecodeUtil.isOneByte(b11)) {
                            break;
                        }
                        i14++;
                        com.google.protobuf.Utf8.DecodeUtil.handleOneByte(b11, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i9 = i14;
                } else if (com.google.protobuf.Utf8.DecodeUtil.isTwoBytes(b10)) {
                    if (i14 >= i11) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    i9 += 2;
                    com.google.protobuf.Utf8.DecodeUtil.handleTwoBytes(b10, bArr[i14], cArr, i13);
                    i13++;
                } else if (com.google.protobuf.Utf8.DecodeUtil.isThreeBytes(b10)) {
                    if (i14 >= i11 - 1) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i16 = i9 + 2;
                    i9 += 3;
                    com.google.protobuf.Utf8.DecodeUtil.handleThreeBytes(b10, bArr[i14], bArr[i16], cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b12 = bArr[i14];
                    int i17 = i9 + 3;
                    byte b13 = bArr[i9 + 2];
                    i9 += 4;
                    com.google.protobuf.Utf8.DecodeUtil.handleFourBytes(b10, b12, b13, bArr[i17], cArr, i13);
                    i13 += 2;
                }
            }
            return new java.lang.String(cArr, 0, i13);
        }

        @Override // com.google.protobuf.Utf8.Processor
        java.lang.String decodeUtf8Direct(java.nio.ByteBuffer byteBuffer, int i9, int i10) throws com.google.protobuf.InvalidProtocolBufferException {
            return decodeUtf8Default(byteBuffer, i9, i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        
            return r10 + r0;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int encodeUtf8(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.encodeUtf8(java.lang.CharSequence, byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        void encodeUtf8Direct(java.lang.CharSequence charSequence, java.nio.ByteBuffer byteBuffer) {
            encodeUtf8Default(charSequence, byteBuffer);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = com.google.protobuf.Utf8.access$000(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = com.google.protobuf.Utf8.access$000(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = com.google.protobuf.Utf8.access$100(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = partialIsValidUtf8(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        int partialIsValidUtf8Direct(int i9, java.nio.ByteBuffer byteBuffer, int i10, int i11) {
            return partialIsValidUtf8Default(i9, byteBuffer, i10, i11);
        }

        private static int partialIsValidUtf8(byte[] bArr, int i9, int i10) {
            while (i9 < i10 && bArr[i9] >= 0) {
                i9++;
            }
            if (i9 >= i10) {
                return 0;
            }
            return partialIsValidUtf8NonAscii(bArr, i9, i10);
        }
    }
}
