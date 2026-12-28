package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class m extends G.e {

    /* renamed from: w0, reason: collision with root package name */
    public java.util.ArrayList f1076w0 = new java.util.ArrayList();

    public abstract void K0();

    public void L0(G.e eVar) {
        this.f1076w0.remove(eVar);
        eVar.w0(null);
    }

    public void M0() {
        this.f1076w0.clear();
    }

    @Override // G.e
    public void Y() {
        this.f1076w0.clear();
        super.Y();
    }

    @Override // G.e
    public void a0(F.c cVar) {
        super.a0(cVar);
        int size = this.f1076w0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((G.e) this.f1076w0.get(i9)).a0(cVar);
        }
    }

    public void b(G.e eVar) {
        this.f1076w0.add(eVar);
        if (eVar.G() != null) {
            ((G.m) eVar.G()).L0(eVar);
        }
        eVar.w0(this);
    }
}
