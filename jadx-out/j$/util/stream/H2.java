package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class H2 extends j$.util.stream.AbstractC2261v2 {

    /* renamed from: d, reason: collision with root package name */
    public java.lang.Object[] f25546d;

    /* renamed from: e, reason: collision with root package name */
    public int f25547e;

    @Override // j$.util.stream.AbstractC2172d2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f25546d = new java.lang.Object[(int) j9];
    }

    @Override // j$.util.stream.AbstractC2172d2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        int i9 = 0;
        java.util.Arrays.sort(this.f25546d, 0, this.f25547e, this.f25857b);
        long j9 = this.f25547e;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25734a;
        interfaceC2192h2.l(j9);
        if (!this.f25858c) {
            while (i9 < this.f25547e) {
                interfaceC2192h2.accept((j$.util.stream.InterfaceC2192h2) this.f25546d[i9]);
                i9++;
            }
        } else {
            while (i9 < this.f25547e && !interfaceC2192h2.n()) {
                interfaceC2192h2.accept((j$.util.stream.InterfaceC2192h2) this.f25546d[i9]);
                i9++;
            }
        }
        interfaceC2192h2.k();
        this.f25546d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        java.lang.Object[] objArr = this.f25546d;
        int i9 = this.f25547e;
        this.f25547e = i9 + 1;
        objArr[i9] = obj;
    }
}
