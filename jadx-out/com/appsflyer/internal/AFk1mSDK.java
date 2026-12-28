package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1mSDK extends java.io.FilterInputStream {
    private static final short AFAdRevenueData = (short) ((java.lang.Math.sqrt(5.0d) - 1.0d) * java.lang.Math.pow(2.0d, 15.0d));
    private int AFInAppEventParameterName;
    private int areAllFieldsValid;
    private int component1;
    private int component2;
    private int component3;
    private int component4;
    private final int copy;
    private final int copydefault;
    private int equals;
    private byte[] getCurrencyIso4217Code;
    private byte[] getMediationNetwork;
    private byte[] getMonetizationNetwork;
    private int getRevenue;
    private int hashCode;
    private int toString;

    public AFk1mSDK(java.io.InputStream inputStream, int[] iArr, int i9, byte[] bArr, int i10, int i11) throws java.io.IOException {
        this(inputStream, iArr, i9, bArr, i10, i11, (byte) 0);
    }

    private int getCurrencyIso4217Code() throws java.io.IOException {
        if (this.component4 == Integer.MAX_VALUE) {
            this.component4 = ((java.io.FilterInputStream) this).in.read();
        }
        if (this.getRevenue == 8) {
            byte[] bArr = this.getMediationNetwork;
            int i9 = this.component4;
            bArr[0] = (byte) i9;
            if (i9 < 0) {
                throw new java.lang.IllegalStateException("unexpected block size");
            }
            int i10 = 1;
            do {
                int read = ((java.io.FilterInputStream) this).in.read(this.getMediationNetwork, i10, 8 - i10);
                if (read <= 0) {
                    break;
                }
                i10 += read;
            } while (i10 < 8);
            if (i10 < 8) {
                throw new java.lang.IllegalStateException("unexpected block size");
            }
            int i11 = this.copy;
            if (i11 == this.copydefault) {
                getMonetizationNetwork();
            } else {
                if (this.AFInAppEventParameterName <= i11) {
                    getMonetizationNetwork();
                }
                int i12 = this.AFInAppEventParameterName;
                if (i12 < this.copydefault) {
                    this.AFInAppEventParameterName = i12 + 1;
                } else {
                    this.AFInAppEventParameterName = 1;
                }
            }
            int read2 = ((java.io.FilterInputStream) this).in.read();
            this.component4 = read2;
            this.getRevenue = 0;
            this.areAllFieldsValid = read2 < 0 ? 8 - (this.getMediationNetwork[7] & 255) : 8;
        }
        return this.areAllFieldsValid;
    }

    private void getMonetizationNetwork() {
        if (this.component1 == 3) {
            byte[] bArr = this.getMediationNetwork;
            java.lang.System.arraycopy(bArr, 0, this.getCurrencyIso4217Code, 0, bArr.length);
        }
        byte[] bArr2 = this.getMediationNetwork;
        int i9 = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i10 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i11 = 0;
        while (true) {
            int i12 = this.component2;
            if (i11 >= i12) {
                break;
            }
            short s9 = AFAdRevenueData;
            i10 -= ((((i12 - i11) * s9) + i9) ^ ((i9 << 4) + this.toString)) ^ ((i9 >>> 5) + this.hashCode);
            i9 -= (((i10 << 4) + this.component3) ^ ((s9 * (i12 - i11)) + i10)) ^ ((i10 >>> 5) + this.equals);
            i11++;
        }
        byte[] bArr3 = this.getMediationNetwork;
        bArr3[0] = (byte) (i9 >> 24);
        bArr3[1] = (byte) (i9 >> 16);
        bArr3[2] = (byte) (i9 >> 8);
        bArr3[3] = (byte) i9;
        bArr3[4] = (byte) (i10 >> 24);
        bArr3[5] = (byte) (i10 >> 16);
        bArr3[6] = (byte) (i10 >> 8);
        bArr3[7] = (byte) i10;
        if (this.component1 == 3) {
            for (int i13 = 0; i13 < 8; i13++) {
                byte[] bArr4 = this.getMediationNetwork;
                bArr4[i13] = (byte) (bArr4[i13] ^ this.getMonetizationNetwork[i13]);
            }
            byte[] bArr5 = this.getCurrencyIso4217Code;
            java.lang.System.arraycopy(bArr5, 0, this.getMonetizationNetwork, 0, bArr5.length);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws java.io.IOException {
        getCurrencyIso4217Code();
        return this.areAllFieldsValid - this.getRevenue;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws java.io.IOException {
        getCurrencyIso4217Code();
        int i9 = this.getRevenue;
        if (i9 >= this.areAllFieldsValid) {
            return -1;
        }
        byte[] bArr = this.getMediationNetwork;
        this.getRevenue = i9 + 1;
        return bArr[i9] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j9) throws java.io.IOException {
        long j10 = 0;
        while (j10 < j9 && read() != -1) {
            j10++;
        }
        return j10;
    }

    private AFk1mSDK(java.io.InputStream inputStream, int[] iArr, int i9, byte[] bArr, int i10, int i11, byte b9) throws java.io.IOException {
        super(new java.io.BufferedInputStream(inputStream, 4096));
        this.component4 = com.google.protobuf.Reader.READ_DONE;
        this.AFInAppEventParameterName = 1;
        this.getMediationNetwork = new byte[8];
        this.getMonetizationNetwork = new byte[8];
        this.getCurrencyIso4217Code = new byte[8];
        this.getRevenue = 8;
        this.areAllFieldsValid = 8;
        this.component2 = java.lang.Math.min(java.lang.Math.max(i10, 5), 16);
        this.component1 = i11;
        if (i11 == 3) {
            java.lang.System.arraycopy(bArr, 0, this.getMonetizationNetwork, 0, 8);
        }
        long j9 = (iArr[1] & 4294967295L) | ((iArr[0] & 4294967295L) << 32);
        if (i9 == 0) {
            this.component3 = (int) j9;
            long j10 = j9 >> 3;
            short s9 = AFAdRevenueData;
            this.equals = (int) ((s9 * j10) >> 32);
            this.toString = (int) (j9 >> 32);
            this.hashCode = (int) (j10 + s9);
        } else {
            int i12 = (int) j9;
            this.component3 = i12;
            this.equals = i12 * i9;
            this.toString = i9 ^ i12;
            this.hashCode = (int) (j9 >> 32);
        }
        this.copy = 100;
        this.copydefault = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) throws java.io.IOException {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            getCurrencyIso4217Code();
            int i13 = this.getRevenue;
            if (i13 >= this.areAllFieldsValid) {
                if (i12 == i9) {
                    return -1;
                }
                return i10 - (i11 - i12);
            }
            byte[] bArr2 = this.getMediationNetwork;
            this.getRevenue = i13 + 1;
            bArr[i12] = bArr2[i13];
        }
        return i10;
    }
}
