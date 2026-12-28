package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class p {

    /* renamed from: a, reason: collision with root package name */
    final androidx.recyclerview.widget.p.b f11138a;

    /* renamed from: b, reason: collision with root package name */
    androidx.recyclerview.widget.p.a f11139b = new androidx.recyclerview.widget.p.a();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f11140a = 0;

        /* renamed from: b, reason: collision with root package name */
        int f11141b;

        /* renamed from: c, reason: collision with root package name */
        int f11142c;

        /* renamed from: d, reason: collision with root package name */
        int f11143d;

        /* renamed from: e, reason: collision with root package name */
        int f11144e;

        a() {
        }

        void a(int i9) {
            this.f11140a = i9 | this.f11140a;
        }

        boolean b() {
            int i9 = this.f11140a;
            if ((i9 & 7) != 0 && (i9 & c(this.f11143d, this.f11141b)) == 0) {
                return false;
            }
            int i10 = this.f11140a;
            if ((i10 & 112) != 0 && (i10 & (c(this.f11143d, this.f11142c) << 4)) == 0) {
                return false;
            }
            int i11 = this.f11140a;
            if ((i11 & 1792) != 0 && (i11 & (c(this.f11144e, this.f11141b) << 8)) == 0) {
                return false;
            }
            int i12 = this.f11140a;
            return (i12 & 28672) == 0 || (i12 & (c(this.f11144e, this.f11142c) << 12)) != 0;
        }

        int c(int i9, int i10) {
            if (i9 > i10) {
                return 1;
            }
            return i9 == i10 ? 2 : 4;
        }

        void d() {
            this.f11140a = 0;
        }

        void e(int i9, int i10, int i11, int i12) {
            this.f11141b = i9;
            this.f11142c = i10;
            this.f11143d = i11;
            this.f11144e = i12;
        }
    }

    interface b {
        android.view.View a(int i9);

        int b(android.view.View view);

        int c();

        int d();

        int e(android.view.View view);
    }

    p(androidx.recyclerview.widget.p.b bVar) {
        this.f11138a = bVar;
    }

    android.view.View a(int i9, int i10, int i11, int i12) {
        int c9 = this.f11138a.c();
        int d9 = this.f11138a.d();
        int i13 = i10 > i9 ? 1 : -1;
        android.view.View view = null;
        while (i9 != i10) {
            android.view.View a9 = this.f11138a.a(i9);
            this.f11139b.e(c9, d9, this.f11138a.b(a9), this.f11138a.e(a9));
            if (i11 != 0) {
                this.f11139b.d();
                this.f11139b.a(i11);
                if (this.f11139b.b()) {
                    return a9;
                }
            }
            if (i12 != 0) {
                this.f11139b.d();
                this.f11139b.a(i12);
                if (this.f11139b.b()) {
                    view = a9;
                }
            }
            i9 += i13;
        }
        return view;
    }

    boolean b(android.view.View view, int i9) {
        this.f11139b.e(this.f11138a.c(), this.f11138a.d(), this.f11138a.b(view), this.f11138a.e(view));
        if (i9 == 0) {
            return false;
        }
        this.f11139b.d();
        this.f11139b.a(i9);
        return this.f11139b.b();
    }
}
