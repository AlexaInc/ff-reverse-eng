package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class K0 extends java.io.OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private long f26425a = 0;

    K0() {
    }

    final long a() {
        return this.f26425a;
    }

    @Override // java.io.OutputStream
    public final void write(int i9) {
        this.f26425a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f26425a += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i9, int i10) {
        int length;
        int i11;
        if (i9 >= 0 && i9 <= (length = bArr.length) && i10 >= 0 && (i11 = i9 + i10) <= length && i11 >= 0) {
            this.f26425a += i10;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }
}
