package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g2 extends d2 {
    g2() {
    }

    private static int d(byte[] bArr, int i5, long j5, int i6) {
        int c5;
        int k5;
        int e5;
        if (i6 == 0) {
            c5 = c2.c(i5);
            return c5;
        }
        if (i6 == 1) {
            k5 = c2.k(i5, a2.a(bArr, j5));
            return k5;
        }
        if (i6 != 2) {
            throw new AssertionError();
        }
        e5 = c2.e(i5, a2.a(bArr, j5), a2.a(bArr, j5 + 1));
        return e5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0064, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.internal.drive.d2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int a(int r19, byte[] r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.g2.a(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.drive.d2
    final int b(CharSequence charSequence, byte[] bArr, int i5, int i6) {
        long j5;
        long j6;
        long j7;
        int i7;
        char charAt;
        long j8 = i5;
        long j9 = i6 + j8;
        int length = charSequence.length();
        if (length > i6 || bArr.length - i6 < i5) {
            char charAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(charAt2);
            sb.append(" at index ");
            sb.append(i5 + i6);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i8 = 0;
        while (true) {
            j5 = 1;
            if (i8 >= length || (charAt = charSequence.charAt(i8)) >= 128) {
                break;
            }
            a2.i(bArr, j8, (byte) charAt);
            i8++;
            j8 = 1 + j8;
        }
        if (i8 == length) {
            return (int) j8;
        }
        while (i8 < length) {
            char charAt3 = charSequence.charAt(i8);
            if (charAt3 < 128 && j8 < j9) {
                a2.i(bArr, j8, (byte) charAt3);
                j7 = j9;
                j6 = j5;
                j8 += j5;
            } else if (charAt3 >= 2048 || j8 > j9 - 2) {
                j6 = j5;
                if ((charAt3 >= 55296 && 57343 >= charAt3) || j8 > j9 - 3) {
                    j7 = j9;
                    if (j8 > j7 - 4) {
                        if (55296 <= charAt3 && charAt3 <= 57343 && ((i7 = i8 + 1) == length || !Character.isSurrogatePair(charAt3, charSequence.charAt(i7)))) {
                            throw new f2(i8, length);
                        }
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(charAt3);
                        sb2.append(" at index ");
                        sb2.append(j8);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i9 = i8 + 1;
                    if (i9 != length) {
                        char charAt4 = charSequence.charAt(i9);
                        if (Character.isSurrogatePair(charAt3, charAt4)) {
                            int codePoint = Character.toCodePoint(charAt3, charAt4);
                            a2.i(bArr, j8, (byte) ((codePoint >>> 18) | 240));
                            a2.i(bArr, j8 + j6, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j10 = j8 + 3;
                            a2.i(bArr, j8 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                            j8 += 4;
                            a2.i(bArr, j10, (byte) ((codePoint & 63) | 128));
                            i8 = i9;
                        } else {
                            i8 = i9;
                        }
                    }
                    throw new f2(i8 - 1, length);
                }
                a2.i(bArr, j8, (byte) ((charAt3 >>> '\f') | 480));
                j7 = j9;
                long j11 = j8 + 2;
                a2.i(bArr, j8 + j6, (byte) (((charAt3 >>> 6) & 63) | 128));
                j8 += 3;
                a2.i(bArr, j11, (byte) ((charAt3 & '?') | 128));
            } else {
                j6 = j5;
                long j12 = j8 + j6;
                a2.i(bArr, j8, (byte) ((charAt3 >>> 6) | 960));
                j8 += 2;
                a2.i(bArr, j12, (byte) ((charAt3 & '?') | 128));
                j7 = j9;
            }
            i8++;
            j5 = j6;
            j9 = j7;
        }
        return (int) j8;
    }
}
