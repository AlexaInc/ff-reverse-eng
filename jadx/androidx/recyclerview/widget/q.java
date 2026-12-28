package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    final y.i f8179a = new y.i();

    /* renamed from: b, reason: collision with root package name */
    final y.f f8180b = new y.f();

    static class a {

        /* renamed from: d, reason: collision with root package name */
        static V.d f8181d = new V.e(20);

        /* renamed from: a, reason: collision with root package name */
        int f8182a;

        /* renamed from: b, reason: collision with root package name */
        RecyclerView.l.b f8183b;

        /* renamed from: c, reason: collision with root package name */
        RecyclerView.l.b f8184c;

        private a() {
        }

        static void a() {
            while (f8181d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) f8181d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f8182a = 0;
            aVar.f8183b = null;
            aVar.f8184c = null;
            f8181d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.B b5);

        void b(RecyclerView.B b5, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void c(RecyclerView.B b5, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void d(RecyclerView.B b5, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);
    }

    q() {
    }

    private RecyclerView.l.b l(RecyclerView.B b5, int i5) {
        a aVar;
        RecyclerView.l.b bVar;
        int f5 = this.f8179a.f(b5);
        if (f5 >= 0 && (aVar = (a) this.f8179a.l(f5)) != null) {
            int i6 = aVar.f8182a;
            if ((i6 & i5) != 0) {
                int i7 = (~i5) & i6;
                aVar.f8182a = i7;
                if (i5 == 4) {
                    bVar = aVar.f8183b;
                } else {
                    if (i5 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f8184c;
                }
                if ((i7 & 12) == 0) {
                    this.f8179a.j(f5);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    void a(RecyclerView.B b5, RecyclerView.l.b bVar) {
        a aVar = (a) this.f8179a.get(b5);
        if (aVar == null) {
            aVar = a.b();
            this.f8179a.put(b5, aVar);
        }
        aVar.f8182a |= 2;
        aVar.f8183b = bVar;
    }

    void b(RecyclerView.B b5) {
        a aVar = (a) this.f8179a.get(b5);
        if (aVar == null) {
            aVar = a.b();
            this.f8179a.put(b5, aVar);
        }
        aVar.f8182a |= 1;
    }

    void c(long j5, RecyclerView.B b5) {
        this.f8180b.j(j5, b5);
    }

    void d(RecyclerView.B b5, RecyclerView.l.b bVar) {
        a aVar = (a) this.f8179a.get(b5);
        if (aVar == null) {
            aVar = a.b();
            this.f8179a.put(b5, aVar);
        }
        aVar.f8184c = bVar;
        aVar.f8182a |= 8;
    }

    void e(RecyclerView.B b5, RecyclerView.l.b bVar) {
        a aVar = (a) this.f8179a.get(b5);
        if (aVar == null) {
            aVar = a.b();
            this.f8179a.put(b5, aVar);
        }
        aVar.f8183b = bVar;
        aVar.f8182a |= 4;
    }

    void f() {
        this.f8179a.clear();
        this.f8180b.b();
    }

    RecyclerView.B g(long j5) {
        return (RecyclerView.B) this.f8180b.d(j5);
    }

    boolean h(RecyclerView.B b5) {
        a aVar = (a) this.f8179a.get(b5);
        return (aVar == null || (aVar.f8182a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.B b5) {
        a aVar = (a) this.f8179a.get(b5);
        return (aVar == null || (aVar.f8182a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.B b5) {
        p(b5);
    }

    RecyclerView.l.b m(RecyclerView.B b5) {
        return l(b5, 8);
    }

    RecyclerView.l.b n(RecyclerView.B b5) {
        return l(b5, 4);
    }

    void o(b bVar) {
        for (int size = this.f8179a.size() - 1; size >= 0; size--) {
            RecyclerView.B b5 = (RecyclerView.B) this.f8179a.h(size);
            a aVar = (a) this.f8179a.j(size);
            int i5 = aVar.f8182a;
            if ((i5 & 3) == 3) {
                bVar.a(b5);
            } else if ((i5 & 1) != 0) {
                RecyclerView.l.b bVar2 = aVar.f8183b;
                if (bVar2 == null) {
                    bVar.a(b5);
                } else {
                    bVar.c(b5, bVar2, aVar.f8184c);
                }
            } else if ((i5 & 14) == 14) {
                bVar.b(b5, aVar.f8183b, aVar.f8184c);
            } else if ((i5 & 12) == 12) {
                bVar.d(b5, aVar.f8183b, aVar.f8184c);
            } else if ((i5 & 4) != 0) {
                bVar.c(b5, aVar.f8183b, null);
            } else if ((i5 & 8) != 0) {
                bVar.b(b5, aVar.f8183b, aVar.f8184c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.B b5) {
        a aVar = (a) this.f8179a.get(b5);
        if (aVar == null) {
            return;
        }
        aVar.f8182a &= -2;
    }

    void q(RecyclerView.B b5) {
        int q5 = this.f8180b.q() - 1;
        while (true) {
            if (q5 < 0) {
                break;
            }
            if (b5 == this.f8180b.s(q5)) {
                this.f8180b.p(q5);
                break;
            }
            q5--;
        }
        a aVar = (a) this.f8179a.remove(b5);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
