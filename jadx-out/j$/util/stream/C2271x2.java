package j$.util.stream;

/* renamed from: j$.util.stream.x2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2271x2 extends j$.util.stream.AbstractC2251t2 {

    /* renamed from: c, reason: collision with root package name */
    public j$.util.stream.M2 f25875c;

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.stream.M2, j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [j$.util.stream.Q2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.Q2] */
    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        ?? r02;
        if (j9 >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j9 <= 0) {
            r02 = new j$.util.stream.Q2();
        } else {
            r02 = new j$.util.stream.M2((int) j9);
        }
        this.f25875c = r02;
    }

    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public final void k() {
        int[] iArr = (int[]) this.f25875c.d();
        java.util.Arrays.sort(iArr);
        long length = iArr.length;
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25714a;
        interfaceC2192h2.l(length);
        int i9 = 0;
        if (!this.f25847b) {
            int length2 = iArr.length;
            while (i9 < length2) {
                interfaceC2192h2.accept(iArr[i9]);
                i9++;
            }
        } else {
            int length3 = iArr.length;
            while (i9 < length3) {
                int i10 = iArr[i9];
                if (interfaceC2192h2.n()) {
                    break;
                }
                interfaceC2192h2.accept(i10);
                i9++;
            }
        }
        interfaceC2192h2.k();
    }

    @Override // j$.util.stream.InterfaceC2182f2, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        this.f25875c.accept(i9);
    }
}
