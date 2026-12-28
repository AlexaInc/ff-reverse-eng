package H;

/* loaded from: /home/user/ff_apk/classes.dex */
class g extends H.f {

    /* renamed from: m, reason: collision with root package name */
    public int f1308m;

    public g(H.m mVar) {
        super(mVar);
        if (mVar instanceof H.j) {
            this.f1291e = H.f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f1291e = H.f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // H.f
    public void d(int i9) {
        if (this.f1296j) {
            return;
        }
        this.f1296j = true;
        this.f1293g = i9;
        for (H.d dVar : this.f1297k) {
            dVar.a(dVar);
        }
    }
}
