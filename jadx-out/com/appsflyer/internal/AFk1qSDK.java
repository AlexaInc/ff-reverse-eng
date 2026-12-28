package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1qSDK extends java.io.FilterInputStream {
    private final int AFAdRevenueData;
    private int areAllFieldsValid;
    private short component1;
    private int component2;
    private byte[] component3;
    private long[] component4;
    private int equals;
    private final int getCurrencyIso4217Code;
    private int getMediationNetwork;
    private long[] getMonetizationNetwork;
    private final int getRevenue;

    public AFk1qSDK(java.io.InputStream inputStream, int i9, int i10, short s9, int i11, int i12) throws java.io.IOException {
        this(inputStream, i9, i10, s9, i11, i12, (byte) 0);
    }

    private int getMediationNetwork() throws java.io.IOException {
        int i9;
        if (this.component2 == Integer.MAX_VALUE) {
            this.component2 = ((java.io.FilterInputStream) this).in.read();
        }
        if (this.areAllFieldsValid == this.AFAdRevenueData) {
            byte[] bArr = this.component3;
            int i10 = this.component2;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new java.lang.IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int read = ((java.io.FilterInputStream) this).in.read(this.component3, i11, this.AFAdRevenueData - i11);
                if (read <= 0) {
                    break;
                }
                i11 += read;
            } while (i11 < this.AFAdRevenueData);
            if (i11 < this.AFAdRevenueData) {
                throw new java.lang.IllegalStateException("unexpected block size");
            }
            int i12 = this.getRevenue;
            if (i12 == this.getCurrencyIso4217Code) {
                getMonetizationNetwork();
            } else {
                if (this.getMediationNetwork <= i12) {
                    getMonetizationNetwork();
                }
                int i13 = this.getMediationNetwork;
                if (i13 < this.getCurrencyIso4217Code) {
                    this.getMediationNetwork = i13 + 1;
                } else {
                    this.getMediationNetwork = 1;
                }
            }
            int read2 = ((java.io.FilterInputStream) this).in.read();
            this.component2 = read2;
            this.areAllFieldsValid = 0;
            if (read2 < 0) {
                int i14 = this.AFAdRevenueData;
                i9 = i14 - (this.component3[i14 - 1] & 255);
            } else {
                i9 = this.AFAdRevenueData;
            }
            this.equals = i9;
        }
        return this.equals;
    }

    private void getMonetizationNetwork() {
        long[] jArr = this.getMonetizationNetwork;
        long[] jArr2 = this.component4;
        short s9 = this.component1;
        long j9 = jArr[s9 % 4] * 2147483085;
        long j10 = jArr2[(s9 + 2) % 4];
        int i9 = (s9 + 3) % 4;
        jArr2[i9] = ((jArr[i9] * 2147483085) + j10) / 2147483647L;
        jArr[i9] = (j9 + j10) % 2147483647L;
        for (int i10 = 0; i10 < this.AFAdRevenueData; i10++) {
            this.component3[i10] = (byte) (r1[i10] ^ ((this.getMonetizationNetwork[this.component1] >> (i10 << 3)) & 255));
        }
        this.component1 = (short) ((this.component1 + 1) % 4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws java.io.IOException {
        getMediationNetwork();
        return this.equals - this.areAllFieldsValid;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws java.io.IOException {
        getMediationNetwork();
        int i9 = this.areAllFieldsValid;
        if (i9 >= this.equals) {
            return -1;
        }
        byte[] bArr = this.component3;
        this.areAllFieldsValid = i9 + 1;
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

    private AFk1qSDK(java.io.InputStream inputStream, int i9, int i10, short s9, int i11, int i12, byte b9) throws java.io.IOException {
        super(new java.io.BufferedInputStream(inputStream, 4096));
        this.getMediationNetwork = 1;
        this.component2 = com.google.protobuf.Reader.READ_DONE;
        int min = java.lang.Math.min(java.lang.Math.max((int) s9, 4), 8);
        this.AFAdRevenueData = min;
        this.component3 = new byte[min];
        this.getMonetizationNetwork = new long[4];
        this.component4 = new long[4];
        this.areAllFieldsValid = min;
        this.equals = min;
        this.getMonetizationNetwork = com.appsflyer.internal.AFk1rSDK.AFAdRevenueData(i9 ^ i12, min ^ i12);
        this.component4 = com.appsflyer.internal.AFk1rSDK.AFAdRevenueData(i10 ^ i12, i11 ^ i12);
        this.getRevenue = 100;
        this.getCurrencyIso4217Code = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) throws java.io.IOException {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            getMediationNetwork();
            int i13 = this.areAllFieldsValid;
            if (i13 >= this.equals) {
                if (i12 == i9) {
                    return -1;
                }
                return i10 - (i11 - i12);
            }
            byte[] bArr2 = this.component3;
            this.areAllFieldsValid = i13 + 1;
            bArr[i12] = bArr2[i13];
        }
        return i10;
    }
}
