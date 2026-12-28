package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.j0.b f9546a;

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) {
            if (m(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || m(b11) || m(b12)) {
                throw androidx.datastore.preferences.protobuf.C0830v.d();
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
                throw androidx.datastore.preferences.protobuf.C0830v.d();
            }
            cArr[i9] = (char) (((b9 & 15) << 12) | (r(b10) << 6) | r(b11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b9, byte b10, char[] cArr, int i9) {
            if (b9 < -62 || m(b10)) {
                throw androidx.datastore.preferences.protobuf.C0830v.d();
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

        abstract int b(java.lang.String str, byte[] bArr, int i9, int i10);
    }

    static final class c extends androidx.datastore.preferences.protobuf.j0.b {
        c() {
        }

        @Override // androidx.datastore.preferences.protobuf.j0.b
        java.lang.String a(byte[] bArr, int i9, int i10) {
            if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException(java.lang.String.format("buffer length=%d, index=%d, size=%d", java.lang.Integer.valueOf(bArr.length), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
            }
            int i11 = i9 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i9 < i11) {
                byte b9 = bArr[i9];
                if (!androidx.datastore.preferences.protobuf.j0.a.n(b9)) {
                    break;
                }
                i9++;
                androidx.datastore.preferences.protobuf.j0.a.i(b9, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i9 < i11) {
                int i14 = i9 + 1;
                byte b10 = bArr[i9];
                if (androidx.datastore.preferences.protobuf.j0.a.n(b10)) {
                    int i15 = i13 + 1;
                    androidx.datastore.preferences.protobuf.j0.a.i(b10, cArr, i13);
                    while (i14 < i11) {
                        byte b11 = bArr[i14];
                        if (!androidx.datastore.preferences.protobuf.j0.a.n(b11)) {
                            break;
                        }
                        i14++;
                        androidx.datastore.preferences.protobuf.j0.a.i(b11, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i9 = i14;
                } else if (androidx.datastore.preferences.protobuf.j0.a.p(b10)) {
                    if (i14 >= i11) {
                        throw androidx.datastore.preferences.protobuf.C0830v.d();
                    }
                    i9 += 2;
                    androidx.datastore.preferences.protobuf.j0.a.k(b10, bArr[i14], cArr, i13);
                    i13++;
                } else if (androidx.datastore.preferences.protobuf.j0.a.o(b10)) {
                    if (i14 >= i11 - 1) {
                        throw androidx.datastore.preferences.protobuf.C0830v.d();
                    }
                    int i16 = i9 + 2;
                    i9 += 3;
                    androidx.datastore.preferences.protobuf.j0.a.j(b10, bArr[i14], bArr[i16], cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw androidx.datastore.preferences.protobuf.C0830v.d();
                    }
                    byte b12 = bArr[i14];
                    int i17 = i9 + 3;
                    byte b13 = bArr[i9 + 2];
                    i9 += 4;
                    androidx.datastore.preferences.protobuf.j0.a.h(b10, b12, b13, bArr[i17], cArr, i13);
                    i13 += 2;
                }
            }
            return new java.lang.String(cArr, 0, i13);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        
            return r10 + r0;
         */
        @Override // androidx.datastore.preferences.protobuf.j0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int b(java.lang.String r8, byte[] r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.j0.c.b(java.lang.String, byte[], int, int):int");
        }
    }

    static class d extends java.lang.IllegalArgumentException {
        d(int i9, int i10) {
            super("Unpaired surrogate at index " + i9 + " of " + i10);
        }
    }

    static final class e extends androidx.datastore.preferences.protobuf.j0.b {
        e() {
        }

        static boolean c() {
            return androidx.datastore.preferences.protobuf.i0.B() && androidx.datastore.preferences.protobuf.i0.C();
        }

        @Override // androidx.datastore.preferences.protobuf.j0.b
        java.lang.String a(byte[] bArr, int i9, int i10) {
            java.nio.charset.Charset charset = androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b;
            java.lang.String str = new java.lang.String(bArr, i9, i10, charset);
            if (str.indexOf(65533) >= 0 && !java.util.Arrays.equals(str.getBytes(charset), java.util.Arrays.copyOfRange(bArr, i9, i10 + i9))) {
                throw androidx.datastore.preferences.protobuf.C0830v.d();
            }
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.j0.b
        int b(java.lang.String str, byte[] bArr, int i9, int i10) {
            long j9;
            long j10;
            long j11;
            int i11;
            char charAt;
            long j12 = i9;
            long j13 = i10 + j12;
            int length = str.length();
            if (length > i10 || bArr.length - i10 < i9) {
                throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i9 + i10));
            }
            int i12 = 0;
            while (true) {
                j9 = 1;
                if (i12 >= length || (charAt = str.charAt(i12)) >= 128) {
                    break;
                }
                androidx.datastore.preferences.protobuf.i0.H(bArr, j12, (byte) charAt);
                i12++;
                j12 = 1 + j12;
            }
            if (i12 == length) {
                return (int) j12;
            }
            while (i12 < length) {
                char charAt2 = str.charAt(i12);
                if (charAt2 < 128 && j12 < j13) {
                    androidx.datastore.preferences.protobuf.i0.H(bArr, j12, (byte) charAt2);
                    j11 = j13;
                    j10 = j9;
                    j12 += j9;
                } else if (charAt2 >= 2048 || j12 > j13 - 2) {
                    j10 = j9;
                    if ((charAt2 >= 55296 && 57343 >= charAt2) || j12 > j13 - 3) {
                        j11 = j13;
                        if (j12 > j11 - 4) {
                            if (55296 <= charAt2 && charAt2 <= 57343 && ((i11 = i12 + 1) == length || !java.lang.Character.isSurrogatePair(charAt2, str.charAt(i11)))) {
                                throw new androidx.datastore.preferences.protobuf.j0.d(i12, length);
                            }
                            throw new java.lang.ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + j12);
                        }
                        int i13 = i12 + 1;
                        if (i13 != length) {
                            char charAt3 = str.charAt(i13);
                            if (java.lang.Character.isSurrogatePair(charAt2, charAt3)) {
                                int codePoint = java.lang.Character.toCodePoint(charAt2, charAt3);
                                androidx.datastore.preferences.protobuf.i0.H(bArr, j12, (byte) ((codePoint >>> 18) | 240));
                                androidx.datastore.preferences.protobuf.i0.H(bArr, j12 + j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j14 = j12 + 3;
                                androidx.datastore.preferences.protobuf.i0.H(bArr, j12 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j12 += 4;
                                androidx.datastore.preferences.protobuf.i0.H(bArr, j14, (byte) ((codePoint & 63) | 128));
                                i12 = i13;
                            } else {
                                i12 = i13;
                            }
                        }
                        throw new androidx.datastore.preferences.protobuf.j0.d(i12 - 1, length);
                    }
                    androidx.datastore.preferences.protobuf.i0.H(bArr, j12, (byte) ((charAt2 >>> '\f') | 480));
                    j11 = j13;
                    long j15 = j12 + 2;
                    androidx.datastore.preferences.protobuf.i0.H(bArr, j12 + j10, (byte) (((charAt2 >>> 6) & 63) | 128));
                    j12 += 3;
                    androidx.datastore.preferences.protobuf.i0.H(bArr, j15, (byte) ((charAt2 & '?') | 128));
                } else {
                    j10 = j9;
                    long j16 = j12 + j10;
                    androidx.datastore.preferences.protobuf.i0.H(bArr, j12, (byte) ((charAt2 >>> 6) | 960));
                    j12 += 2;
                    androidx.datastore.preferences.protobuf.i0.H(bArr, j16, (byte) ((charAt2 & '?') | 128));
                    j11 = j13;
                }
                i12++;
                j9 = j10;
                j13 = j11;
            }
            return (int) j12;
        }
    }

    static {
        f9546a = (!androidx.datastore.preferences.protobuf.j0.e.c() || androidx.datastore.preferences.protobuf.AbstractC0813d.c()) ? new androidx.datastore.preferences.protobuf.j0.c() : new androidx.datastore.preferences.protobuf.j0.e();
    }

    static java.lang.String a(byte[] bArr, int i9, int i10) {
        return f9546a.a(bArr, i9, i10);
    }

    static int b(java.lang.String str, byte[] bArr, int i9, int i10) {
        return f9546a.b(str, bArr, i9, i10);
    }

    static int c(java.lang.String str) {
        int length = str.length();
        int i9 = 0;
        while (i9 < length && str.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 < length) {
                char charAt = str.charAt(i9);
                if (charAt >= 2048) {
                    i10 += d(str, i9);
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

    private static int d(java.lang.String str, int i9) {
        int length = str.length();
        int i10 = 0;
        while (i9 < length) {
            char charAt = str.charAt(i9);
            if (charAt < 2048) {
                i10 += (127 - charAt) >>> 31;
            } else {
                i10 += 2;
                if (55296 <= charAt && charAt <= 57343) {
                    if (java.lang.Character.codePointAt(str, i9) < 65536) {
                        throw new androidx.datastore.preferences.protobuf.j0.d(i9, length);
                    }
                    i9++;
                }
            }
            i9++;
        }
        return i10;
    }
}
