package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    final androidx.recyclerview.widget.b.InterfaceC0179b f10997a;

    /* renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.b.a f10998b = new androidx.recyclerview.widget.b.a();

    /* renamed from: c, reason: collision with root package name */
    final java.util.List f10999c = new java.util.ArrayList();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f11000a = 0;

        /* renamed from: b, reason: collision with root package name */
        androidx.recyclerview.widget.b.a f11001b;

        a() {
        }

        private void c() {
            if (this.f11001b == null) {
                this.f11001b = new androidx.recyclerview.widget.b.a();
            }
        }

        void a(int i9) {
            if (i9 < 64) {
                this.f11000a &= ~(1 << i9);
                return;
            }
            androidx.recyclerview.widget.b.a aVar = this.f11001b;
            if (aVar != null) {
                aVar.a(i9 - 64);
            }
        }

        int b(int i9) {
            androidx.recyclerview.widget.b.a aVar = this.f11001b;
            return aVar == null ? i9 >= 64 ? java.lang.Long.bitCount(this.f11000a) : java.lang.Long.bitCount(this.f11000a & ((1 << i9) - 1)) : i9 < 64 ? java.lang.Long.bitCount(this.f11000a & ((1 << i9) - 1)) : aVar.b(i9 - 64) + java.lang.Long.bitCount(this.f11000a);
        }

        boolean d(int i9) {
            if (i9 < 64) {
                return (this.f11000a & (1 << i9)) != 0;
            }
            c();
            return this.f11001b.d(i9 - 64);
        }

        void e(int i9, boolean z9) {
            if (i9 >= 64) {
                c();
                this.f11001b.e(i9 - 64, z9);
                return;
            }
            long j9 = this.f11000a;
            boolean z10 = (Long.MIN_VALUE & j9) != 0;
            long j10 = (1 << i9) - 1;
            this.f11000a = ((j9 & (~j10)) << 1) | (j9 & j10);
            if (z9) {
                h(i9);
            } else {
                a(i9);
            }
            if (z10 || this.f11001b != null) {
                c();
                this.f11001b.e(0, z10);
            }
        }

        boolean f(int i9) {
            if (i9 >= 64) {
                c();
                return this.f11001b.f(i9 - 64);
            }
            long j9 = 1 << i9;
            long j10 = this.f11000a;
            boolean z9 = (j10 & j9) != 0;
            long j11 = j10 & (~j9);
            this.f11000a = j11;
            long j12 = j9 - 1;
            this.f11000a = (j11 & j12) | java.lang.Long.rotateRight((~j12) & j11, 1);
            androidx.recyclerview.widget.b.a aVar = this.f11001b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f11001b.f(0);
            }
            return z9;
        }

        void g() {
            this.f11000a = 0L;
            androidx.recyclerview.widget.b.a aVar = this.f11001b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i9) {
            if (i9 < 64) {
                this.f11000a |= 1 << i9;
            } else {
                c();
                this.f11001b.h(i9 - 64);
            }
        }

        public java.lang.String toString() {
            if (this.f11001b == null) {
                return java.lang.Long.toBinaryString(this.f11000a);
            }
            return this.f11001b.toString() + "xx" + java.lang.Long.toBinaryString(this.f11000a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0179b {
        android.view.View a(int i9);

        void b(android.view.View view);

        int c();

        void d();

        int e(android.view.View view);

        androidx.recyclerview.widget.RecyclerView.B f(android.view.View view);

        void g(int i9);

        void h(android.view.View view);

        void i(android.view.View view, int i9);

        void j(int i9);

        void k(android.view.View view, int i9, android.view.ViewGroup.LayoutParams layoutParams);
    }

    b(androidx.recyclerview.widget.b.InterfaceC0179b interfaceC0179b) {
        this.f10997a = interfaceC0179b;
    }

    private int h(int i9) {
        if (i9 < 0) {
            return -1;
        }
        int c9 = this.f10997a.c();
        int i10 = i9;
        while (i10 < c9) {
            int b9 = i9 - (i10 - this.f10998b.b(i10));
            if (b9 == 0) {
                while (this.f10998b.d(i10)) {
                    i10++;
                }
                return i10;
            }
            i10 += b9;
        }
        return -1;
    }

    private void l(android.view.View view) {
        this.f10999c.add(view);
        this.f10997a.b(view);
    }

    private boolean t(android.view.View view) {
        if (!this.f10999c.remove(view)) {
            return false;
        }
        this.f10997a.h(view);
        return true;
    }

    void a(android.view.View view, int i9, boolean z9) {
        int c9 = i9 < 0 ? this.f10997a.c() : h(i9);
        this.f10998b.e(c9, z9);
        if (z9) {
            l(view);
        }
        this.f10997a.i(view, c9);
    }

    void b(android.view.View view, boolean z9) {
        a(view, -1, z9);
    }

    void c(android.view.View view, int i9, android.view.ViewGroup.LayoutParams layoutParams, boolean z9) {
        int c9 = i9 < 0 ? this.f10997a.c() : h(i9);
        this.f10998b.e(c9, z9);
        if (z9) {
            l(view);
        }
        this.f10997a.k(view, c9, layoutParams);
    }

    void d(int i9) {
        int h9 = h(i9);
        this.f10998b.f(h9);
        this.f10997a.g(h9);
    }

    android.view.View e(int i9) {
        int size = this.f10999c.size();
        for (int i10 = 0; i10 < size; i10++) {
            android.view.View view = (android.view.View) this.f10999c.get(i10);
            androidx.recyclerview.widget.RecyclerView.B f9 = this.f10997a.f(view);
            if (f9.m() == i9 && !f9.t() && !f9.v()) {
                return view;
            }
        }
        return null;
    }

    android.view.View f(int i9) {
        return this.f10997a.a(h(i9));
    }

    int g() {
        return this.f10997a.c() - this.f10999c.size();
    }

    android.view.View i(int i9) {
        return this.f10997a.a(i9);
    }

    int j() {
        return this.f10997a.c();
    }

    void k(android.view.View view) {
        int e9 = this.f10997a.e(view);
        if (e9 >= 0) {
            this.f10998b.h(e9);
            l(view);
        } else {
            throw new java.lang.IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(android.view.View view) {
        int e9 = this.f10997a.e(view);
        if (e9 == -1 || this.f10998b.d(e9)) {
            return -1;
        }
        return e9 - this.f10998b.b(e9);
    }

    boolean n(android.view.View view) {
        return this.f10999c.contains(view);
    }

    void o() {
        this.f10998b.g();
        for (int size = this.f10999c.size() - 1; size >= 0; size--) {
            this.f10997a.h((android.view.View) this.f10999c.get(size));
            this.f10999c.remove(size);
        }
        this.f10997a.d();
    }

    void p(android.view.View view) {
        int e9 = this.f10997a.e(view);
        if (e9 < 0) {
            return;
        }
        if (this.f10998b.f(e9)) {
            t(view);
        }
        this.f10997a.j(e9);
    }

    void q(int i9) {
        int h9 = h(i9);
        android.view.View a9 = this.f10997a.a(h9);
        if (a9 == null) {
            return;
        }
        if (this.f10998b.f(h9)) {
            t(a9);
        }
        this.f10997a.j(h9);
    }

    boolean r(android.view.View view) {
        int e9 = this.f10997a.e(view);
        if (e9 == -1) {
            t(view);
            return true;
        }
        if (!this.f10998b.d(e9)) {
            return false;
        }
        this.f10998b.f(e9);
        t(view);
        this.f10997a.j(e9);
        return true;
    }

    void s(android.view.View view) {
        int e9 = this.f10997a.e(view);
        if (e9 < 0) {
            throw new java.lang.IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f10998b.d(e9)) {
            this.f10998b.a(e9);
            t(view);
        } else {
            throw new java.lang.RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public java.lang.String toString() {
        return this.f10998b.toString() + ", hidden list:" + this.f10999c.size();
    }
}
