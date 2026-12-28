package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.z2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1245z2 {
    static /* bridge */ /* synthetic */ void a(byte b5, byte b6, byte b7, byte b8, char[] cArr, int i5) {
        if (e(b6) || (((b5 << 28) + (b6 + 112)) >> 30) != 0 || e(b7) || e(b8)) {
            throw new N1("Protocol message had invalid UTF-8.");
        }
        int i6 = ((b5 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
        cArr[i5] = (char) ((i6 >>> 10) + 55232);
        cArr[i5 + 1] = (char) ((i6 & 1023) + 56320);
    }

    static /* bridge */ /* synthetic */ void b(byte b5, byte b6, byte b7, char[] cArr, int i5) {
        if (!e(b6)) {
            if (b5 == -32) {
                if (b6 >= -96) {
                    b5 = -32;
                }
            }
            if (b5 == -19) {
                if (b6 < -96) {
                    b5 = -19;
                }
            }
            if (!e(b7)) {
                cArr[i5] = (char) (((b5 & 15) << 12) | ((b6 & 63) << 6) | (b7 & 63));
                return;
            }
        }
        throw new N1("Protocol message had invalid UTF-8.");
    }

    static /* bridge */ /* synthetic */ void c(byte b5, byte b6, char[] cArr, int i5) {
        if (b5 < -62 || e(b6)) {
            throw new N1("Protocol message had invalid UTF-8.");
        }
        cArr[i5] = (char) (((b5 & 31) << 6) | (b6 & 63));
    }

    static /* bridge */ /* synthetic */ boolean d(byte b5) {
        return b5 >= 0;
    }

    private static boolean e(byte b5) {
        return b5 > -65;
    }
}
