package com.appsflyer.internal;

import com.appff.haptic.base.Utils;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1pSDK extends FilterInputStream implements AutoCloseable {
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
    private static final byte[] getCurrencyIso4217Code = AFk1nSDK.getMonetizationNetwork;
    private static final int[] getMonetizationNetwork = AFk1nSDK.AFAdRevenueData;
    private static final int[] getMediationNetwork = AFk1nSDK.getRevenue;
    private static final int[] AFAdRevenueData = AFk1nSDK.getCurrencyIso4217Code;
    private static final int[] getRevenue = AFk1nSDK.getMediationNetwork;

    public AFk1pSDK(InputStream inputStream, int i5, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i5, bArr, bArr2, (byte) 0);
    }

    private int AFAdRevenueData() throws IOException {
        if (this.toString == Integer.MAX_VALUE) {
            this.toString = ((FilterInputStream) this).in.read();
        }
        if (this.AFInAppEventType == 16) {
            byte[] bArr = this.component2;
            int i5 = this.toString;
            bArr[0] = (byte) i5;
            if (i5 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i6 = 1;
            do {
                int read = ((FilterInputStream) this).in.read(this.component2, i6, 16 - i6);
                if (read <= 0) {
                    break;
                }
                i6 += read;
            } while (i6 < 16);
            if (i6 < 16) {
                throw new IllegalStateException("unexpected block size");
            }
            int i7 = this.copydefault;
            if (i7 == this.copy) {
                AFAdRevenueData(this.component2, this.hashCode);
            } else {
                if (this.equals <= i7) {
                    AFAdRevenueData(this.component2, this.hashCode);
                } else {
                    byte[] bArr2 = this.component2;
                    System.arraycopy(bArr2, 0, this.hashCode, 0, bArr2.length);
                }
                int i8 = this.equals;
                if (i8 < this.copy) {
                    this.equals = i8 + 1;
                } else {
                    this.equals = 1;
                }
            }
            int read2 = ((FilterInputStream) this).in.read();
            this.toString = read2;
            this.AFInAppEventType = 0;
            this.AFLogger = read2 < 0 ? 16 - (this.hashCode[15] & 255) : 16;
        }
        return this.AFLogger;
    }

    private static byte[][] getMonetizationNetwork(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length][];
        for (int i5 = 0; i5 < bArr.length; i5++) {
            bArr2[i5] = new byte[bArr[i5].length];
            int i6 = 0;
            while (true) {
                byte[] bArr3 = bArr[i5];
                if (i6 < bArr3.length) {
                    bArr2[i5][bArr3[i6]] = (byte) i6;
                    i6++;
                }
            }
        }
        return bArr2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFAdRevenueData();
        return this.AFLogger - this.AFInAppEventType;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i5) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFAdRevenueData();
        int i5 = this.AFInAppEventType;
        if (i5 >= this.AFLogger) {
            return -1;
        }
        byte[] bArr = this.hashCode;
        this.AFInAppEventType = i5 + 1;
        return bArr[i5] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j5) throws IOException {
        long j6 = 0;
        while (j6 < j5 && read() != -1) {
            j6++;
        }
        return j6;
    }

    private AFk1pSDK(InputStream inputStream, int i5, byte[] bArr, byte[][] bArr2, byte b5) {
        super(new BufferedInputStream(inputStream, Utils.CONTINUOUS_EVENT));
        this.component3 = new int[4];
        this.component2 = new byte[16];
        this.hashCode = new byte[16];
        this.equals = 1;
        this.toString = Integer.MAX_VALUE;
        this.AFInAppEventType = 16;
        this.AFLogger = 16;
        this.areAllFieldsValid = i5;
        this.component1 = AFk1nSDK.getMonetizationNetwork(bArr, i5);
        this.component4 = getMonetizationNetwork(bArr2);
        this.copydefault = 100;
        this.copy = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        int i7 = i5 + i6;
        for (int i8 = i5; i8 < i7; i8++) {
            AFAdRevenueData();
            int i9 = this.AFInAppEventType;
            if (i9 >= this.AFLogger) {
                if (i8 == i5) {
                    return -1;
                }
                return i6 - (i7 - i8);
            }
            byte[] bArr2 = this.hashCode;
            this.AFInAppEventType = i9 + 1;
            bArr[i8] = bArr2[i9];
        }
        return i6;
    }

    private void AFAdRevenueData(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.component3;
        int i5 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.component1;
        iArr[0] = i5 ^ iArr2[0];
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((bArr[11] & 255) | (((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8))) ^ iArr2[2];
        iArr[3] = (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255)) ^ iArr2[3];
        int i6 = 1;
        int i7 = 4;
        while (i6 < this.areAllFieldsValid) {
            int[] iArr3 = getMonetizationNetwork;
            int[] iArr4 = this.component3;
            byte[][] bArr3 = this.component4;
            byte[] bArr4 = bArr3[0];
            int i8 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = getMediationNetwork;
            byte[] bArr5 = bArr3[1];
            int i9 = i8 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & Utils.MAX_STRENGTH_VALUE];
            int[] iArr6 = AFAdRevenueData;
            byte[] bArr6 = bArr3[2];
            int i10 = i9 ^ iArr6[(iArr4[bArr6[0]] >>> 8) & Utils.MAX_STRENGTH_VALUE];
            int[] iArr7 = getRevenue;
            byte[] bArr7 = bArr3[3];
            int i11 = i10 ^ iArr7[iArr4[bArr7[0]] & Utils.MAX_STRENGTH_VALUE];
            int[] iArr8 = this.component1;
            int i12 = i11 ^ iArr8[i7];
            int i13 = (((iArr3[iArr4[bArr4[1]] >>> 24] ^ iArr5[(iArr4[bArr5[1]] >>> 16) & Utils.MAX_STRENGTH_VALUE]) ^ iArr6[(iArr4[bArr6[1]] >>> 8) & Utils.MAX_STRENGTH_VALUE]) ^ iArr7[iArr4[bArr7[1]] & Utils.MAX_STRENGTH_VALUE]) ^ iArr8[i7 + 1];
            int i14 = (((iArr3[iArr4[bArr4[2]] >>> 24] ^ iArr5[(iArr4[bArr5[2]] >>> 16) & Utils.MAX_STRENGTH_VALUE]) ^ iArr6[(iArr4[bArr6[2]] >>> 8) & Utils.MAX_STRENGTH_VALUE]) ^ iArr7[iArr4[bArr7[2]] & Utils.MAX_STRENGTH_VALUE]) ^ iArr8[i7 + 2];
            int i15 = (((iArr3[iArr4[bArr4[3]] >>> 24] ^ iArr5[(iArr4[bArr5[3]] >>> 16) & Utils.MAX_STRENGTH_VALUE]) ^ iArr6[(iArr4[bArr6[3]] >>> 8) & Utils.MAX_STRENGTH_VALUE]) ^ iArr7[iArr4[bArr7[3]] & Utils.MAX_STRENGTH_VALUE]) ^ iArr8[i7 + 3];
            iArr4[0] = i12;
            iArr4[1] = i13;
            iArr4[2] = i14;
            iArr4[3] = i15;
            i6++;
            i7 += 4;
        }
        int[] iArr9 = this.component1;
        int i16 = iArr9[i7];
        byte[] bArr8 = getCurrencyIso4217Code;
        int[] iArr10 = this.component3;
        byte[][] bArr9 = this.component4;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i16 >>> 24));
        byte[] bArr11 = bArr9[1];
        bArr2[1] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & Utils.MAX_STRENGTH_VALUE] ^ (i16 >>> 16));
        byte[] bArr12 = bArr9[2];
        bArr2[2] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & Utils.MAX_STRENGTH_VALUE] ^ (i16 >>> 8));
        byte[] bArr13 = bArr9[3];
        bArr2[3] = (byte) (i16 ^ bArr8[iArr10[bArr13[0]] & Utils.MAX_STRENGTH_VALUE]);
        int i17 = iArr9[i7 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[1]] >>> 24] ^ (i17 >>> 24));
        bArr2[5] = (byte) (bArr8[(iArr10[bArr11[1]] >>> 16) & Utils.MAX_STRENGTH_VALUE] ^ (i17 >>> 16));
        bArr2[6] = (byte) (bArr8[(iArr10[bArr12[1]] >>> 8) & Utils.MAX_STRENGTH_VALUE] ^ (i17 >>> 8));
        bArr2[7] = (byte) (i17 ^ bArr8[iArr10[bArr13[1]] & Utils.MAX_STRENGTH_VALUE]);
        int i18 = iArr9[i7 + 2];
        bArr2[8] = (byte) (bArr8[iArr10[bArr10[2]] >>> 24] ^ (i18 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[2]] >>> 16) & Utils.MAX_STRENGTH_VALUE] ^ (i18 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[2]] >>> 8) & Utils.MAX_STRENGTH_VALUE] ^ (i18 >>> 8));
        bArr2[11] = (byte) (i18 ^ bArr8[iArr10[bArr13[2]] & Utils.MAX_STRENGTH_VALUE]);
        int i19 = iArr9[i7 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[3]] >>> 24] ^ (i19 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[3]] >>> 16) & Utils.MAX_STRENGTH_VALUE] ^ (i19 >>> 16));
        bArr2[14] = (byte) (bArr8[(iArr10[bArr12[3]] >>> 8) & Utils.MAX_STRENGTH_VALUE] ^ (i19 >>> 8));
        bArr2[15] = (byte) (i19 ^ bArr8[iArr10[bArr13[3]] & Utils.MAX_STRENGTH_VALUE]);
    }
}
