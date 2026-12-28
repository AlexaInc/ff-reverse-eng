package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.p0.b f21676a;

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) {
            if (m(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || m(b11) || m(b12)) {
                throw com.google.crypto.tink.shaded.protobuf.A.d();
            }
            int r9 = ((b9 & 7) << 18) | (r(b10) << 12) | (r(b11) << 6) | r(b12);
            cArr[i9] = l(r9);
            cArr[i9 + 1] = q(r9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b9, char[] cArr, int i9) {
            cArr[i9] = (char) b9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b9, byte b10, byte b11, char[] cArr, int i9) {
            if (m(b10) || ((b9 == -32 && b10 < -96) || ((b9 == -19 && b10 >= -96) || m(b11)))) {
                throw com.google.crypto.tink.shaded.protobuf.A.d();
            }
            cArr[i9] = (char) (((b9 & 15) << 12) | (r(b10) << 6) | r(b11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b9, byte b10, char[] cArr, int i9) {
            if (b9 < -62 || m(b10)) {
                throw com.google.crypto.tink.shaded.protobuf.A.d();
            }
            cArr[i9] = (char) (((b9 & 31) << 6) | r(b10));
        }

        private static char l(int i9) {
            return (char) ((i9 >>> 10) + 55232);
        }

        private static boolean m(byte b9) {
            return b9 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b9) {
            return b9 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b9) {
            return b9 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b9) {
            return b9 < -32;
        }

        private static char q(int i9) {
            return (char) ((i9 & 1023) + 56320);
        }

        private static int r(byte b9) {
            return b9 & 63;
        }
    }

    static abstract class b {
        b() {
        }

        abstract java.lang.String a(byte[] bArr, int i9, int i10);

        abstract int b(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10);

        final boolean c(byte[] bArr, int i9, int i10) {
            return d(0, bArr, i9, i10) == 0;
        }

        abstract int d(int i9, byte[] bArr, int i10, int i11);
    }

    static final class c extends com.google.crypto.tink.shaded.protobuf.p0.b {
        c() {
        }

        private static int e(byte[] bArr, int i9, int i10) {
            while (i9 < i10 && bArr[i9] >= 0) {
                i9++;
            }
            if (i9 >= i10) {
                return 0;
            }
            return f(bArr, i9, i10);
        }

        private static int f(byte[] bArr, int i9, int i10) {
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
                            return com.google.crypto.tink.shaded.protobuf.p0.l(bArr, i11, i10);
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
                        return com.google.crypto.tink.shaded.protobuf.p0.l(bArr, i11, i10);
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

        @Override // com.google.crypto.tink.shaded.protobuf.p0.b
        java.lang.String a(byte[] bArr, int i9, int i10) {
            if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException(java.lang.String.format("buffer length=%d, index=%d, size=%d", java.lang.Integer.valueOf(bArr.length), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
            }
            int i11 = i9 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i9 < i11) {
                byte b9 = bArr[i9];
                if (!com.google.crypto.tink.shaded.protobuf.p0.a.n(b9)) {
                    break;
                }
                i9++;
                com.google.crypto.tink.shaded.protobuf.p0.a.i(b9, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i9 < i11) {
                int i14 = i9 + 1;
                byte b10 = bArr[i9];
                if (com.google.crypto.tink.shaded.protobuf.p0.a.n(b10)) {
                    int i15 = i13 + 1;
                    com.google.crypto.tink.shaded.protobuf.p0.a.i(b10, cArr, i13);
                    while (i14 < i11) {
                        byte b11 = bArr[i14];
                        if (!com.google.crypto.tink.shaded.protobuf.p0.a.n(b11)) {
                            break;
                        }
                        i14++;
                        com.google.crypto.tink.shaded.protobuf.p0.a.i(b11, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i9 = i14;
                } else if (com.google.crypto.tink.shaded.protobuf.p0.a.p(b10)) {
                    if (i14 >= i11) {
                        throw com.google.crypto.tink.shaded.protobuf.A.d();
                    }
                    i9 += 2;
                    com.google.crypto.tink.shaded.protobuf.p0.a.k(b10, bArr[i14], cArr, i13);
                    i13++;
                } else if (com.google.crypto.tink.shaded.protobuf.p0.a.o(b10)) {
                    if (i14 >= i11 - 1) {
                        throw com.google.crypto.tink.shaded.protobuf.A.d();
                    }
                    int i16 = i9 + 2;
                    i9 += 3;
                    com.google.crypto.tink.shaded.protobuf.p0.a.j(b10, bArr[i14], bArr[i16], cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw com.google.crypto.tink.shaded.protobuf.A.d();
                    }
                    byte b12 = bArr[i14];
                    int i17 = i9 + 3;
                    byte b13 = bArr[i9 + 2];
                    i9 += 4;
                    com.google.crypto.tink.shaded.protobuf.p0.a.h(b10, b12, b13, bArr[i17], cArr, i13);
                    i13 += 2;
                }
            }
            return new java.lang.String(cArr, 0, i13);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        
            return r10 + r0;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.p0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int b(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.p0.c.b(java.lang.CharSequence, byte[], int, int):int");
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
        @Override // com.google.crypto.tink.shaded.protobuf.p0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int d(int r7, byte[] r8, int r9, int r10) {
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
                int r7 = com.google.crypto.tink.shaded.protobuf.p0.a(r0, r9)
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
                int r7 = com.google.crypto.tink.shaded.protobuf.p0.a(r0, r1)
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
                int r7 = com.google.crypto.tink.shaded.protobuf.p0.b(r0, r1, r7)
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
                int r7 = e(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.p0.c.d(int, byte[], int, int):int");
        }
    }

    static class d extends java.lang.IllegalArgumentException {
        d(int i9, int i10) {
            super("Unpaired surrogate at index " + i9 + " of " + i10);
        }
    }

    static final class e extends com.google.crypto.tink.shaded.protobuf.p0.b {
        e() {
        }

        static boolean e() {
            return com.google.crypto.tink.shaded.protobuf.o0.E() && com.google.crypto.tink.shaded.protobuf.o0.F();
        }

        /* JADX WARN: Code restructure failed: missing block: B:69:0x0039, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static int f(byte[] r10, long r11, int r13) {
            /*
                int r0 = g(r10, r11, r13)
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
                byte r1 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r11)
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r11)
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
                int r10 = h(r10, r1, r11, r0)
                return r10
            L48:
                int r13 = r13 + (-3)
                long r2 = r2 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r11)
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
                byte r0 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = h(r10, r1, r11, r0)
                return r10
            L6d:
                int r13 = r13 + (-4)
                long r2 = r2 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r11)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r11 = r11 + r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.o0.u(r10, r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.p0.e.f(byte[], long, int):int");
        }

        private static int g(byte[] bArr, long j9, int i9) {
            int i10 = 0;
            if (i9 < 16) {
                return 0;
            }
            int i11 = 8 - (((int) j9) & 7);
            while (i10 < i11) {
                long j10 = 1 + j9;
                if (com.google.crypto.tink.shaded.protobuf.o0.u(bArr, j9) < 0) {
                    return i10;
                }
                i10++;
                j9 = j10;
            }
            while (true) {
                int i12 = i10 + 8;
                if (i12 > i9 || (com.google.crypto.tink.shaded.protobuf.o0.A(bArr, com.google.crypto.tink.shaded.protobuf.o0.f21653h + j9) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j9 += 8;
                i10 = i12;
            }
            while (i10 < i9) {
                long j11 = j9 + 1;
                if (com.google.crypto.tink.shaded.protobuf.o0.u(bArr, j9) < 0) {
                    return i10;
                }
                i10++;
                j9 = j11;
            }
            return i9;
        }

        private static int h(byte[] bArr, int i9, long j9, int i10) {
            if (i10 == 0) {
                return com.google.crypto.tink.shaded.protobuf.p0.i(i9);
            }
            if (i10 == 1) {
                return com.google.crypto.tink.shaded.protobuf.p0.j(i9, com.google.crypto.tink.shaded.protobuf.o0.u(bArr, j9));
            }
            if (i10 == 2) {
                return com.google.crypto.tink.shaded.protobuf.p0.k(i9, com.google.crypto.tink.shaded.protobuf.o0.u(bArr, j9), com.google.crypto.tink.shaded.protobuf.o0.u(bArr, j9 + 1));
            }
            throw new java.lang.AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.b
        java.lang.String a(byte[] bArr, int i9, int i10) {
            java.nio.charset.Charset charset = com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b;
            java.lang.String str = new java.lang.String(bArr, i9, i10, charset);
            if (str.contains("�") && !java.util.Arrays.equals(str.getBytes(charset), java.util.Arrays.copyOfRange(bArr, i9, i10 + i9))) {
                throw com.google.crypto.tink.shaded.protobuf.A.d();
            }
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.b
        int b(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10) {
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
                com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12, (byte) charAt);
                i12++;
                j12 = 1 + j12;
            }
            if (i12 == length) {
                return (int) j12;
            }
            while (i12 < length) {
                char charAt2 = charSequence.charAt(i12);
                if (charAt2 < 128 && j12 < j13) {
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12, (byte) charAt2);
                    j11 = j13;
                    j10 = j9;
                    j12 += j9;
                } else if (charAt2 >= 2048 || j12 > j13 - 2) {
                    j10 = j9;
                    if ((charAt2 >= 55296 && 57343 >= charAt2) || j12 > j13 - 3) {
                        j11 = j13;
                        if (j12 > j11 - 4) {
                            if (55296 <= charAt2 && charAt2 <= 57343 && ((i11 = i12 + 1) == length || !java.lang.Character.isSurrogatePair(charAt2, charSequence.charAt(i11)))) {
                                throw new com.google.crypto.tink.shaded.protobuf.p0.d(i12, length);
                            }
                            throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + j12);
                        }
                        int i13 = i12 + 1;
                        if (i13 != length) {
                            char charAt3 = charSequence.charAt(i13);
                            if (java.lang.Character.isSurrogatePair(charAt2, charAt3)) {
                                int codePoint = java.lang.Character.toCodePoint(charAt2, charAt3);
                                com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12, (byte) ((codePoint >>> 18) | 240));
                                com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12 + j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j14 = j12 + 3;
                                com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j12 += 4;
                                com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j14, (byte) ((codePoint & 63) | 128));
                                i12 = i13;
                            } else {
                                i12 = i13;
                            }
                        }
                        throw new com.google.crypto.tink.shaded.protobuf.p0.d(i12 - 1, length);
                    }
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12, (byte) ((charAt2 >>> '\f') | 480));
                    j11 = j13;
                    long j15 = j12 + 2;
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12 + j10, (byte) (((charAt2 >>> 6) & 63) | 128));
                    j12 += 3;
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j15, (byte) ((charAt2 & '?') | 128));
                } else {
                    j10 = j9;
                    long j16 = j12 + j10;
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j12, (byte) ((charAt2 >>> 6) | 960));
                    j12 += 2;
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, j16, (byte) ((charAt2 & '?') | 128));
                    j11 = j13;
                }
                i12++;
                j9 = j10;
                j13 = j11;
            }
            return (int) j12;
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.o0.u(r13, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.o0.u(r13, r1) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.p0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int d(int r12, byte[] r13, int r14, int r15) {
            /*
                Method dump skipped, instructions count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.p0.e.d(int, byte[], int, int):int");
        }
    }

    static {
        f21676a = (!com.google.crypto.tink.shaded.protobuf.p0.e.e() || com.google.crypto.tink.shaded.protobuf.AbstractC1814d.c()) ? new com.google.crypto.tink.shaded.protobuf.p0.c() : new com.google.crypto.tink.shaded.protobuf.p0.e();
    }

    static java.lang.String e(byte[] bArr, int i9, int i10) {
        return f21676a.a(bArr, i9, i10);
    }

    static int f(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10) {
        return f21676a.b(charSequence, bArr, i9, i10);
    }

    static int g(java.lang.CharSequence charSequence) {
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
                    i10 += h(charSequence, i9);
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

    private static int h(java.lang.CharSequence charSequence, int i9) {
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
                        throw new com.google.crypto.tink.shaded.protobuf.p0.d(i9, length);
                    }
                    i9++;
                }
            }
            i9++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i9) {
        if (i9 > -12) {
            return -1;
        }
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(int i9, int i10) {
        if (i9 > -12 || i10 > -65) {
            return -1;
        }
        return i9 ^ (i10 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i9, int i10, int i11) {
        if (i9 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i9 ^ (i10 << 8)) ^ (i11 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(byte[] bArr, int i9, int i10) {
        byte b9 = bArr[i9 - 1];
        int i11 = i10 - i9;
        if (i11 == 0) {
            return i(b9);
        }
        if (i11 == 1) {
            return j(b9, bArr[i9]);
        }
        if (i11 == 2) {
            return k(b9, bArr[i9], bArr[i9 + 1]);
        }
        throw new java.lang.AssertionError();
    }

    static boolean m(byte[] bArr) {
        return f21676a.c(bArr, 0, bArr.length);
    }

    static boolean n(byte[] bArr, int i9, int i10) {
        return f21676a.c(bArr, i9, i10);
    }
}
