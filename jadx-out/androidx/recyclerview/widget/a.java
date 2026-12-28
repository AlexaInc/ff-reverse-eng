package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class a implements androidx.recyclerview.widget.h.a {

    /* renamed from: a, reason: collision with root package name */
    private V.d f10985a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.ArrayList f10986b;

    /* renamed from: c, reason: collision with root package name */
    final java.util.ArrayList f10987c;

    /* renamed from: d, reason: collision with root package name */
    final androidx.recyclerview.widget.a.InterfaceC0178a f10988d;

    /* renamed from: e, reason: collision with root package name */
    java.lang.Runnable f10989e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f10990f;

    /* renamed from: g, reason: collision with root package name */
    final androidx.recyclerview.widget.h f10991g;

    /* renamed from: h, reason: collision with root package name */
    private int f10992h;

    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0178a {
        void a(int i9, int i10);

        void b(androidx.recyclerview.widget.a.b bVar);

        void c(int i9, int i10, java.lang.Object obj);

        void d(androidx.recyclerview.widget.a.b bVar);

        androidx.recyclerview.widget.RecyclerView.B e(int i9);

        void f(int i9, int i10);

        void g(int i9, int i10);

        void h(int i9, int i10);
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        int f10993a;

        /* renamed from: b, reason: collision with root package name */
        int f10994b;

        /* renamed from: c, reason: collision with root package name */
        java.lang.Object f10995c;

        /* renamed from: d, reason: collision with root package name */
        int f10996d;

        b(int i9, int i10, int i11, java.lang.Object obj) {
            this.f10993a = i9;
            this.f10994b = i10;
            this.f10996d = i11;
            this.f10995c = obj;
        }

        java.lang.String a() {
            int i9 = this.f10993a;
            return i9 != 1 ? i9 != 2 ? i9 != 4 ? i9 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) obj;
            int i9 = this.f10993a;
            if (i9 != bVar.f10993a) {
                return false;
            }
            if (i9 == 8 && java.lang.Math.abs(this.f10996d - this.f10994b) == 1 && this.f10996d == bVar.f10994b && this.f10994b == bVar.f10996d) {
                return true;
            }
            if (this.f10996d != bVar.f10996d || this.f10994b != bVar.f10994b) {
                return false;
            }
            java.lang.Object obj2 = this.f10995c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f10995c)) {
                    return false;
                }
            } else if (bVar.f10995c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f10993a * 31) + this.f10994b) * 31) + this.f10996d;
        }

        public java.lang.String toString() {
            return java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + "[" + a() + ",s:" + this.f10994b + "c:" + this.f10996d + ",p:" + this.f10995c + "]";
        }
    }

    a(androidx.recyclerview.widget.a.InterfaceC0178a interfaceC0178a) {
        this(interfaceC0178a, false);
    }

    private void c(androidx.recyclerview.widget.a.b bVar) {
        r(bVar);
    }

    private void d(androidx.recyclerview.widget.a.b bVar) {
        r(bVar);
    }

    private void f(androidx.recyclerview.widget.a.b bVar) {
        boolean z9;
        char c9;
        int i9 = bVar.f10994b;
        int i10 = bVar.f10996d + i9;
        char c10 = 65535;
        int i11 = i9;
        int i12 = 0;
        while (i11 < i10) {
            if (this.f10988d.e(i11) != null || h(i11)) {
                if (c10 == 0) {
                    k(b(2, i9, i12, null));
                    z9 = true;
                } else {
                    z9 = false;
                }
                c9 = 1;
            } else {
                if (c10 == 1) {
                    r(b(2, i9, i12, null));
                    z9 = true;
                } else {
                    z9 = false;
                }
                c9 = 0;
            }
            if (z9) {
                i11 -= i12;
                i10 -= i12;
                i12 = 1;
            } else {
                i12++;
            }
            i11++;
            c10 = c9;
        }
        if (i12 != bVar.f10996d) {
            a(bVar);
            bVar = b(2, i9, i12, null);
        }
        if (c10 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private void g(androidx.recyclerview.widget.a.b bVar) {
        int i9 = bVar.f10994b;
        int i10 = bVar.f10996d + i9;
        int i11 = i9;
        char c9 = 65535;
        int i12 = 0;
        while (i9 < i10) {
            if (this.f10988d.e(i9) != null || h(i9)) {
                if (c9 == 0) {
                    k(b(4, i11, i12, bVar.f10995c));
                    i11 = i9;
                    i12 = 0;
                }
                c9 = 1;
            } else {
                if (c9 == 1) {
                    r(b(4, i11, i12, bVar.f10995c));
                    i11 = i9;
                    i12 = 0;
                }
                c9 = 0;
            }
            i12++;
            i9++;
        }
        if (i12 != bVar.f10996d) {
            java.lang.Object obj = bVar.f10995c;
            a(bVar);
            bVar = b(4, i11, i12, obj);
        }
        if (c9 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private boolean h(int i9) {
        int size = this.f10987c.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10987c.get(i10);
            int i11 = bVar.f10993a;
            if (i11 == 8) {
                if (n(bVar.f10996d, i10 + 1) == i9) {
                    return true;
                }
            } else if (i11 == 1) {
                int i12 = bVar.f10994b;
                int i13 = bVar.f10996d + i12;
                while (i12 < i13) {
                    if (n(i12, i10 + 1) == i9) {
                        return true;
                    }
                    i12++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(androidx.recyclerview.widget.a.b bVar) {
        int i9;
        int i10 = bVar.f10993a;
        if (i10 == 1 || i10 == 8) {
            throw new java.lang.IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int v9 = v(bVar.f10994b, i10);
        int i11 = bVar.f10994b;
        int i12 = bVar.f10993a;
        if (i12 == 2) {
            i9 = 0;
        } else {
            if (i12 != 4) {
                throw new java.lang.IllegalArgumentException("op should be remove or update." + bVar);
            }
            i9 = 1;
        }
        int i13 = 1;
        for (int i14 = 1; i14 < bVar.f10996d; i14++) {
            int v10 = v(bVar.f10994b + (i9 * i14), bVar.f10993a);
            int i15 = bVar.f10993a;
            if (i15 == 2 ? v10 != v9 : !(i15 == 4 && v10 == v9 + 1)) {
                androidx.recyclerview.widget.a.b b9 = b(i15, v9, i13, bVar.f10995c);
                l(b9, i11);
                a(b9);
                if (bVar.f10993a == 4) {
                    i11 += i13;
                }
                v9 = v10;
                i13 = 1;
            } else {
                i13++;
            }
        }
        java.lang.Object obj = bVar.f10995c;
        a(bVar);
        if (i13 > 0) {
            androidx.recyclerview.widget.a.b b10 = b(bVar.f10993a, v9, i13, obj);
            l(b10, i11);
            a(b10);
        }
    }

    private void r(androidx.recyclerview.widget.a.b bVar) {
        this.f10987c.add(bVar);
        int i9 = bVar.f10993a;
        if (i9 == 1) {
            this.f10988d.g(bVar.f10994b, bVar.f10996d);
            return;
        }
        if (i9 == 2) {
            this.f10988d.f(bVar.f10994b, bVar.f10996d);
            return;
        }
        if (i9 == 4) {
            this.f10988d.c(bVar.f10994b, bVar.f10996d, bVar.f10995c);
        } else {
            if (i9 == 8) {
                this.f10988d.a(bVar.f10994b, bVar.f10996d);
                return;
            }
            throw new java.lang.IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int v(int i9, int i10) {
        int i11;
        int i12;
        for (int size = this.f10987c.size() - 1; size >= 0; size--) {
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10987c.get(size);
            int i13 = bVar.f10993a;
            if (i13 == 8) {
                int i14 = bVar.f10994b;
                int i15 = bVar.f10996d;
                if (i14 < i15) {
                    i12 = i14;
                    i11 = i15;
                } else {
                    i11 = i14;
                    i12 = i15;
                }
                if (i9 < i12 || i9 > i11) {
                    if (i9 < i14) {
                        if (i10 == 1) {
                            bVar.f10994b = i14 + 1;
                            bVar.f10996d = i15 + 1;
                        } else if (i10 == 2) {
                            bVar.f10994b = i14 - 1;
                            bVar.f10996d = i15 - 1;
                        }
                    }
                } else if (i12 == i14) {
                    if (i10 == 1) {
                        bVar.f10996d = i15 + 1;
                    } else if (i10 == 2) {
                        bVar.f10996d = i15 - 1;
                    }
                    i9++;
                } else {
                    if (i10 == 1) {
                        bVar.f10994b = i14 + 1;
                    } else if (i10 == 2) {
                        bVar.f10994b = i14 - 1;
                    }
                    i9--;
                }
            } else {
                int i16 = bVar.f10994b;
                if (i16 <= i9) {
                    if (i13 == 1) {
                        i9 -= bVar.f10996d;
                    } else if (i13 == 2) {
                        i9 += bVar.f10996d;
                    }
                } else if (i10 == 1) {
                    bVar.f10994b = i16 + 1;
                } else if (i10 == 2) {
                    bVar.f10994b = i16 - 1;
                }
            }
        }
        for (int size2 = this.f10987c.size() - 1; size2 >= 0; size2--) {
            androidx.recyclerview.widget.a.b bVar2 = (androidx.recyclerview.widget.a.b) this.f10987c.get(size2);
            if (bVar2.f10993a == 8) {
                int i17 = bVar2.f10996d;
                if (i17 == bVar2.f10994b || i17 < 0) {
                    this.f10987c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f10996d <= 0) {
                this.f10987c.remove(size2);
                a(bVar2);
            }
        }
        return i9;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(androidx.recyclerview.widget.a.b bVar) {
        if (this.f10990f) {
            return;
        }
        bVar.f10995c = null;
        this.f10985a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public androidx.recyclerview.widget.a.b b(int i9, int i10, int i11, java.lang.Object obj) {
        androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10985a.b();
        if (bVar == null) {
            return new androidx.recyclerview.widget.a.b(i9, i10, i11, obj);
        }
        bVar.f10993a = i9;
        bVar.f10994b = i10;
        bVar.f10996d = i11;
        bVar.f10995c = obj;
        return bVar;
    }

    public int e(int i9) {
        int size = this.f10986b.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10986b.get(i10);
            int i11 = bVar.f10993a;
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = bVar.f10994b;
                    if (i12 <= i9) {
                        int i13 = bVar.f10996d;
                        if (i12 + i13 > i9) {
                            return -1;
                        }
                        i9 -= i13;
                    } else {
                        continue;
                    }
                } else if (i11 == 8) {
                    int i14 = bVar.f10994b;
                    if (i14 == i9) {
                        i9 = bVar.f10996d;
                    } else {
                        if (i14 < i9) {
                            i9--;
                        }
                        if (bVar.f10996d <= i9) {
                            i9++;
                        }
                    }
                }
            } else if (bVar.f10994b <= i9) {
                i9 += bVar.f10996d;
            }
        }
        return i9;
    }

    void i() {
        int size = this.f10987c.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.f10988d.d((androidx.recyclerview.widget.a.b) this.f10987c.get(i9));
        }
        t(this.f10987c);
        this.f10992h = 0;
    }

    void j() {
        i();
        int size = this.f10986b.size();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10986b.get(i9);
            int i10 = bVar.f10993a;
            if (i10 == 1) {
                this.f10988d.d(bVar);
                this.f10988d.g(bVar.f10994b, bVar.f10996d);
            } else if (i10 == 2) {
                this.f10988d.d(bVar);
                this.f10988d.h(bVar.f10994b, bVar.f10996d);
            } else if (i10 == 4) {
                this.f10988d.d(bVar);
                this.f10988d.c(bVar.f10994b, bVar.f10996d, bVar.f10995c);
            } else if (i10 == 8) {
                this.f10988d.d(bVar);
                this.f10988d.a(bVar.f10994b, bVar.f10996d);
            }
            java.lang.Runnable runnable = this.f10989e;
            if (runnable != null) {
                runnable.run();
            }
        }
        t(this.f10986b);
        this.f10992h = 0;
    }

    void l(androidx.recyclerview.widget.a.b bVar, int i9) {
        this.f10988d.b(bVar);
        int i10 = bVar.f10993a;
        if (i10 == 2) {
            this.f10988d.h(i9, bVar.f10996d);
        } else {
            if (i10 != 4) {
                throw new java.lang.IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f10988d.c(i9, bVar.f10996d, bVar.f10995c);
        }
    }

    int m(int i9) {
        return n(i9, 0);
    }

    int n(int i9, int i10) {
        int size = this.f10987c.size();
        while (i10 < size) {
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10987c.get(i10);
            int i11 = bVar.f10993a;
            if (i11 == 8) {
                int i12 = bVar.f10994b;
                if (i12 == i9) {
                    i9 = bVar.f10996d;
                } else {
                    if (i12 < i9) {
                        i9--;
                    }
                    if (bVar.f10996d <= i9) {
                        i9++;
                    }
                }
            } else {
                int i13 = bVar.f10994b;
                if (i13 > i9) {
                    continue;
                } else if (i11 == 2) {
                    int i14 = bVar.f10996d;
                    if (i9 < i13 + i14) {
                        return -1;
                    }
                    i9 -= i14;
                } else if (i11 == 1) {
                    i9 += bVar.f10996d;
                }
            }
            i10++;
        }
        return i9;
    }

    boolean o(int i9) {
        return (i9 & this.f10992h) != 0;
    }

    boolean p() {
        return this.f10986b.size() > 0;
    }

    boolean q() {
        return (this.f10987c.isEmpty() || this.f10986b.isEmpty()) ? false : true;
    }

    void s() {
        this.f10991g.b(this.f10986b);
        int size = this.f10986b.size();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) this.f10986b.get(i9);
            int i10 = bVar.f10993a;
            if (i10 == 1) {
                c(bVar);
            } else if (i10 == 2) {
                f(bVar);
            } else if (i10 == 4) {
                g(bVar);
            } else if (i10 == 8) {
                d(bVar);
            }
            java.lang.Runnable runnable = this.f10989e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f10986b.clear();
    }

    void t(java.util.List list) {
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            a((androidx.recyclerview.widget.a.b) list.get(i9));
        }
        list.clear();
    }

    void u() {
        t(this.f10986b);
        t(this.f10987c);
        this.f10992h = 0;
    }

    a(androidx.recyclerview.widget.a.InterfaceC0178a interfaceC0178a, boolean z9) {
        this.f10985a = new V.e(30);
        this.f10986b = new java.util.ArrayList();
        this.f10987c = new java.util.ArrayList();
        this.f10992h = 0;
        this.f10988d = interfaceC0178a;
        this.f10990f = z9;
        this.f10991g = new androidx.recyclerview.widget.h(this);
    }
}
