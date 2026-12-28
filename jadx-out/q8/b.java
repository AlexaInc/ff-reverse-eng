package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b extends java.io.InputStream implements java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f30345a;

    /* renamed from: b, reason: collision with root package name */
    private int f30346b;

    /* renamed from: c, reason: collision with root package name */
    private int f30347c;

    /* renamed from: d, reason: collision with root package name */
    private final q8.k f30348d;

    public b(java.io.InputStream inputStream) {
        this(inputStream, 16384, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        q8.k.a(this.f30348d);
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f30347c >= this.f30346b) {
            byte[] bArr = this.f30345a;
            int read = read(bArr, 0, bArr.length);
            this.f30346b = read;
            this.f30347c = 0;
            if (read == -1) {
                return -1;
            }
        }
        byte[] bArr2 = this.f30345a;
        int i9 = this.f30347c;
        this.f30347c = i9 + 1;
        return bArr2[i9] & 255;
    }

    public b(java.io.InputStream inputStream, int i9, byte[] bArr) {
        q8.k kVar = new q8.k();
        this.f30348d = kVar;
        if (i9 <= 0) {
            throw new java.lang.IllegalArgumentException("Bad buffer size:" + i9);
        }
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("source is null");
        }
        this.f30345a = new byte[i9];
        this.f30346b = 0;
        this.f30347c = 0;
        try {
            q8.k.c(kVar, inputStream);
            if (bArr != null) {
                q8.e.s(kVar, bArr);
            }
        } catch (q8.c e9) {
            throw new java.io.IOException("Brotli decoder initialization failed", e9);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("Bad offset: " + i9);
        }
        if (i10 >= 0) {
            int i11 = i9 + i10;
            if (i11 > bArr.length) {
                throw new java.lang.IllegalArgumentException("Buffer overflow: " + i11 + " > " + bArr.length);
            }
            if (i10 == 0) {
                return 0;
            }
            int max = java.lang.Math.max(this.f30346b - this.f30347c, 0);
            if (max != 0) {
                max = java.lang.Math.min(max, i10);
                java.lang.System.arraycopy(this.f30345a, this.f30347c, bArr, i9, max);
                this.f30347c += max;
                i9 += max;
                i10 -= max;
                if (i10 == 0) {
                    return max;
                }
            }
            try {
                q8.k kVar = this.f30348d;
                kVar.f30396Z = bArr;
                kVar.f30391U = i9;
                kVar.f30392V = i10;
                kVar.f30393W = 0;
                q8.e.i(kVar);
                int i12 = this.f30348d.f30393W;
                if (i12 == 0) {
                    return -1;
                }
                return i12 + max;
            } catch (q8.c e9) {
                throw new java.io.IOException("Brotli stream decoding failed", e9);
            }
        }
        throw new java.lang.IllegalArgumentException("Bad length: " + i10);
    }
}
