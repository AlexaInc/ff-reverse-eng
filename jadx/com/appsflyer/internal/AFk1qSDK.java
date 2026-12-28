package com.appsflyer.internal;

import com.appff.haptic.base.Utils;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1qSDK extends FilterInputStream {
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

    public AFk1qSDK(InputStream inputStream, int i5, int i6, short s5, int i7, int i8) throws IOException {
        this(inputStream, i5, i6, s5, i7, i8, (byte) 0);
    }

    private int getMediationNetwork() throws IOException {
        int i5;
        if (this.component2 == Integer.MAX_VALUE) {
            this.component2 = ((FilterInputStream) this).in.read();
        }
        if (this.areAllFieldsValid == this.AFAdRevenueData) {
            byte[] bArr = this.component3;
            int i6 = this.component2;
            bArr[0] = (byte) i6;
            if (i6 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i7 = 1;
            do {
                int read = ((FilterInputStream) this).in.read(this.component3, i7, this.AFAdRevenueData - i7);
                if (read <= 0) {
                    break;
                }
                i7 += read;
            } while (i7 < this.AFAdRevenueData);
            if (i7 < this.AFAdRevenueData) {
                throw new IllegalStateException("unexpected block size");
            }
            int i8 = this.getRevenue;
            if (i8 == this.getCurrencyIso4217Code) {
                getMonetizationNetwork();
            } else {
                if (this.getMediationNetwork <= i8) {
                    getMonetizationNetwork();
                }
                int i9 = this.getMediationNetwork;
                if (i9 < this.getCurrencyIso4217Code) {
                    this.getMediationNetwork = i9 + 1;
                } else {
                    this.getMediationNetwork = 1;
                }
            }
            int read2 = ((FilterInputStream) this).in.read();
            this.component2 = read2;
            this.areAllFieldsValid = 0;
            if (read2 < 0) {
                int i10 = this.AFAdRevenueData;
                i5 = i10 - (this.component3[i10 - 1] & 255);
            } else {
                i5 = this.AFAdRevenueData;
            }
            this.equals = i5;
        }
        return this.equals;
    }

    private void getMonetizationNetwork() {
        long[] jArr = this.getMonetizationNetwork;
        long[] jArr2 = this.component4;
        short s5 = this.component1;
        long j5 = jArr[s5 % 4] * 2147483085;
        long j6 = jArr2[(s5 + 2) % 4];
        int i5 = (s5 + 3) % 4;
        jArr2[i5] = ((jArr[i5] * 2147483085) + j6) / 2147483647L;
        jArr[i5] = (j5 + j6) % 2147483647L;
        for (int i6 = 0; i6 < this.AFAdRevenueData; i6++) {
            this.component3[i6] = (byte) (r1[i6] ^ ((this.getMonetizationNetwork[this.component1] >> (i6 << 3)) & 255));
        }
        this.component1 = (short) ((this.component1 + 1) % 4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getMediationNetwork();
        return this.equals - this.areAllFieldsValid;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getMediationNetwork();
        int i5 = this.areAllFieldsValid;
        if (i5 >= this.equals) {
            return -1;
        }
        byte[] bArr = this.component3;
        this.areAllFieldsValid = i5 + 1;
        return bArr[i5] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j5) throws IOException {
        long j6 = 0;
        while (j6 < j5 && read() != -1) {
            j6++;
        }
        return j6;
    }

    private AFk1qSDK(InputStream inputStream, int i5, int i6, short s5, int i7, int i8, byte b5) throws IOException {
        super(new BufferedInputStream(inputStream, Utils.CONTINUOUS_EVENT));
        this.getMediationNetwork = 1;
        this.component2 = Integer.MAX_VALUE;
        int min = Math.min(Math.max((int) s5, 4), 8);
        this.AFAdRevenueData = min;
        this.component3 = new byte[min];
        this.getMonetizationNetwork = new long[4];
        this.component4 = new long[4];
        this.areAllFieldsValid = min;
        this.equals = min;
        this.getMonetizationNetwork = AFk1rSDK.AFAdRevenueData(i5 ^ i8, min ^ i8);
        this.component4 = AFk1rSDK.AFAdRevenueData(i6 ^ i8, i7 ^ i8);
        this.getRevenue = 100;
        this.getCurrencyIso4217Code = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        int i7 = i5 + i6;
        for (int i8 = i5; i8 < i7; i8++) {
            getMediationNetwork();
            int i9 = this.areAllFieldsValid;
            if (i9 >= this.equals) {
                if (i8 == i5) {
                    return -1;
                }
                return i6 - (i7 - i8);
            }
            byte[] bArr2 = this.component3;
            this.areAllFieldsValid = i9 + 1;
            bArr[i8] = bArr2[i9];
        }
        return i6;
    }
}
