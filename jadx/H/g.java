package H;

import H.f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class g extends f {

    /* renamed from: m, reason: collision with root package name */
    public int f814m;

    public g(m mVar) {
        super(mVar);
        if (mVar instanceof j) {
            this.f797e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f797e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // H.f
    public void d(int i5) {
        if (this.f802j) {
            return;
        }
        this.f802j = true;
        this.f799g = i5;
        for (d dVar : this.f803k) {
            dVar.a(dVar);
        }
    }
}
