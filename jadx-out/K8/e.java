package K8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class e implements K8.b {

    /* renamed from: a, reason: collision with root package name */
    protected final byte[] f2008a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: b, reason: collision with root package name */
    protected final byte[] f2009b = new byte[128];

    public e() {
        d();
    }

    private static boolean c(char c9) {
        return c9 == '\n' || c9 == '\r' || c9 == '\t' || c9 == ' ';
    }

    @Override // K8.b
    public int a(java.lang.String str, java.io.OutputStream outputStream) {
        int length = str.length();
        while (length > 0 && c(str.charAt(length - 1))) {
            length--;
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            while (i9 < length && c(str.charAt(i9))) {
                i9++;
            }
            int i11 = i9 + 1;
            byte b9 = this.f2009b[str.charAt(i9)];
            while (i11 < length && c(str.charAt(i11))) {
                i11++;
            }
            int i12 = i11 + 1;
            byte b10 = this.f2009b[str.charAt(i11)];
            if ((b9 | b10) < 0) {
                throw new java.io.IOException("invalid characters encountered in Hex string");
            }
            outputStream.write((b9 << 4) | b10);
            i10++;
            i9 = i12;
        }
        return i10;
    }

    @Override // K8.b
    public int b(byte[] bArr, int i9, int i10, java.io.OutputStream outputStream) {
        for (int i11 = i9; i11 < i9 + i10; i11++) {
            byte b9 = bArr[i11];
            outputStream.write(this.f2008a[(b9 & 255) >>> 4]);
            outputStream.write(this.f2008a[b9 & 15]);
        }
        return i10 * 2;
    }

    protected void d() {
        int i9 = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f2009b;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = -1;
            i10++;
        }
        while (true) {
            byte[] bArr2 = this.f2008a;
            if (i9 >= bArr2.length) {
                byte[] bArr3 = this.f2009b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
            this.f2009b[bArr2[i9]] = (byte) i9;
            i9++;
        }
    }
}
