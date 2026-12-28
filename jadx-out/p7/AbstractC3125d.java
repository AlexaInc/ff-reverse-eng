package p7;

/* renamed from: p7.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3125d {
    public static int a(byte[] bArr, int i9, float f9, boolean z9) {
        return i9 + 4 >= bArr.length ? i9 : b(bArr, i9, java.lang.Float.floatToRawIntBits(f9), z9);
    }

    public static int b(byte[] bArr, int i9, int i10, boolean z9) {
        int i11 = i9 + 4;
        if (i11 >= bArr.length) {
            return i9;
        }
        if (z9) {
            bArr[i9] = (byte) (i10 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            bArr[i9 + 1] = (byte) ((i10 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            bArr[i9 + 2] = (byte) ((i10 >> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            bArr[i9 + 3] = (byte) ((i10 >> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        } else {
            bArr[i9 + 3] = (byte) (i10 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            bArr[i9 + 2] = (byte) ((i10 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            bArr[i9 + 1] = (byte) ((i10 >> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            bArr[i9] = (byte) ((i10 >> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        }
        return i11;
    }

    public static int c(byte[] bArr, int i9, short s9, boolean z9) {
        int i10 = i9 + 2;
        if (i10 >= bArr.length) {
            return i9;
        }
        if (z9) {
            bArr[i9] = (byte) (s9 & 255);
            bArr[i9 + 1] = (byte) ((s9 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        } else {
            bArr[i9 + 1] = (byte) (s9 & 255);
            bArr[i9] = (byte) ((s9 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        }
        return i10;
    }
}
