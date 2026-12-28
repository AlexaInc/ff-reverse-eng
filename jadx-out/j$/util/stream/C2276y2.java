package j$.util.stream;

/* renamed from: j$.util.stream.y2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2276y2 extends j$.util.stream.AbstractC2256u2 {

    /* renamed from: c, reason: collision with root package name */
    public j$.util.stream.O2 f25883c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.O2, j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.Q2] */
    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        ?? r02;
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j9 <= 0) {
            r02 = new j$.util.stream.Q2();
        } else {
            r02 = new j$.util.stream.O2((int) j9);
        }
        this.f25883c = r02;
    }

    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        long[] jArr = (long[]) this.f25883c.d();
        java.util.Arrays.sort(jArr);
        long length = jArr.length;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25723a;
        interfaceC2192h2.l(length);
        int i9 = 0;
        if (!this.f25853b) {
            int length2 = jArr.length;
            while (i9 < length2) {
                interfaceC2192h2.accept(jArr[i9]);
                i9++;
            }
        } else {
            int length3 = jArr.length;
            while (i9 < length3) {
                long j9 = jArr[i9];
                if (interfaceC2192h2.n()) {
                    break;
                }
                interfaceC2192h2.accept(j9);
                i9++;
            }
        }
        interfaceC2192h2.k();
    }

    @Override // j$.util.stream.InterfaceC2187g2, j$.util.stream.InterfaceC2192h2
    public final void accept(long j9) {
        this.f25883c.accept(j9);
    }
}
