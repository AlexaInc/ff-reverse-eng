package H;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class h extends m {
    public h(G.e eVar) {
        super(eVar);
        eVar.f609e.f();
        eVar.f611f.f();
        this.f833f = ((G.h) eVar).K0();
    }

    private void q(f fVar) {
        this.f835h.f803k.add(fVar);
        fVar.f804l.add(this.f835h);
    }

    @Override // H.m, H.d
    public void a(d dVar) {
        f fVar = this.f835h;
        if (fVar.f795c && !fVar.f802j) {
            this.f835h.d((int) ((((f) fVar.f804l.get(0)).f799g * ((G.h) this.f829b).N0()) + 0.5f));
        }
    }

    @Override // H.m
    void d() {
        G.h hVar = (G.h) this.f829b;
        int L02 = hVar.L0();
        int M02 = hVar.M0();
        hVar.N0();
        if (hVar.K0() == 1) {
            if (L02 != -1) {
                this.f835h.f804l.add(this.f829b.f588N.f609e.f835h);
                this.f829b.f588N.f609e.f835h.f803k.add(this.f835h);
                this.f835h.f798f = L02;
            } else if (M02 != -1) {
                this.f835h.f804l.add(this.f829b.f588N.f609e.f836i);
                this.f829b.f588N.f609e.f836i.f803k.add(this.f835h);
                this.f835h.f798f = -M02;
            } else {
                f fVar = this.f835h;
                fVar.f794b = true;
                fVar.f804l.add(this.f829b.f588N.f609e.f836i);
                this.f829b.f588N.f609e.f836i.f803k.add(this.f835h);
            }
            q(this.f829b.f609e.f835h);
            q(this.f829b.f609e.f836i);
            return;
        }
        if (L02 != -1) {
            this.f835h.f804l.add(this.f829b.f588N.f611f.f835h);
            this.f829b.f588N.f611f.f835h.f803k.add(this.f835h);
            this.f835h.f798f = L02;
        } else if (M02 != -1) {
            this.f835h.f804l.add(this.f829b.f588N.f611f.f836i);
            this.f829b.f588N.f611f.f836i.f803k.add(this.f835h);
            this.f835h.f798f = -M02;
        } else {
            f fVar2 = this.f835h;
            fVar2.f794b = true;
            fVar2.f804l.add(this.f829b.f588N.f611f.f836i);
            this.f829b.f588N.f611f.f836i.f803k.add(this.f835h);
        }
        q(this.f829b.f611f.f835h);
        q(this.f829b.f611f.f836i);
    }

    @Override // H.m
    public void e() {
        if (((G.h) this.f829b).K0() == 1) {
            this.f829b.F0(this.f835h.f799g);
        } else {
            this.f829b.G0(this.f835h.f799g);
        }
    }

    @Override // H.m
    void f() {
        this.f835h.c();
    }

    @Override // H.m
    boolean m() {
        return false;
    }
}
