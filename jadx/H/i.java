package H;

import H.f;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class i extends m {
    public i(G.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f835h.f803k.add(fVar);
        fVar.f804l.add(this.f835h);
    }

    @Override // H.m, H.d
    public void a(d dVar) {
        G.a aVar = (G.a) this.f829b;
        int L02 = aVar.L0();
        Iterator it = this.f835h.f804l.iterator();
        int i5 = 0;
        int i6 = -1;
        while (it.hasNext()) {
            int i7 = ((f) it.next()).f799g;
            if (i6 == -1 || i7 < i6) {
                i6 = i7;
            }
            if (i5 < i7) {
                i5 = i7;
            }
        }
        if (L02 == 0 || L02 == 2) {
            this.f835h.d(i6 + aVar.M0());
        } else {
            this.f835h.d(i5 + aVar.M0());
        }
    }

    @Override // H.m
    void d() {
        G.e eVar = this.f829b;
        if (eVar instanceof G.a) {
            this.f835h.f794b = true;
            G.a aVar = (G.a) eVar;
            int L02 = aVar.L0();
            boolean K02 = aVar.K0();
            int i5 = 0;
            if (L02 == 0) {
                this.f835h.f797e = f.a.LEFT;
                while (i5 < aVar.f729x0) {
                    G.e eVar2 = aVar.f728w0[i5];
                    if (K02 || eVar2.O() != 8) {
                        f fVar = eVar2.f609e.f835h;
                        fVar.f803k.add(this.f835h);
                        this.f835h.f804l.add(fVar);
                    }
                    i5++;
                }
                q(this.f829b.f609e.f835h);
                q(this.f829b.f609e.f836i);
                return;
            }
            if (L02 == 1) {
                this.f835h.f797e = f.a.RIGHT;
                while (i5 < aVar.f729x0) {
                    G.e eVar3 = aVar.f728w0[i5];
                    if (K02 || eVar3.O() != 8) {
                        f fVar2 = eVar3.f609e.f836i;
                        fVar2.f803k.add(this.f835h);
                        this.f835h.f804l.add(fVar2);
                    }
                    i5++;
                }
                q(this.f829b.f609e.f835h);
                q(this.f829b.f609e.f836i);
                return;
            }
            if (L02 == 2) {
                this.f835h.f797e = f.a.TOP;
                while (i5 < aVar.f729x0) {
                    G.e eVar4 = aVar.f728w0[i5];
                    if (K02 || eVar4.O() != 8) {
                        f fVar3 = eVar4.f611f.f835h;
                        fVar3.f803k.add(this.f835h);
                        this.f835h.f804l.add(fVar3);
                    }
                    i5++;
                }
                q(this.f829b.f611f.f835h);
                q(this.f829b.f611f.f836i);
                return;
            }
            if (L02 != 3) {
                return;
            }
            this.f835h.f797e = f.a.BOTTOM;
            while (i5 < aVar.f729x0) {
                G.e eVar5 = aVar.f728w0[i5];
                if (K02 || eVar5.O() != 8) {
                    f fVar4 = eVar5.f611f.f836i;
                    fVar4.f803k.add(this.f835h);
                    this.f835h.f804l.add(fVar4);
                }
                i5++;
            }
            q(this.f829b.f611f.f835h);
            q(this.f829b.f611f.f836i);
        }
    }

    @Override // H.m
    public void e() {
        G.e eVar = this.f829b;
        if (eVar instanceof G.a) {
            int L02 = ((G.a) eVar).L0();
            if (L02 == 0 || L02 == 1) {
                this.f829b.F0(this.f835h.f799g);
            } else {
                this.f829b.G0(this.f835h.f799g);
            }
        }
    }

    @Override // H.m
    void f() {
        this.f830c = null;
        this.f835h.c();
    }

    @Override // H.m
    boolean m() {
        return false;
    }
}
