package G;

import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class m extends e {

    /* renamed from: w0, reason: collision with root package name */
    public ArrayList f744w0 = new ArrayList();

    public abstract void K0();

    public void L0(e eVar) {
        this.f744w0.remove(eVar);
        eVar.w0(null);
    }

    public void M0() {
        this.f744w0.clear();
    }

    @Override // G.e
    public void Y() {
        this.f744w0.clear();
        super.Y();
    }

    @Override // G.e
    public void a0(F.c cVar) {
        super.a0(cVar);
        int size = this.f744w0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((e) this.f744w0.get(i5)).a0(cVar);
        }
    }

    public void b(e eVar) {
        this.f744w0.add(eVar);
        if (eVar.G() != null) {
            ((m) eVar.G()).L0(eVar);
        }
        eVar.w0(this);
    }
}
