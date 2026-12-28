package l4;

/* renamed from: l4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2760g extends java.io.OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private long f28169a = 0;

    C2760g() {
    }

    final long a() {
        return this.f28169a;
    }

    @Override // java.io.OutputStream
    public final void write(int i9) {
        this.f28169a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f28169a += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i9, int i10) {
        int length;
        int i11;
        if (i9 >= 0 && i9 <= (length = bArr.length) && i10 >= 0 && (i11 = i9 + i10) <= length && i11 >= 0) {
            this.f28169a += i10;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }
}
