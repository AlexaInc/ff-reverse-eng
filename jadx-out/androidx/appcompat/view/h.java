package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private android.view.animation.Interpolator f7381c;

    /* renamed from: d, reason: collision with root package name */
    W.InterfaceC0673g0 f7382d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7383e;

    /* renamed from: b, reason: collision with root package name */
    private long f7380b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final W.AbstractC0675h0 f7384f = new androidx.appcompat.view.h.a();

    /* renamed from: a, reason: collision with root package name */
    final java.util.ArrayList f7379a = new java.util.ArrayList();

    class a extends W.AbstractC0675h0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7385a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f7386b = 0;

        a() {
        }

        @Override // W.InterfaceC0673g0
        public void b(android.view.View view) {
            int i9 = this.f7386b + 1;
            this.f7386b = i9;
            if (i9 == androidx.appcompat.view.h.this.f7379a.size()) {
                W.InterfaceC0673g0 interfaceC0673g0 = androidx.appcompat.view.h.this.f7382d;
                if (interfaceC0673g0 != null) {
                    interfaceC0673g0.b(null);
                }
                d();
            }
        }

        @Override // W.AbstractC0675h0, W.InterfaceC0673g0
        public void c(android.view.View view) {
            if (this.f7385a) {
                return;
            }
            this.f7385a = true;
            W.InterfaceC0673g0 interfaceC0673g0 = androidx.appcompat.view.h.this.f7382d;
            if (interfaceC0673g0 != null) {
                interfaceC0673g0.c(null);
            }
        }

        void d() {
            this.f7386b = 0;
            this.f7385a = false;
            androidx.appcompat.view.h.this.b();
        }
    }

    public void a() {
        if (this.f7383e) {
            java.util.ArrayList arrayList = this.f7379a;
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                ((W.C0671f0) obj).c();
            }
            this.f7383e = false;
        }
    }

    void b() {
        this.f7383e = false;
    }

    public androidx.appcompat.view.h c(W.C0671f0 c0671f0) {
        if (!this.f7383e) {
            this.f7379a.add(c0671f0);
        }
        return this;
    }

    public androidx.appcompat.view.h d(W.C0671f0 c0671f0, W.C0671f0 c0671f02) {
        this.f7379a.add(c0671f0);
        c0671f02.i(c0671f0.d());
        this.f7379a.add(c0671f02);
        return this;
    }

    public androidx.appcompat.view.h e(long j9) {
        if (!this.f7383e) {
            this.f7380b = j9;
        }
        return this;
    }

    public androidx.appcompat.view.h f(android.view.animation.Interpolator interpolator) {
        if (!this.f7383e) {
            this.f7381c = interpolator;
        }
        return this;
    }

    public androidx.appcompat.view.h g(W.InterfaceC0673g0 interfaceC0673g0) {
        if (!this.f7383e) {
            this.f7382d = interfaceC0673g0;
        }
        return this;
    }

    public void h() {
        if (this.f7383e) {
            return;
        }
        java.util.ArrayList arrayList = this.f7379a;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            W.C0671f0 c0671f0 = (W.C0671f0) obj;
            long j9 = this.f7380b;
            if (j9 >= 0) {
                c0671f0.e(j9);
            }
            android.view.animation.Interpolator interpolator = this.f7381c;
            if (interpolator != null) {
                c0671f0.f(interpolator);
            }
            if (this.f7382d != null) {
                c0671f0.g(this.f7384f);
            }
            c0671f0.k();
        }
        this.f7383e = true;
    }
}
