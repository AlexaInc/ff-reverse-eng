package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e2 extends d2 {
    e2() {
    }

    @Override // com.google.android.gms.internal.drive.d2
    final int a(int i5, byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        while (i6 < i7 && bArr[i6] >= 0) {
            i6++;
        }
        if (i6 >= i7) {
            return 0;
        }
        while (i6 < i7) {
            int i10 = i6 + 1;
            byte b5 = bArr[i6];
            if (b5 < 0) {
                if (b5 < -32) {
                    if (i10 >= i7) {
                        return b5;
                    }
                    if (b5 >= -62) {
                        i6 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b5 >= -16) {
                    if (i10 >= i7 - 2) {
                        i9 = c2.i(bArr, i10, i7);
                        return i9;
                    }
                    int i11 = i6 + 2;
                    byte b6 = bArr[i10];
                    if (b6 <= -65 && (((b5 << 28) + (b6 + 112)) >> 30) == 0) {
                        int i12 = i6 + 3;
                        if (bArr[i11] <= -65) {
                            i6 += 4;
                            if (bArr[i12] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i10 >= i7 - 1) {
                    i8 = c2.i(bArr, i10, i7);
                    return i8;
                }
                int i13 = i6 + 2;
                byte b7 = bArr[i10];
                if (b7 <= -65 && ((b5 != -32 || b7 >= -96) && (b5 != -19 || b7 < -96))) {
                    i6 += 3;
                    if (bArr[i13] > -65) {
                    }
                }
                return -1;
            }
            i6 = i10;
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
