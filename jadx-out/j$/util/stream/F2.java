package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class F2 extends j$.util.stream.AbstractC2251t2 {

    /* renamed from: c, reason: collision with root package name */
    public int[] f25527c;

    /* renamed from: d, reason: collision with root package name */
    public int f25528d;

    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f25527c = new int[(int) j9];
    }

    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        int i9 = 0;
        java.util.Arrays.sort(this.f25527c, 0, this.f25528d);
        long j9 = this.f25528d;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25714a;
        interfaceC2192h2.l(j9);
        if (!this.f25847b) {
            while (i9 < this.f25528d) {
                interfaceC2192h2.accept(this.f25527c[i9]);
                i9++;
            }
        } else {
            while (i9 < this.f25528d && !interfaceC2192h2.n()) {
                interfaceC2192h2.accept(this.f25527c[i9]);
                i9++;
            }
        }
        interfaceC2192h2.k();
        this.f25527c = null;
    }

    @Override // j$.util.stream.InterfaceC2182f2, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        int[] iArr = this.f25527c;
        int i10 = this.f25528d;
        this.f25528d = i10 + 1;
        iArr[i10] = i9;
    }
}
