package androidx.fragment.app;

/* renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractActivityC0842h extends g.AbstractActivityC1982j implements androidx.core.app.AbstractC0809b.e, androidx.core.app.AbstractC0809b.f {

    /* renamed from: b1, reason: collision with root package name */
    boolean f10142b1;

    /* renamed from: c1, reason: collision with root package name */
    boolean f10143c1;

    /* renamed from: Z0, reason: collision with root package name */
    final androidx.fragment.app.k f10140Z0 = androidx.fragment.app.k.b(new androidx.fragment.app.AbstractActivityC0842h.a());

    /* renamed from: a1, reason: collision with root package name */
    final androidx.lifecycle.C0861t f10141a1 = new androidx.lifecycle.C0861t(this);

    /* renamed from: d1, reason: collision with root package name */
    boolean f10144d1 = true;

    /* renamed from: androidx.fragment.app.h$a */
    class a extends androidx.fragment.app.m implements F0.f, W.InterfaceC0703w, androidx.core.app.v, androidx.core.app.w, androidx.core.content.e, androidx.core.content.f, androidx.fragment.app.w, androidx.lifecycle.b0, g.InterfaceC1969A, i.d {
        public a() {
            super(androidx.fragment.app.AbstractActivityC0842h.this);
        }

        public void A() {
            androidx.fragment.app.AbstractActivityC0842h.this.V();
        }

        @Override // androidx.fragment.app.m
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.AbstractActivityC0842h t() {
            return androidx.fragment.app.AbstractActivityC0842h.this;
        }

        @Override // androidx.fragment.app.w
        public void a(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
            androidx.fragment.app.AbstractActivityC0842h.this.l0(fragment);
        }

        @Override // g.InterfaceC1969A
        public g.y b() {
            return androidx.fragment.app.AbstractActivityC0842h.this.b();
        }

        @Override // androidx.core.app.v
        public void d(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.d(aVar);
        }

        @Override // androidx.fragment.app.j
        public android.view.View e(int i9) {
            return androidx.fragment.app.AbstractActivityC0842h.this.findViewById(i9);
        }

        @Override // androidx.fragment.app.j
        public boolean f() {
            android.view.Window window = androidx.fragment.app.AbstractActivityC0842h.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.lifecycle.r
        public androidx.lifecycle.AbstractC0853k getLifecycle() {
            return androidx.fragment.app.AbstractActivityC0842h.this.f10141a1;
        }

        @Override // i.d
        public i.AbstractC2096c h() {
            return androidx.fragment.app.AbstractActivityC0842h.this.h();
        }

        @Override // androidx.core.app.v
        public void i(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.i(aVar);
        }

        @Override // androidx.core.content.e
        public void k(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.k(aVar);
        }

        @Override // W.InterfaceC0703w
        public void l(W.InterfaceC0708z interfaceC0708z) {
            androidx.fragment.app.AbstractActivityC0842h.this.l(interfaceC0708z);
        }

        @Override // androidx.lifecycle.b0
        public androidx.lifecycle.a0 m() {
            return androidx.fragment.app.AbstractActivityC0842h.this.m();
        }

        @Override // androidx.core.content.f
        public void n(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.n(aVar);
        }

        @Override // androidx.core.content.f
        public void o(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.o(aVar);
        }

        @Override // androidx.core.app.w
        public void q(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.q(aVar);
        }

        @Override // F0.f
        public F0.d r() {
            return androidx.fragment.app.AbstractActivityC0842h.this.r();
        }

        @Override // androidx.fragment.app.m
        public void s(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
            androidx.fragment.app.AbstractActivityC0842h.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.core.content.e
        public void u(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.u(aVar);
        }

        @Override // androidx.core.app.w
        public void v(V.a aVar) {
            androidx.fragment.app.AbstractActivityC0842h.this.v(aVar);
        }

        @Override // W.InterfaceC0703w
        public void w(W.InterfaceC0708z interfaceC0708z) {
            androidx.fragment.app.AbstractActivityC0842h.this.w(interfaceC0708z);
        }

        @Override // androidx.fragment.app.m
        public android.view.LayoutInflater x() {
            return androidx.fragment.app.AbstractActivityC0842h.this.getLayoutInflater().cloneInContext(androidx.fragment.app.AbstractActivityC0842h.this);
        }

        @Override // androidx.fragment.app.m
        public void z() {
            A();
        }
    }

    public AbstractActivityC0842h() {
        i0();
    }

    public static /* synthetic */ android.os.Bundle d0(androidx.fragment.app.AbstractActivityC0842h abstractActivityC0842h) {
        abstractActivityC0842h.j0();
        abstractActivityC0842h.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
        return new android.os.Bundle();
    }

    private void i0() {
        r().h("android:support:lifecycle", new F0.d.c() { // from class: androidx.fragment.app.d
            @Override // F0.d.c
            public final android.os.Bundle a() {
                return androidx.fragment.app.AbstractActivityC0842h.d0(androidx.fragment.app.AbstractActivityC0842h.this);
            }
        });
        k(new V.a() { // from class: androidx.fragment.app.e
            @Override // V.a
            public final void accept(java.lang.Object obj) {
                androidx.fragment.app.AbstractActivityC0842h.this.f10140Z0.m();
            }
        });
        Q(new V.a() { // from class: androidx.fragment.app.f
            @Override // V.a
            public final void accept(java.lang.Object obj) {
                androidx.fragment.app.AbstractActivityC0842h.this.f10140Z0.m();
            }
        });
        P(new h.InterfaceC2012b() { // from class: androidx.fragment.app.g
            @Override // h.InterfaceC2012b
            public final void a(android.content.Context context) {
                androidx.fragment.app.AbstractActivityC0842h.this.f10140Z0.a(null);
            }
        });
    }

    private static boolean k0(androidx.fragment.app.FragmentManager fragmentManager, androidx.lifecycle.AbstractC0853k.b bVar) {
        boolean z9 = false;
        for (androidx.fragment.app.Fragment fragment : fragmentManager.r0()) {
            if (fragment != null) {
                if (fragment.C() != null) {
                    z9 |= k0(fragment.t(), bVar);
                }
                androidx.fragment.app.D d9 = fragment.f9935x1;
                if (d9 != null && d9.getLifecycle().b().b(androidx.lifecycle.AbstractC0853k.b.STARTED)) {
                    fragment.f9935x1.i(bVar);
                    z9 = true;
                }
                if (fragment.f9933w1.b().b(androidx.lifecycle.AbstractC0853k.b.STARTED)) {
                    fragment.f9933w1.n(bVar);
                    z9 = true;
                }
            }
        }
        return z9;
    }

    @Override // androidx.core.app.AbstractC0809b.f
    public final void a(int i9) {
    }

    @Override // android.app.Activity
    public void dump(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (x(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)));
            printWriter.println(" State:");
            java.lang.String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f10142b1);
            printWriter.print(" mResumed=");
            printWriter.print(this.f10143c1);
            printWriter.print(" mStopped=");
            printWriter.print(this.f10144d1);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f10140Z0.l().V(str, fileDescriptor, printWriter, strArr);
        }
    }

    final android.view.View f0(android.view.View view, java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        return this.f10140Z0.n(view, str, context, attributeSet);
    }

    public androidx.fragment.app.FragmentManager g0() {
        return this.f10140Z0.l();
    }

    public androidx.loader.app.a h0() {
        return androidx.loader.app.a.b(this);
    }

    void j0() {
        while (k0(g0(), androidx.lifecycle.AbstractC0853k.b.CREATED)) {
        }
    }

    public void l0(androidx.fragment.app.Fragment fragment) {
    }

    protected void m0() {
        this.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_RESUME);
        this.f10140Z0.h();
    }

    @Override // g.AbstractActivityC1982j, android.app.Activity
    protected void onActivityResult(int i9, int i10, android.content.Intent intent) {
        this.f10140Z0.m();
        super.onActivityResult(i9, i10, intent);
    }

    @Override // g.AbstractActivityC1982j, androidx.core.app.g, android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        this.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
        this.f10140Z0.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public android.view.View onCreateView(android.view.View view, java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        android.view.View f02 = f0(view, str, context, attributeSet);
        return f02 == null ? super.onCreateView(view, str, context, attributeSet) : f02;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f10140Z0.f();
        this.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_DESTROY);
    }

    @Override // g.AbstractActivityC1982j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, android.view.MenuItem menuItem) {
        if (super.onMenuItemSelected(i9, menuItem)) {
            return true;
        }
        if (i9 == 6) {
            return this.f10140Z0.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f10143c1 = false;
        this.f10140Z0.g();
        this.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m0();
    }

    @Override // g.AbstractActivityC1982j, android.app.Activity, androidx.core.app.AbstractC0809b.e
    public void onRequestPermissionsResult(int i9, java.lang.String[] strArr, int[] iArr) {
        this.f10140Z0.m();
        super.onRequestPermissionsResult(i9, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f10140Z0.m();
        super.onResume();
        this.f10143c1 = true;
        this.f10140Z0.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f10140Z0.m();
        super.onStart();
        this.f10144d1 = false;
        if (!this.f10142b1) {
            this.f10142b1 = true;
            this.f10140Z0.c();
        }
        this.f10140Z0.k();
        this.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_START);
        this.f10140Z0.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f10140Z0.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f10144d1 = true;
        j0();
        this.f10140Z0.j();
        this.f10141a1.i(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public android.view.View onCreateView(java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        android.view.View f02 = f0(null, str, context, attributeSet);
        return f02 == null ? super.onCreateView(str, context, attributeSet) : f02;
    }
}
