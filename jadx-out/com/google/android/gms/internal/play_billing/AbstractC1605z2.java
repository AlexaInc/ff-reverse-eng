package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.z2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1605z2 {
    static /* bridge */ /* synthetic */ void a(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) {
        if (e(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || e(b11) || e(b12)) {
            throw new com.google.android.gms.internal.play_billing.N1("Protocol message had invalid UTF-8.");
        }
        int i10 = ((b9 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
        cArr[i9] = (char) ((i10 >>> 10) + 55232);
        cArr[i9 + 1] = (char) ((i10 & 1023) + 56320);
    }

    static /* bridge */ /* synthetic */ void b(byte b9, byte b10, byte b11, char[] cArr, int i9) {
        if (!e(b10)) {
            if (b9 == -32) {
                if (b10 >= -96) {
                    b9 = -32;
                }
            }
            if (b9 == -19) {
                if (b10 < -96) {
                    b9 = -19;
                }
            }
            if (!e(b11)) {
                cArr[i9] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                return;
            }
        }
        throw new com.google.android.gms.internal.play_billing.N1("Protocol message had invalid UTF-8.");
    }

    static /* bridge */ /* synthetic */ void c(byte b9, byte b10, char[] cArr, int i9) {
        if (b9 < -62 || e(b10)) {
            throw new com.google.android.gms.internal.play_billing.N1("Protocol message had invalid UTF-8.");
        }
        cArr[i9] = (char) (((b9 & 31) << 6) | (b10 & 63));
    }

    static /* bridge */ /* synthetic */ boolean d(byte b9) {
        return b9 >= 0;
    }

    private static boolean e(byte b9) {
        return b9 > -65;
    }
}
