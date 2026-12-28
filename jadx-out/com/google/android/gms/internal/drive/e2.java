package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e2 extends com.google.android.gms.internal.drive.d2 {
    e2() {
    }

    @Override // com.google.android.gms.internal.drive.d2
    final int a(int i9, byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return 0;
        }
        while (i10 < i11) {
            int i14 = i10 + 1;
            byte b9 = bArr[i10];
            if (b9 < 0) {
                if (b9 < -32) {
                    if (i14 >= i11) {
                        return b9;
                    }
                    if (b9 >= -62) {
                        i10 += 2;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                if (b9 >= -16) {
                    if (i14 >= i11 - 2) {
                        i13 = com.google.android.gms.internal.drive.c2.i(bArr, i14, i11);
                        return i13;
                    }
                    int i15 = i10 + 2;
                    byte b10 = bArr[i14];
                    if (b10 <= -65 && (((b9 << 28) + (b10 + 112)) >> 30) == 0) {
                        int i16 = i10 + 3;
                        if (bArr[i15] <= -65) {
                            i10 += 4;
                            if (bArr[i16] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i14 >= i11 - 1) {
                    i12 = com.google.android.gms.internal.drive.c2.i(bArr, i14, i11);
                    return i12;
                }
                int i17 = i10 + 2;
                byte b11 = bArr[i14];
                if (b11 <= -65 && ((b9 != -32 || b11 >= -96) && (b9 != -19 || b11 < -96))) {
                    i10 += 3;
                    if (bArr[i17] > -65) {
                    }
                }
                return -1;
            }
            i10 = i14;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        return r10 + r0;
     */
    @Override // com.google.android.gms.internal.drive.d2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int b(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.e2.b(java.lang.CharSequence, byte[], int, int):int");
    }
}
