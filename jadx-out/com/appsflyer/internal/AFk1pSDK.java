package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1pSDK extends java.io.FilterInputStream implements java.lang.AutoCloseable {
    private int AFInAppEventType;
    private int AFLogger;
    private final int areAllFieldsValid;
    private final int[] component1;
    private final byte[] component2;
    private final int[] component3;
    private final byte[][] component4;
    private final int copy;
    private final int copydefault;
    private int equals;
    private final byte[] hashCode;
    private int toString;
    private static final byte[] getCurrencyIso4217Code = com.appsflyer.internal.AFk1nSDK.getMonetizationNetwork;
    private static final int[] getMonetizationNetwork = com.appsflyer.internal.AFk1nSDK.AFAdRevenueData;
    private static final int[] getMediationNetwork = com.appsflyer.internal.AFk1nSDK.getRevenue;
    private static final int[] AFAdRevenueData = com.appsflyer.internal.AFk1nSDK.getCurrencyIso4217Code;
    private static final int[] getRevenue = com.appsflyer.internal.AFk1nSDK.getMediationNetwork;

    public AFk1pSDK(java.io.InputStream inputStream, int i9, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i9, bArr, bArr2, (byte) 0);
    }

    private int AFAdRevenueData() throws java.io.IOException {
        if (this.toString == Integer.MAX_VALUE) {
            this.toString = ((java.io.FilterInputStream) this).in.read();
        }
        if (this.AFInAppEventType == 16) {
            byte[] bArr = this.component2;
            int i9 = this.toString;
            bArr[0] = (byte) i9;
            if (i9 < 0) {
                throw new java.lang.IllegalStateException("unexpected block size");
            }
            int i10 = 1;
            do {
                int read = ((java.io.FilterInputStream) this).in.read(this.component2, i10, 16 - i10);
                if (read <= 0) {
                    break;
                }
                i10 += read;
            } while (i10 < 16);
            if (i10 < 16) {
                throw new java.lang.IllegalStateException("unexpected block size");
            }
            int i11 = this.copydefault;
            if (i11 == this.copy) {
                AFAdRevenueData(this.component2, this.hashCode);
            } else {
                if (this.equals <= i11) {
                    AFAdRevenueData(this.component2, this.hashCode);
                } else {
                    byte[] bArr2 = this.component2;
                    java.lang.System.arraycopy(bArr2, 0, this.hashCode, 0, bArr2.length);
                }
                int i12 = this.equals;
                if (i12 < this.copy) {
                    this.equals = i12 + 1;
                } else {
                    this.equals = 1;
                }
            }
            int read2 = ((java.io.FilterInputStream) this).in.read();
            this.toString = read2;
            this.AFInAppEventType = 0;
            this.AFLogger = read2 < 0 ? 16 - (this.hashCode[15] & 255) : 16;
        }
        return this.AFLogger;
    }

    private static byte[][] getMonetizationNetwork(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length][];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr2[i9] = new byte[bArr[i9].length];
            int i10 = 0;
            while (true) {
                byte[] bArr3 = bArr[i9];
                if (i10 < bArr3.length) {
                    bArr2[i9][bArr3[i10]] = (byte) i10;
                    i10++;
                }
            }
        }
        return bArr2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws java.io.IOException {
        AFAdRevenueData();
        return this.AFLogger - this.AFInAppEventType;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i9) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws java.io.IOException {
        AFAdRevenueData();
        int i9 = this.AFInAppEventType;
        if (i9 >= this.AFLogger) {
            return -1;
        }
        byte[] bArr = this.hashCode;
        this.AFInAppEventType = i9 + 1;
        return bArr[i9] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws java.io.IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j9) throws java.io.IOException {
        long j10 = 0;
        while (j10 < j9 && read() != -1) {
            j10++;
        }
        return j10;
    }

    private AFk1pSDK(java.io.InputStream inputStream, int i9, byte[] bArr, byte[][] bArr2, byte b9) {
        super(new java.io.BufferedInputStream(inputStream, 4096));
        this.component3 = new int[4];
        this.component2 = new byte[16];
        this.hashCode = new byte[16];
        this.equals = 1;
        this.toString = com.google.protobuf.Reader.READ_DONE;
        this.AFInAppEventType = 16;
        this.AFLogger = 16;
        this.areAllFieldsValid = i9;
        this.component1 = com.appsflyer.internal.AFk1nSDK.getMonetizationNetwork(bArr, i9);
        this.component4 = getMonetizationNetwork(bArr2);
        this.copydefault = 100;
        this.copy = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) throws java.io.IOException {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            AFAdRevenueData();
            int i13 = this.AFInAppEventType;
            if (i13 >= this.AFLogger) {
                if (i12 == i9) {
                    return -1;
                }
                return i10 - (i11 - i12);
            }
            byte[] bArr2 = this.hashCode;
            this.AFInAppEventType = i13 + 1;
            bArr[i12] = bArr2[i13];
        }
        return i10;
    }

    private void AFAdRevenueData(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.component3;
        int i9 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.component1;
        iArr[0] = i9 ^ iArr2[0];
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((bArr[11] & 255) | (((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8))) ^ iArr2[2];
        iArr[3] = (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255)) ^ iArr2[3];
        int i10 = 1;
        int i11 = 4;
        while (i10 < this.areAllFieldsValid) {
            int[] iArr3 = getMonetizationNetwork;
            int[] iArr4 = this.component3;
            byte[][] bArr3 = this.component4;
            byte[] bArr4 = bArr3[0];
            int i12 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = getMediationNetwork;
            byte[] bArr5 = bArr3[1];
            int i13 = i12 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE];
            int[] iArr6 = AFAdRevenueData;
            byte[] bArr6 = bArr3[2];
            int i14 = i13 ^ iArr6[(iArr4[bArr6[0]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE];
            int[] iArr7 = getRevenue;
            byte[] bArr7 = bArr3[3];
            int i15 = i14 ^ iArr7[iArr4[bArr7[0]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE];
            int[] iArr8 = this.component1;
            int i16 = i15 ^ iArr8[i11];
            int i17 = (((iArr3[iArr4[bArr4[1]] >>> 24] ^ iArr5[(iArr4[bArr5[1]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr6[(iArr4[bArr6[1]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr7[iArr4[bArr7[1]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr8[i11 + 1];
            int i18 = (((iArr3[iArr4[bArr4[2]] >>> 24] ^ iArr5[(iArr4[bArr5[2]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr6[(iArr4[bArr6[2]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr7[iArr4[bArr7[2]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr8[i11 + 2];
            int i19 = (((iArr3[iArr4[bArr4[3]] >>> 24] ^ iArr5[(iArr4[bArr5[3]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr6[(iArr4[bArr6[3]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr7[iArr4[bArr7[3]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]) ^ iArr8[i11 + 3];
            iArr4[0] = i16;
            iArr4[1] = i17;
            iArr4[2] = i18;
            iArr4[3] = i19;
            i10++;
            i11 += 4;
        }
        int[] iArr9 = this.component1;
        int i20 = iArr9[i11];
        byte[] bArr8 = getCurrencyIso4217Code;
        int[] iArr10 = this.component3;
        byte[][] bArr9 = this.component4;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i20 >>> 24));
        byte[] bArr11 = bArr9[1];
        bArr2[1] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i20 >>> 16));
        byte[] bArr12 = bArr9[2];
        bArr2[2] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i20 >>> 8));
        byte[] bArr13 = bArr9[3];
        bArr2[3] = (byte) (i20 ^ bArr8[iArr10[bArr13[0]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]);
        int i21 = iArr9[i11 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[1]] >>> 24] ^ (i21 >>> 24));
        bArr2[5] = (byte) (bArr8[(iArr10[bArr11[1]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i21 >>> 16));
        bArr2[6] = (byte) (bArr8[(iArr10[bArr12[1]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i21 >>> 8));
        bArr2[7] = (byte) (i21 ^ bArr8[iArr10[bArr13[1]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]);
        int i22 = iArr9[i11 + 2];
        bArr2[8] = (byte) (bArr8[iArr10[bArr10[2]] >>> 24] ^ (i22 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[2]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i22 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[2]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i22 >>> 8));
        bArr2[11] = (byte) (i22 ^ bArr8[iArr10[bArr13[2]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]);
        int i23 = iArr9[i11 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[3]] >>> 24] ^ (i23 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[3]] >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i23 >>> 16));
        bArr2[14] = (byte) (bArr8[(iArr10[bArr12[3]] >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE] ^ (i23 >>> 8));
        bArr2[15] = (byte) (i23 ^ bArr8[iArr10[bArr13[3]] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE]);
    }
}
