package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class o extends s8.k {

    /* renamed from: b, reason: collision with root package name */
    private int f30759b;

    public o() {
        this.f30759b = -1;
    }

    private int l() {
        if (this.f30759b < 0) {
            java.util.Enumeration j9 = j();
            int i9 = 0;
            while (j9.hasMoreElements()) {
                i9 += ((s8.b) j9.nextElement()).b().f().e();
            }
            this.f30759b = i9;
        }
        return this.f30759b;
    }

    @Override // s8.j
    void d(s8.h hVar) {
        s8.h a9 = hVar.a();
        int l9 = l();
        hVar.b(48);
        hVar.e(l9);
        java.util.Enumeration j9 = j();
        while (j9.hasMoreElements()) {
            a9.f((s8.b) j9.nextElement());
        }
    }

    @Override // s8.j
    int e() {
        int l9 = l();
        return s8.q.a(l9) + 1 + l9;
    }

    public o(s8.c cVar) {
        super(cVar);
        this.f30759b = -1;
    }
}
