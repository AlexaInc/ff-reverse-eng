package V1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final V1.b f5010a = new V1.b();

    public static final class a implements android.view.View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private W1.a f5011a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.ref.WeakReference f5012b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.ref.WeakReference f5013c;

        /* renamed from: d, reason: collision with root package name */
        private android.view.View.OnClickListener f5014d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f5015e;

        public a(W1.a mapping, android.view.View rootView, android.view.View hostView) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.f5011a = mapping;
            this.f5012b = new java.lang.ref.WeakReference(hostView);
            this.f5013c = new java.lang.ref.WeakReference(rootView);
            this.f5014d = W1.f.g(hostView);
            this.f5015e = true;
        }

        public final boolean a() {
            return this.f5015e;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            android.view.View.OnClickListener onClickListener = this.f5014d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            android.view.View view2 = (android.view.View) this.f5013c.get();
            android.view.View view3 = (android.view.View) this.f5012b.get();
            if (view2 == null || view3 == null) {
                return;
            }
            W1.a aVar = this.f5011a;
            kotlin.jvm.internal.Intrinsics.d(aVar, "null cannot be cast to non-null type com.facebook.appevents.codeless.internal.EventBinding");
            V1.b.d(aVar, view2, view3);
        }
    }

    /* renamed from: V1.b$b, reason: collision with other inner class name */
    public static final class C0110b implements android.widget.AdapterView.OnItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        private W1.a f5016a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.ref.WeakReference f5017b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.ref.WeakReference f5018c;

        /* renamed from: d, reason: collision with root package name */
        private android.widget.AdapterView.OnItemClickListener f5019d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f5020e;

        public C0110b(W1.a mapping, android.view.View rootView, android.widget.AdapterView hostView) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.f5016a = mapping;
            this.f5017b = new java.lang.ref.WeakReference(hostView);
            this.f5018c = new java.lang.ref.WeakReference(rootView);
            this.f5019d = hostView.getOnItemClickListener();
            this.f5020e = true;
        }

        public final boolean a() {
            return this.f5020e;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            android.widget.AdapterView.OnItemClickListener onItemClickListener = this.f5019d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i9, j9);
            }
            android.view.View view2 = (android.view.View) this.f5018c.get();
            android.widget.AdapterView adapterView2 = (android.widget.AdapterView) this.f5017b.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            V1.b.d(this.f5016a, view2, adapterView2);
        }
    }

    private b() {
    }

    public static final V1.b.a b(W1.a mapping, android.view.View rootView, android.view.View hostView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
        return new V1.b.a(mapping, rootView, hostView);
    }

    public static final V1.b.C0110b c(W1.a mapping, android.view.View rootView, android.widget.AdapterView hostView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
        return new V1.b.C0110b(mapping, rootView, hostView);
    }

    public static final void d(W1.a mapping, android.view.View rootView, android.view.View hostView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
        final java.lang.String b9 = mapping.b();
        final android.os.Bundle b10 = V1.g.f5033f.b(mapping, rootView, hostView);
        f5010a.f(b10);
        com.facebook.e.t().execute(new java.lang.Runnable() { // from class: V1.a
            @Override // java.lang.Runnable
            public final void run() {
                V1.b.e(b9, b10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(java.lang.String eventName, android.os.Bundle parameters) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eventName, "$eventName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "$parameters");
        S1.p.f4112b.h(com.facebook.e.l()).d(eventName, parameters);
    }

    public final void f(android.os.Bundle parameters) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "parameters");
        java.lang.String string = parameters.getString("_valueToSum");
        if (string != null) {
            parameters.putDouble("_valueToSum", a2.g.g(string));
        }
        parameters.putString("_is_fb_codeless", "1");
    }
}
