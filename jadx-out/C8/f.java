package C8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f {

    /* renamed from: g, reason: collision with root package name */
    protected static C8.d[] f512g = new C8.d[0];

    /* renamed from: a, reason: collision with root package name */
    protected C8.c f513a;

    /* renamed from: b, reason: collision with root package name */
    protected C8.d f514b;

    /* renamed from: c, reason: collision with root package name */
    protected C8.d f515c;

    /* renamed from: d, reason: collision with root package name */
    protected C8.d[] f516d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f517e;

    /* renamed from: f, reason: collision with root package name */
    protected java.util.Hashtable f518f;

    public static abstract class a extends C8.f {
        protected a(C8.c cVar, C8.d dVar, C8.d dVar2) {
            super(cVar, dVar, dVar2);
        }

        @Override // C8.f
        protected boolean v() {
            C8.d k9;
            C8.d o9;
            C8.c g9 = g();
            C8.d dVar = this.f514b;
            C8.d k10 = g9.k();
            C8.d l9 = g9.l();
            int n9 = g9.n();
            if (n9 != 6) {
                C8.d dVar2 = this.f515c;
                C8.d i9 = dVar2.a(dVar).i(dVar2);
                if (n9 != 0) {
                    if (n9 != 1) {
                        throw new java.lang.IllegalStateException("unsupported coordinate system");
                    }
                    C8.d dVar3 = this.f516d[0];
                    if (!dVar3.g()) {
                        C8.d i10 = dVar3.i(dVar3.n());
                        i9 = i9.i(dVar3);
                        k10 = k10.i(dVar3);
                        l9 = l9.i(i10);
                    }
                }
                return i9.equals(dVar.a(k10).i(dVar.n()).a(l9));
            }
            C8.d dVar4 = this.f516d[0];
            boolean g10 = dVar4.g();
            if (dVar.h()) {
                C8.d n10 = this.f515c.n();
                if (!g10) {
                    l9 = l9.i(dVar4.n());
                }
                return n10.equals(l9);
            }
            C8.d dVar5 = this.f515c;
            C8.d n11 = dVar.n();
            if (g10) {
                k9 = dVar5.n().a(dVar5).a(k10);
                o9 = n11.n().a(l9);
            } else {
                C8.d n12 = dVar4.n();
                C8.d n13 = n12.n();
                k9 = dVar5.a(dVar4).k(dVar5, k10, n12);
                o9 = n11.o(l9, n13);
            }
            return k9.i(n11).equals(o9);
        }

        protected a(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr) {
            super(cVar, dVar, dVar2, dVarArr);
        }
    }

    public static abstract class b extends C8.f {
        protected b(C8.c cVar, C8.d dVar, C8.d dVar2) {
            super(cVar, dVar, dVar2);
        }

        @Override // C8.f
        protected boolean v() {
            C8.d dVar = this.f514b;
            C8.d dVar2 = this.f515c;
            C8.d k9 = this.f513a.k();
            C8.d l9 = this.f513a.l();
            C8.d n9 = dVar2.n();
            int h9 = h();
            if (h9 != 0) {
                if (h9 == 1) {
                    C8.d dVar3 = this.f516d[0];
                    if (!dVar3.g()) {
                        C8.d n10 = dVar3.n();
                        C8.d i9 = dVar3.i(n10);
                        n9 = n9.i(dVar3);
                        k9 = k9.i(n10);
                        l9 = l9.i(i9);
                    }
                } else {
                    if (h9 != 2 && h9 != 3 && h9 != 4) {
                        throw new java.lang.IllegalStateException("unsupported coordinate system");
                    }
                    C8.d dVar4 = this.f516d[0];
                    if (!dVar4.g()) {
                        C8.d n11 = dVar4.n();
                        C8.d n12 = n11.n();
                        C8.d i10 = n11.i(n12);
                        k9 = k9.i(n12);
                        l9 = l9.i(i10);
                    }
                }
            }
            return n9.equals(dVar.n().a(k9).i(dVar).a(l9));
        }

        protected b(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr) {
            super(cVar, dVar, dVar2, dVarArr);
        }
    }

    public static class c extends C8.f.a {
        public c(C8.c cVar, C8.d dVar, C8.d dVar2) {
            this(cVar, dVar, dVar2, false);
        }

        @Override // C8.f
        public C8.f a(C8.f fVar) {
            C8.d dVar;
            C8.d dVar2;
            C8.d dVar3;
            C8.d dVar4;
            C8.d dVar5;
            C8.d dVar6;
            if (o()) {
                return fVar;
            }
            if (fVar.o()) {
                return this;
            }
            C8.c g9 = g();
            int n9 = g9.n();
            C8.d dVar7 = this.f514b;
            C8.d dVar8 = fVar.f514b;
            if (n9 == 0) {
                C8.d dVar9 = this.f515c;
                C8.d dVar10 = fVar.f515c;
                C8.d a9 = dVar7.a(dVar8);
                C8.d a10 = dVar9.a(dVar10);
                if (a9.h()) {
                    return a10.h() ? w() : g9.q();
                }
                C8.d d9 = a10.d(a9);
                C8.d a11 = d9.n().a(d9).a(a9).a(g9.k());
                return new C8.f.c(g9, a11, d9.i(dVar7.a(a11)).a(a11).a(dVar9), this.f517e);
            }
            if (n9 == 1) {
                C8.d dVar11 = this.f515c;
                C8.d dVar12 = this.f516d[0];
                C8.d dVar13 = fVar.f515c;
                C8.d dVar14 = fVar.f516d[0];
                boolean g10 = dVar14.g();
                C8.d a12 = dVar12.i(dVar13).a(g10 ? dVar11 : dVar11.i(dVar14));
                C8.d a13 = dVar12.i(dVar8).a(g10 ? dVar7 : dVar7.i(dVar14));
                if (a13.h()) {
                    return a12.h() ? w() : g9.q();
                }
                C8.d n10 = a13.n();
                C8.d i9 = n10.i(a13);
                if (!g10) {
                    dVar12 = dVar12.i(dVar14);
                }
                C8.d a14 = a12.a(a13);
                C8.d a15 = a14.k(a12, n10, g9.k()).i(dVar12).a(i9);
                C8.d i10 = a13.i(a15);
                if (!g10) {
                    n10 = n10.i(dVar14);
                }
                return new C8.f.c(g9, i10, a12.k(dVar7, a13, dVar11).k(n10, a14, a15), new C8.d[]{i9.i(dVar12)}, this.f517e);
            }
            if (n9 != 6) {
                throw new java.lang.IllegalStateException("unsupported coordinate system");
            }
            if (dVar7.h()) {
                return dVar8.h() ? g9.q() : fVar.a(this);
            }
            C8.d dVar15 = this.f515c;
            C8.d dVar16 = this.f516d[0];
            C8.d dVar17 = fVar.f515c;
            C8.d dVar18 = fVar.f516d[0];
            boolean g11 = dVar16.g();
            if (g11) {
                dVar = dVar8;
                dVar2 = dVar17;
            } else {
                dVar = dVar8.i(dVar16);
                dVar2 = dVar17.i(dVar16);
            }
            boolean g12 = dVar18.g();
            if (g12) {
                dVar3 = dVar15;
            } else {
                dVar7 = dVar7.i(dVar18);
                dVar3 = dVar15.i(dVar18);
            }
            C8.d a16 = dVar3.a(dVar2);
            C8.d a17 = dVar7.a(dVar);
            if (a17.h()) {
                return a16.h() ? w() : g9.q();
            }
            if (dVar8.h()) {
                C8.f s9 = s();
                C8.d l9 = s9.l();
                C8.d m9 = s9.m();
                C8.d d10 = m9.a(dVar17).d(l9);
                dVar5 = d10.n().a(d10).a(l9).a(g9.k());
                if (dVar5.h()) {
                    return new C8.f.c(g9, dVar5, g9.l().m(), this.f517e);
                }
                C8.d a18 = d10.i(l9.a(dVar5)).a(dVar5).a(m9).d(dVar5).a(dVar5);
                dVar6 = g9.j(C8.b.f481b);
                dVar4 = a18;
            } else {
                C8.d n11 = a17.n();
                C8.d i11 = a16.i(dVar7);
                C8.d i12 = a16.i(dVar);
                C8.d i13 = i11.i(i12);
                if (i13.h()) {
                    return new C8.f.c(g9, i13, g9.l().m(), this.f517e);
                }
                C8.d i14 = a16.i(n11);
                C8.d i15 = !g12 ? i14.i(dVar18) : i14;
                C8.d o9 = i12.a(n11).o(i15, dVar15.a(dVar16));
                if (!g11) {
                    i15 = i15.i(dVar16);
                }
                dVar4 = o9;
                dVar5 = i13;
                dVar6 = i15;
            }
            return new C8.f.c(g9, dVar5, dVar4, new C8.d[]{dVar6}, this.f517e);
        }

        @Override // C8.f
        public C8.d m() {
            int h9 = h();
            if (h9 != 5 && h9 != 6) {
                return this.f515c;
            }
            C8.d dVar = this.f514b;
            C8.d dVar2 = this.f515c;
            if (o() || dVar.h()) {
                return dVar2;
            }
            C8.d i9 = dVar2.a(dVar).i(dVar);
            if (6 == h9) {
                C8.d dVar3 = this.f516d[0];
                if (!dVar3.g()) {
                    return i9.d(dVar3);
                }
            }
            return i9;
        }

        @Override // C8.f
        public C8.f r() {
            if (!o()) {
                C8.d dVar = this.f514b;
                if (!dVar.h()) {
                    int h9 = h();
                    if (h9 == 0) {
                        return new C8.f.c(this.f513a, dVar, this.f515c.a(dVar), this.f517e);
                    }
                    if (h9 == 1) {
                        return new C8.f.c(this.f513a, dVar, this.f515c.a(dVar), new C8.d[]{this.f516d[0]}, this.f517e);
                    }
                    if (h9 == 5) {
                        return new C8.f.c(this.f513a, dVar, this.f515c.b(), this.f517e);
                    }
                    if (h9 != 6) {
                        throw new java.lang.IllegalStateException("unsupported coordinate system");
                    }
                    C8.d dVar2 = this.f515c;
                    C8.d dVar3 = this.f516d[0];
                    return new C8.f.c(this.f513a, dVar, dVar2.a(dVar3), new C8.d[]{dVar3}, this.f517e);
                }
            }
            return this;
        }

        @Override // C8.f
        public C8.f w() {
            C8.d a9;
            if (o()) {
                return this;
            }
            C8.c g9 = g();
            C8.d dVar = this.f514b;
            if (dVar.h()) {
                return g9.q();
            }
            int n9 = g9.n();
            if (n9 == 0) {
                C8.d a10 = this.f515c.d(dVar).a(dVar);
                C8.d a11 = a10.n().a(a10).a(g9.k());
                return new C8.f.c(g9, a11, dVar.o(a11, a10.b()), this.f517e);
            }
            if (n9 == 1) {
                C8.d dVar2 = this.f515c;
                C8.d dVar3 = this.f516d[0];
                boolean g10 = dVar3.g();
                C8.d i9 = g10 ? dVar : dVar.i(dVar3);
                if (!g10) {
                    dVar2 = dVar2.i(dVar3);
                }
                C8.d n10 = dVar.n();
                C8.d a12 = n10.a(dVar2);
                C8.d n11 = i9.n();
                C8.d a13 = a12.a(i9);
                C8.d k9 = a13.k(a12, n11, g9.k());
                return new C8.f.c(g9, i9.i(k9), n10.n().k(i9, k9, a13), new C8.d[]{i9.i(n11)}, this.f517e);
            }
            if (n9 != 6) {
                throw new java.lang.IllegalStateException("unsupported coordinate system");
            }
            C8.d dVar4 = this.f515c;
            C8.d dVar5 = this.f516d[0];
            boolean g11 = dVar5.g();
            C8.d i10 = g11 ? dVar4 : dVar4.i(dVar5);
            C8.d n12 = g11 ? dVar5 : dVar5.n();
            C8.d k10 = g9.k();
            C8.d i11 = g11 ? k10 : k10.i(n12);
            C8.d a14 = dVar4.n().a(i10).a(i11);
            if (a14.h()) {
                return new C8.f.c(g9, a14, g9.l().m(), this.f517e);
            }
            C8.d n13 = a14.n();
            C8.d i12 = g11 ? a14 : a14.i(n12);
            C8.d l9 = g9.l();
            if (l9.c() < (g9.p() >> 1)) {
                C8.d n14 = dVar4.a(dVar).n();
                a9 = n14.a(a14).a(n12).i(n14).a(l9.g() ? i11.a(n12).n() : i11.o(l9, n12.n())).a(n13);
                if (k10.h()) {
                    a9 = a9.a(i12);
                } else if (!k10.g()) {
                    a9 = a9.a(k10.b().i(i12));
                }
            } else {
                if (!g11) {
                    dVar = dVar.i(dVar5);
                }
                a9 = dVar.o(a14, i10).a(n13).a(i12);
            }
            return new C8.f.c(g9, n13, a9, new C8.d[]{i12}, this.f517e);
        }

        public c(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
            super(cVar, dVar, dVar2);
            if ((dVar == null) != (dVar2 == null)) {
                throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
            }
            if (dVar != null) {
                C8.d.a.s(this.f514b, this.f515c);
                if (cVar != null) {
                    C8.d.a.s(this.f514b, this.f513a.k());
                }
            }
            this.f517e = z9;
        }

        c(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
            super(cVar, dVar, dVar2, dVarArr);
            this.f517e = z9;
        }
    }

    public static class d extends C8.f.b {
        public d(C8.c cVar, C8.d dVar, C8.d dVar2) {
            this(cVar, dVar, dVar2, false);
        }

        protected C8.d A() {
            C8.d[] dVarArr = this.f516d;
            C8.d dVar = dVarArr[1];
            if (dVar != null) {
                return dVar;
            }
            C8.d x9 = x(dVarArr[0], null);
            dVarArr[1] = x9;
            return x9;
        }

        protected C8.d B(C8.d dVar) {
            return D(dVar).a(dVar);
        }

        protected C8.f.d C(boolean z9) {
            C8.d dVar = this.f514b;
            C8.d dVar2 = this.f515c;
            C8.d dVar3 = this.f516d[0];
            C8.d A9 = A();
            C8.d a9 = B(dVar.n()).a(A9);
            C8.d D9 = D(dVar2);
            C8.d i9 = D9.i(dVar2);
            C8.d D10 = D(dVar.i(i9));
            C8.d p9 = a9.n().p(D(D10));
            C8.d D11 = D(i9.n());
            C8.d p10 = a9.i(D10.p(p9)).p(D11);
            C8.d D12 = z9 ? D(D11.i(A9)) : null;
            if (!dVar3.g()) {
                D9 = D9.i(dVar3);
            }
            return new C8.f.d(g(), p9, p10, new C8.d[]{D9, D12}, this.f517e);
        }

        protected C8.d D(C8.d dVar) {
            return dVar.a(dVar);
        }

        @Override // C8.f
        public C8.f a(C8.f fVar) {
            char c9;
            char c10;
            C8.d j9;
            C8.d i9;
            C8.d dVar;
            C8.d dVar2;
            C8.d[] dVarArr;
            if (o()) {
                return fVar;
            }
            if (fVar.o()) {
                return this;
            }
            if (this == fVar) {
                return w();
            }
            C8.c g9 = g();
            int n9 = g9.n();
            C8.d dVar3 = this.f514b;
            C8.d dVar4 = this.f515c;
            C8.d dVar5 = fVar.f514b;
            C8.d dVar6 = fVar.f515c;
            if (n9 == 0) {
                C8.d p9 = dVar5.p(dVar3);
                C8.d p10 = dVar6.p(dVar4);
                if (p9.h()) {
                    return p10.h() ? w() : g9.q();
                }
                C8.d d9 = p10.d(p9);
                C8.d p11 = d9.n().p(dVar3).p(dVar5);
                return new C8.f.d(g9, p11, d9.i(dVar3.p(p11)).p(dVar4), this.f517e);
            }
            if (n9 == 1) {
                C8.d dVar7 = this.f516d[0];
                C8.d dVar8 = fVar.f516d[0];
                boolean g10 = dVar7.g();
                boolean g11 = dVar8.g();
                if (!g10) {
                    dVar6 = dVar6.i(dVar7);
                }
                if (!g11) {
                    dVar4 = dVar4.i(dVar8);
                }
                C8.d p12 = dVar6.p(dVar4);
                if (!g10) {
                    dVar5 = dVar5.i(dVar7);
                }
                if (!g11) {
                    dVar3 = dVar3.i(dVar8);
                }
                C8.d p13 = dVar5.p(dVar3);
                if (p13.h()) {
                    return p12.h() ? w() : g9.q();
                }
                if (g10) {
                    dVar7 = dVar8;
                } else if (!g11) {
                    dVar7 = dVar7.i(dVar8);
                }
                C8.d n10 = p13.n();
                C8.d i10 = n10.i(p13);
                C8.d i11 = n10.i(dVar3);
                C8.d p14 = p12.n().i(dVar7).p(i10).p(D(i11));
                return new C8.f.d(g9, p13.i(p14), i11.p(p14).j(p12, dVar4, i10), new C8.d[]{i10.i(dVar7)}, this.f517e);
            }
            if (n9 != 2 && n9 != 4) {
                throw new java.lang.IllegalStateException("unsupported coordinate system");
            }
            C8.d dVar9 = this.f516d[0];
            C8.d dVar10 = fVar.f516d[0];
            boolean g12 = dVar9.g();
            if (g12 || !dVar9.equals(dVar10)) {
                if (!g12) {
                    C8.d n11 = dVar9.n();
                    dVar5 = n11.i(dVar5);
                    dVar6 = n11.i(dVar9).i(dVar6);
                }
                boolean g13 = dVar10.g();
                if (g13) {
                    c9 = 0;
                } else {
                    c9 = 0;
                    C8.d n12 = dVar10.n();
                    dVar3 = n12.i(dVar3);
                    dVar4 = n12.i(dVar10).i(dVar4);
                }
                C8.d p15 = dVar3.p(dVar5);
                C8.d p16 = dVar4.p(dVar6);
                if (p15.h()) {
                    return p16.h() ? w() : g9.q();
                }
                C8.d n13 = p15.n();
                C8.d i12 = n13.i(p15);
                C8.d i13 = n13.i(dVar3);
                c10 = 1;
                C8.d p17 = p16.n().a(i12).p(D(i13));
                j9 = i13.p(p17).j(p16, i12, dVar4);
                C8.d i14 = !g12 ? p15.i(dVar9) : p15;
                i9 = !g13 ? i14.i(dVar10) : i14;
                dVar = p17;
                dVar2 = i9 == p15 ? n13 : null;
            } else {
                C8.d p18 = dVar3.p(dVar5);
                C8.d p19 = dVar4.p(dVar6);
                if (p18.h()) {
                    return p19.h() ? w() : g9.q();
                }
                C8.d n14 = p18.n();
                C8.d i15 = dVar3.i(n14);
                C8.d i16 = dVar5.i(n14);
                C8.d i17 = i15.p(i16).i(dVar4);
                dVar = p19.n().p(i15).p(i16);
                j9 = i15.p(dVar).i(p19).p(i17);
                i9 = p18.i(dVar9);
                dVar2 = null;
                c9 = 0;
                c10 = 1;
            }
            if (n9 == 4) {
                C8.d x9 = x(i9, dVar2);
                dVarArr = new C8.d[2];
                dVarArr[c9] = i9;
                dVarArr[c10] = x9;
            } else {
                dVarArr = new C8.d[1];
                dVarArr[c9] = i9;
            }
            return new C8.f.d(g9, dVar, j9, dVarArr, this.f517e);
        }

        @Override // C8.f
        public C8.d n(int i9) {
            return (i9 == 1 && 4 == h()) ? A() : super.n(i9);
        }

        @Override // C8.f
        public C8.f r() {
            if (o()) {
                return this;
            }
            C8.c g9 = g();
            return g9.n() != 0 ? new C8.f.d(g9, this.f514b, this.f515c.l(), this.f516d, this.f517e) : new C8.f.d(g9, this.f514b, this.f515c.l(), this.f517e);
        }

        @Override // C8.f
        public C8.f w() {
            C8.d dVar;
            C8.d z9;
            if (o()) {
                return this;
            }
            C8.c g9 = g();
            C8.d dVar2 = this.f515c;
            if (dVar2.h()) {
                return g9.q();
            }
            int n9 = g9.n();
            C8.d dVar3 = this.f514b;
            if (n9 == 0) {
                C8.d d9 = B(dVar3.n()).a(g().k()).d(D(dVar2));
                C8.d p9 = d9.n().p(D(dVar3));
                return new C8.f.d(g9, p9, d9.i(dVar3.p(p9)).p(dVar2), this.f517e);
            }
            if (n9 == 1) {
                C8.d dVar4 = this.f516d[0];
                boolean g10 = dVar4.g();
                C8.d k9 = g9.k();
                if (!k9.h() && !g10) {
                    k9 = k9.i(dVar4.n());
                }
                C8.d a9 = k9.a(B(dVar3.n()));
                C8.d i9 = g10 ? dVar2 : dVar2.i(dVar4);
                C8.d n10 = g10 ? dVar2.n() : i9.i(dVar2);
                C8.d z10 = z(dVar3.i(n10));
                C8.d p10 = a9.n().p(D(z10));
                C8.d D9 = D(i9);
                C8.d i10 = p10.i(D9);
                C8.d D10 = D(n10);
                return new C8.f.d(g9, i10, z10.p(p10).i(a9).p(D(D10.n())), new C8.d[]{D(g10 ? D(D10) : D9.n()).i(i9)}, this.f517e);
            }
            if (n9 != 2) {
                if (n9 == 4) {
                    return C(true);
                }
                throw new java.lang.IllegalStateException("unsupported coordinate system");
            }
            C8.d dVar5 = this.f516d[0];
            boolean g11 = dVar5.g();
            C8.d n11 = dVar2.n();
            C8.d n12 = n11.n();
            C8.d k10 = g9.k();
            C8.d l9 = k10.l();
            if (l9.r().equals(java.math.BigInteger.valueOf(3L))) {
                C8.d n13 = g11 ? dVar5 : dVar5.n();
                dVar = B(dVar3.a(n13).i(dVar3.p(n13)));
                z9 = z(n11.i(dVar3));
            } else {
                C8.d B9 = B(dVar3.n());
                if (g11) {
                    dVar = B9.a(k10);
                } else if (k10.h()) {
                    dVar = B9;
                } else {
                    C8.d n14 = dVar5.n().n();
                    dVar = l9.c() < k10.c() ? B9.p(n14.i(l9)) : B9.a(n14.i(k10));
                }
                z9 = z(dVar3.i(n11));
            }
            C8.d p11 = dVar.n().p(D(z9));
            C8.d p12 = z9.p(p11).i(dVar).p(y(n12));
            C8.d D11 = D(dVar2);
            if (!g11) {
                D11 = D11.i(dVar5);
            }
            return new C8.f.d(g9, p11, p12, new C8.d[]{D11}, this.f517e);
        }

        protected C8.d x(C8.d dVar, C8.d dVar2) {
            C8.d k9 = g().k();
            if (k9.h() || dVar.g()) {
                return k9;
            }
            if (dVar2 == null) {
                dVar2 = dVar.n();
            }
            C8.d n9 = dVar2.n();
            C8.d l9 = k9.l();
            return l9.c() < k9.c() ? n9.i(l9).l() : n9.i(k9);
        }

        protected C8.d y(C8.d dVar) {
            return z(D(dVar));
        }

        protected C8.d z(C8.d dVar) {
            return D(D(dVar));
        }

        public d(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
            super(cVar, dVar, dVar2);
            if ((dVar == null) != (dVar2 == null)) {
                throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
            }
            this.f517e = z9;
        }

        d(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
            super(cVar, dVar, dVar2, dVarArr);
            this.f517e = z9;
        }
    }

    protected f(C8.c cVar, C8.d dVar, C8.d dVar2) {
        this(cVar, dVar, dVar2, i(cVar));
    }

    protected static C8.d[] i(C8.c cVar) {
        int n9 = cVar == null ? 0 : cVar.n();
        if (n9 == 0 || n9 == 5) {
            return f512g;
        }
        C8.d j9 = cVar.j(C8.b.f481b);
        if (n9 != 1 && n9 != 2) {
            if (n9 == 3) {
                return new C8.d[]{j9, j9, j9};
            }
            if (n9 == 4) {
                return new C8.d[]{j9, cVar.k()};
            }
            if (n9 != 6) {
                throw new java.lang.IllegalArgumentException("unknown coordinate system");
            }
        }
        return new C8.d[]{j9};
    }

    public abstract C8.f a(C8.f fVar);

    protected void b() {
        if (!p()) {
            throw new java.lang.IllegalStateException("point not in normal form");
        }
    }

    protected C8.f c(C8.d dVar, C8.d dVar2) {
        return g().f(j().i(dVar), k().i(dVar2), this.f517e);
    }

    public boolean d(C8.f fVar) {
        C8.f fVar2;
        if (fVar == null) {
            return false;
        }
        C8.c g9 = g();
        C8.c g10 = fVar.g();
        boolean z9 = g9 == null;
        boolean z10 = g10 == null;
        boolean o9 = o();
        boolean o10 = fVar.o();
        if (o9 || o10) {
            return o9 && o10 && (z9 || z10 || g9.i(g10));
        }
        if (!z9 || !z10) {
            if (!z9) {
                if (z10) {
                    fVar2 = s();
                } else {
                    if (!g9.i(g10)) {
                        return false;
                    }
                    C8.f[] fVarArr = {this, g9.s(fVar)};
                    g9.t(fVarArr);
                    fVar2 = fVarArr[0];
                    fVar = fVarArr[1];
                }
                return !fVar2.l().equals(fVar.l()) && fVar2.m().equals(fVar.m());
            }
            fVar = fVar.s();
        }
        fVar2 = this;
        if (fVar2.l().equals(fVar.l())) {
        }
    }

    public C8.d e() {
        b();
        return l();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8.f) {
            return d((C8.f) obj);
        }
        return false;
    }

    public C8.d f() {
        b();
        return m();
    }

    public C8.c g() {
        return this.f513a;
    }

    protected int h() {
        C8.c cVar = this.f513a;
        if (cVar == null) {
            return 0;
        }
        return cVar.n();
    }

    public int hashCode() {
        C8.c g9 = g();
        int i9 = g9 == null ? 0 : ~g9.hashCode();
        if (o()) {
            return i9;
        }
        C8.f s9 = s();
        return (i9 ^ (s9.l().hashCode() * 17)) ^ (s9.m().hashCode() * 257);
    }

    public final C8.d j() {
        return this.f514b;
    }

    public final C8.d k() {
        return this.f515c;
    }

    public C8.d l() {
        return this.f514b;
    }

    public C8.d m() {
        return this.f515c;
    }

    public C8.d n(int i9) {
        if (i9 < 0) {
            return null;
        }
        C8.d[] dVarArr = this.f516d;
        if (i9 >= dVarArr.length) {
            return null;
        }
        return dVarArr[i9];
    }

    public boolean o() {
        if (this.f514b == null || this.f515c == null) {
            return true;
        }
        C8.d[] dVarArr = this.f516d;
        return dVarArr.length > 0 && dVarArr[0].h();
    }

    public boolean p() {
        int h9 = h();
        return h9 == 0 || h9 == 5 || o() || this.f516d[0].g();
    }

    public boolean q() {
        return o() || g() == null || (v() && u());
    }

    public abstract C8.f r();

    public C8.f s() {
        int h9;
        if (!o() && (h9 = h()) != 0 && h9 != 5) {
            C8.d n9 = n(0);
            if (!n9.g()) {
                return t(n9.f());
            }
        }
        return this;
    }

    C8.f t(C8.d dVar) {
        int h9 = h();
        if (h9 != 1) {
            if (h9 == 2 || h9 == 3 || h9 == 4) {
                C8.d n9 = dVar.n();
                return c(n9, n9.i(dVar));
            }
            if (h9 != 6) {
                throw new java.lang.IllegalStateException("not a projective coordinate system");
            }
        }
        return c(dVar, dVar);
    }

    public java.lang.String toString() {
        if (o()) {
            return "INF";
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(j());
        stringBuffer.append(',');
        stringBuffer.append(k());
        for (int i9 = 0; i9 < this.f516d.length; i9++) {
            stringBuffer.append(',');
            stringBuffer.append(this.f516d[i9]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    protected boolean u() {
        java.math.BigInteger m9 = this.f513a.m();
        return m9 == null || m9.equals(C8.b.f481b) || !C8.a.f(this, m9).o();
    }

    protected abstract boolean v();

    public abstract C8.f w();

    protected f(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr) {
        this.f518f = null;
        this.f513a = cVar;
        this.f514b = dVar;
        this.f515c = dVar2;
        this.f516d = dVarArr;
    }
}
