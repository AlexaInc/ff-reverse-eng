package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class Base64 {
    public static j$.util.Base64.Encoder getEncoder() {
        return j$.util.Base64.Encoder.f25296b;
    }

    public static class Encoder {

        /* renamed from: a, reason: collision with root package name */
        public static final char[] f25295a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

        /* renamed from: b, reason: collision with root package name */
        public static final j$.util.Base64.Encoder f25296b = new j$.util.Base64.Encoder();

        public java.lang.String encodeToString(byte[] bArr) {
            int length = ((bArr.length + 2) / 3) * 4;
            byte[] bArr2 = new byte[length];
            int length2 = bArr.length;
            char[] cArr = f25295a;
            int i9 = (length2 / 3) * 3;
            int i10 = 0;
            int i11 = 0;
            while (i10 < i9) {
                int min = java.lang.Math.min(i10 + i9, i9);
                int i12 = i10;
                int i13 = i11;
                while (i12 < min) {
                    int i14 = i12 + 2;
                    int i15 = ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12] & 255) << 16);
                    i12 += 3;
                    int i16 = i15 | (bArr[i14] & 255);
                    bArr2[i13] = (byte) cArr[(i16 >>> 18) & 63];
                    bArr2[i13 + 1] = (byte) cArr[(i16 >>> 12) & 63];
                    int i17 = i13 + 3;
                    bArr2[i13 + 2] = (byte) cArr[(i16 >>> 6) & 63];
                    i13 += 4;
                    bArr2[i17] = (byte) cArr[i16 & 63];
                }
                int i18 = ((min - i10) / 3) * 4;
                i11 += i18;
                if (i18 == -1 && min < length2) {
                    throw null;
                }
                i10 = min;
            }
            if (i10 < length2) {
                int i19 = i10 + 1;
                int i20 = bArr[i10] & 255;
                int i21 = i11 + 1;
                bArr2[i11] = (byte) cArr[i20 >> 2];
                if (i19 == length2) {
                    bArr2[i21] = (byte) cArr[(i20 << 4) & 63];
                    int i22 = i11 + 3;
                    bArr2[i11 + 2] = 61;
                    i11 += 4;
                    bArr2[i22] = 61;
                } else {
                    int i23 = bArr[i19] & 255;
                    bArr2[i21] = (byte) cArr[((i20 << 4) & 63) | (i23 >> 4)];
                    int i24 = i11 + 3;
                    bArr2[i11 + 2] = (byte) cArr[(i23 << 2) & 63];
                    i11 += 4;
                    bArr2[i24] = 61;
                }
            }
            if (i11 != length) {
                bArr2 = java.util.Arrays.copyOf(bArr2, i11);
            }
            return new java.lang.String(bArr2, 0, 0, bArr2.length);
        }
    }
}
