package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class Base64 {
    private static final char[] BASE64URL_ALPHABET;
    private static final int[] BASE64URL_IALPHABET;
    private static final char[] BASE64_ALPHABET;
    private static final int[] BASE64_IALPHABET;
    static final io.jsonwebtoken.io.Base64 DEFAULT;
    private static final int IALPHABET_MAX_INDEX;
    static final io.jsonwebtoken.io.Base64 URL_SAFE;
    private final char[] ALPHABET;
    private final int[] IALPHABET;
    private final boolean urlsafe;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        BASE64_ALPHABET = charArray;
        BASE64URL_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
        int[] iArr = new int[256];
        BASE64_IALPHABET = iArr;
        int[] iArr2 = new int[256];
        BASE64URL_IALPHABET = iArr2;
        IALPHABET_MAX_INDEX = iArr.length - 1;
        java.util.Arrays.fill(iArr, -1);
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        int length = charArray.length;
        for (int i9 = 0; i9 < length; i9++) {
            BASE64_IALPHABET[BASE64_ALPHABET[i9]] = i9;
            BASE64URL_IALPHABET[BASE64URL_ALPHABET[i9]] = i9;
        }
        BASE64_IALPHABET[61] = 0;
        BASE64URL_IALPHABET[61] = 0;
        DEFAULT = new io.jsonwebtoken.io.Base64(false);
        URL_SAFE = new io.jsonwebtoken.io.Base64(true);
    }

    private Base64(boolean z9) {
        this.urlsafe = z9;
        this.ALPHABET = z9 ? BASE64URL_ALPHABET : BASE64_ALPHABET;
        this.IALPHABET = z9 ? BASE64URL_IALPHABET : BASE64_IALPHABET;
    }

    private int ctoi(char c9) {
        int i9 = c9 > IALPHABET_MAX_INDEX ? -1 : this.IALPHABET[c9];
        if (i9 >= 0) {
            return i9;
        }
        throw new io.jsonwebtoken.io.DecodingException("Illegal " + getName() + " character: '" + c9 + "'");
    }

    private char[] encodeToChar(byte[] bArr, boolean z9) {
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            return new char[0];
        }
        int i9 = (length / 3) * 3;
        int i10 = length - i9;
        int i11 = length - 1;
        int i12 = ((i11 / 3) + 1) << 2;
        int i13 = i12 + (z9 ? ((i12 - 1) / 76) << 1 : 0);
        char[] cArr = new char[this.urlsafe ? i13 - (i10 == 2 ? 1 : i10 == 1 ? 2 : 0) : i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i9) {
            int i17 = i14 + 2;
            int i18 = ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14] & 255) << 16);
            i14 += 3;
            int i19 = i18 | (bArr[i17] & 255);
            char[] cArr2 = this.ALPHABET;
            cArr[i15] = cArr2[(i19 >>> 18) & 63];
            cArr[i15 + 1] = cArr2[(i19 >>> 12) & 63];
            cArr[i15 + 2] = cArr2[(i19 >>> 6) & 63];
            int i20 = i15 + 4;
            cArr[i15 + 3] = cArr2[i19 & 63];
            if (z9 && (i16 = i16 + 1) == 19 && i20 < i13 - 2) {
                int i21 = i15 + 5;
                cArr[i20] = '\r';
                i15 += 6;
                cArr[i21] = '\n';
                i16 = 0;
            } else {
                i15 = i20;
            }
        }
        if (i10 > 0) {
            int i22 = ((bArr[i9] & 255) << 10) | (i10 == 2 ? (bArr[i11] & 255) << 2 : 0);
            char[] cArr3 = this.ALPHABET;
            cArr[i13 - 4] = cArr3[i22 >> 12];
            cArr[i13 - 3] = cArr3[(i22 >>> 6) & 63];
            if (i10 == 2) {
                cArr[i13 - 2] = cArr3[i22 & 63];
            } else if (!this.urlsafe) {
                cArr[i13 - 2] = '=';
            }
            if (!this.urlsafe) {
                cArr[i13 - 1] = '=';
            }
        }
        return cArr;
    }

    private java.lang.String getName() {
        return this.urlsafe ? "base64url" : "base64";
    }

    final byte[] decodeFast(char[] cArr) throws io.jsonwebtoken.io.DecodingException {
        int i9;
        int length = cArr != null ? cArr.length : 0;
        if (length == 0) {
            return new byte[0];
        }
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < i10 && this.IALPHABET[cArr[i11]] < 0) {
            i11++;
        }
        while (i10 > 0 && this.IALPHABET[cArr[i10]] < 0) {
            i10--;
        }
        int i12 = cArr[i10] == '=' ? cArr[i10 + (-1)] == '=' ? 2 : 1 : 0;
        int i13 = (i10 - i11) + 1;
        if (length > 76) {
            i9 = (cArr[76] == '\r' ? i13 / 78 : 0) << 1;
        } else {
            i9 = 0;
        }
        int i14 = (((i13 - i9) * 6) >> 3) - i12;
        byte[] bArr = new byte[i14];
        int i15 = (i14 / 3) * 3;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i15) {
            int i18 = i11 + 4;
            int ctoi = (ctoi(cArr[i11 + 1]) << 12) | (ctoi(cArr[i11]) << 18) | (ctoi(cArr[i11 + 2]) << 6) | ctoi(cArr[i11 + 3]);
            bArr[i16] = (byte) (ctoi >> 16);
            int i19 = i16 + 2;
            bArr[i16 + 1] = (byte) (ctoi >> 8);
            i16 += 3;
            bArr[i19] = (byte) ctoi;
            if (i9 <= 0 || (i17 = i17 + 1) != 19) {
                i11 = i18;
            } else {
                i11 += 6;
                i17 = 0;
            }
        }
        if (i16 < i14) {
            int i20 = 0;
            int i21 = 0;
            while (i11 <= i10 - i12) {
                i20 |= ctoi(cArr[i11]) << (18 - (i21 * 6));
                i21++;
                i11++;
            }
            int i22 = 16;
            while (i16 < i14) {
                bArr[i16] = (byte) (i20 >> i22);
                i22 -= 8;
                i16++;
            }
        }
        return bArr;
    }

    final java.lang.String encodeToString(byte[] bArr, boolean z9) {
        return new java.lang.String(encodeToChar(bArr, z9));
    }
}
