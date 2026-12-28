package j$.util.stream;

/* renamed from: j$.util.stream.w2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2266w2 extends j$.util.stream.AbstractC2246s2 {

    /* renamed from: c, reason: collision with root package name */
    public j$.util.stream.K2 f25865c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.K2, j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.Q2] */
    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        ?? r02;
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j9 <= 0) {
            r02 = new j$.util.stream.Q2();
        } else {
            r02 = new j$.util.stream.K2((int) j9);
        }
        this.f25865c = r02;
    }

    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        double[] dArr = (double[]) this.f25865c.d();
        java.util.Arrays.sort(dArr);
        long length = dArr.length;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25710a;
        interfaceC2192h2.l(length);
        int i9 = 0;
        if (!this.f25840b) {
            int length2 = dArr.length;
            while (i9 < length2) {
                interfaceC2192h2.accept(dArr[i9]);
                i9++;
            }
        } else {
            int length3 = dArr.length;
            while (i9 < length3) {
                double d9 = dArr[i9];
                if (interfaceC2192h2.n()) {
                    break;
                }
                interfaceC2192h2.accept(d9);
                i9++;
            }
        }
        interfaceC2192h2.k();
    }

    @Override // j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final void accept(double d9) {
        this.f25865c.accept(d9);
    }
}
