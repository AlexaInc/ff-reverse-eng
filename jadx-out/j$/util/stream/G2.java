package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class G2 extends j$.util.stream.AbstractC2256u2 {

    /* renamed from: c, reason: collision with root package name */
    public long[] f25537c;

    /* renamed from: d, reason: collision with root package name */
    public int f25538d;

    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f25537c = new long[(int) j9];
    }

    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        int i9 = 0;
        java.util.Arrays.sort(this.f25537c, 0, this.f25538d);
        long j9 = this.f25538d;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25723a;
        interfaceC2192h2.l(j9);
        if (!this.f25853b) {
            while (i9 < this.f25538d) {
                interfaceC2192h2.accept(this.f25537c[i9]);
                i9++;
            }
        } else {
            while (i9 < this.f25538d && !interfaceC2192h2.n()) {
                interfaceC2192h2.accept(this.f25537c[i9]);
                i9++;
            }
        }
        interfaceC2192h2.k();
        this.f25537c = null;
    }

    @Override // j$.util.stream.InterfaceC2187g2, j$.util.stream.InterfaceC2192h2
    public final void accept(long j9) {
        long[] jArr = this.f25537c;
        int i9 = this.f25538d;
        this.f25538d = i9 + 1;
        jArr[i9] = j9;
    }
}
