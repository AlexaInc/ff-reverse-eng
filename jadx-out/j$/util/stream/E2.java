package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class E2 extends j$.util.stream.AbstractC2246s2 {

    /* renamed from: c, reason: collision with root package name */
    public double[] f25513c;

    /* renamed from: d, reason: collision with root package name */
    public int f25514d;

    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f25513c = new double[(int) j9];
    }

    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        int i9 = 0;
        java.util.Arrays.sort(this.f25513c, 0, this.f25514d);
        long j9 = this.f25514d;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25710a;
        interfaceC2192h2.l(j9);
        if (!this.f25840b) {
            while (i9 < this.f25514d) {
                interfaceC2192h2.accept(this.f25513c[i9]);
                i9++;
            }
        } else {
            while (i9 < this.f25514d && !interfaceC2192h2.n()) {
                interfaceC2192h2.accept(this.f25513c[i9]);
                i9++;
            }
        }
        interfaceC2192h2.k();
        this.f25513c = null;
    }

    @Override // j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final void accept(double d9) {
        double[] dArr = this.f25513c;
        int i9 = this.f25514d;
        this.f25514d = i9 + 1;
        dArr[i9] = d9;
    }
}
