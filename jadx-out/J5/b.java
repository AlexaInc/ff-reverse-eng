package J5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b extends java.io.OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private long f1844a = 0;

    b() {
    }

    long a() {
        return this.f1844a;
    }

    @Override // java.io.OutputStream
    public void write(int i9) {
        this.f1844a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f1844a += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i9, int i10) {
        int i11;
        if (i9 >= 0 && i9 <= bArr.length && i10 >= 0 && (i11 = i9 + i10) <= bArr.length && i11 >= 0) {
            this.f1844a += i10;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }
}
