package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g2 extends com.google.android.gms.internal.drive.d2 {
    g2() {
    }

    private static int d(byte[] bArr, int i9, long j9, int i10) {
        int c9;
        int k9;
        int e9;
        if (i10 == 0) {
            c9 = com.google.android.gms.internal.drive.c2.c(i9);
            return c9;
        }
        if (i10 == 1) {
            k9 = com.google.android.gms.internal.drive.c2.k(i9, com.google.android.gms.internal.drive.a2.a(bArr, j9));
            return k9;
        }
        if (i10 != 2) {
            throw new java.lang.AssertionError();
        }
        e9 = com.google.android.gms.internal.drive.c2.e(i9, com.google.android.gms.internal.drive.a2.a(bArr, j9), com.google.android.gms.internal.drive.a2.a(bArr, j9 + 1));
        return e9;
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
    final int b(java.lang.CharSequence charSequence, byte[] bArr, int i9, int i10) {
        long j9;
        long j10;
        long j11;
        int i11;
        char charAt;
        long j12 = i9;
        long j13 = i10 + j12;
        int length = charSequence.length();
        if (length > i10 || bArr.length - i10 < i9) {
            char charAt2 = charSequence.charAt(length - 1);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(charAt2);
            sb.append(" at index ");
            sb.append(i9 + i10);
            throw new java.lang.ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i12 = 0;
        while (true) {
            j9 = 1;
            if (i12 >= length || (charAt = charSequence.charAt(i12)) >= 128) {
                break;
            }
            com.google.android.gms.internal.drive.a2.i(bArr, j12, (byte) charAt);
            i12++;
            j12 = 1 + j12;
        }
        if (i12 == length) {
            return (int) j12;
        }
        while (i12 < length) {
            char charAt3 = charSequence.charAt(i12);
            if (charAt3 < 128 && j12 < j13) {
                com.google.android.gms.internal.drive.a2.i(bArr, j12, (byte) charAt3);
                j11 = j13;
                j10 = j9;
                j12 += j9;
            } else if (charAt3 >= 2048 || j12 > j13 - 2) {
                j10 = j9;
                if ((charAt3 >= 55296 && 57343 >= charAt3) || j12 > j13 - 3) {
                    j11 = j13;
                    if (j12 > j11 - 4) {
                        if (55296 <= charAt3 && charAt3 <= 57343 && ((i11 = i12 + 1) == length || !java.lang.Character.isSurrogatePair(charAt3, charSequence.charAt(i11)))) {
                            throw new com.google.android.gms.internal.drive.f2(i12, length);
                        }
                        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(charAt3);
                        sb2.append(" at index ");
                        sb2.append(j12);
                        throw new java.lang.ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i13 = i12 + 1;
                    if (i13 != length) {
                        char charAt4 = charSequence.charAt(i13);
                        if (java.lang.Character.isSurrogatePair(charAt3, charAt4)) {
                            int codePoint = java.lang.Character.toCodePoint(charAt3, charAt4);
                            com.google.android.gms.internal.drive.a2.i(bArr, j12, (byte) ((codePoint >>> 18) | 240));
                            com.google.android.gms.internal.drive.a2.i(bArr, j12 + j10, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j14 = j12 + 3;
                            com.google.android.gms.internal.drive.a2.i(bArr, j12 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                            j12 += 4;
                            com.google.android.gms.internal.drive.a2.i(bArr, j14, (byte) ((codePoint & 63) | 128));
                            i12 = i13;
                        } else {
                            i12 = i13;
                        }
                    }
                    throw new com.google.android.gms.internal.drive.f2(i12 - 1, length);
                }
                com.google.android.gms.internal.drive.a2.i(bArr, j12, (byte) ((charAt3 >>> '\f') | 480));
                j11 = j13;
                long j15 = j12 + 2;
                com.google.android.gms.internal.drive.a2.i(bArr, j12 + j10, (byte) (((charAt3 >>> 6) & 63) | 128));
                j12 += 3;
                com.google.android.gms.internal.drive.a2.i(bArr, j15, (byte) ((charAt3 & '?') | 128));
            } else {
                j10 = j9;
                long j16 = j12 + j10;
                com.google.android.gms.internal.drive.a2.i(bArr, j12, (byte) ((charAt3 >>> 6) | 960));
                j12 += 2;
                com.google.android.gms.internal.drive.a2.i(bArr, j16, (byte) ((charAt3 & '?') | 128));
                j11 = j13;
            }
            i12++;
            j9 = j10;
            j13 = j11;
        }
        return (int) j12;
    }
}
