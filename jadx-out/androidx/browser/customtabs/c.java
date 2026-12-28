package androidx.browser.customtabs;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private final e.b f8283a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.ComponentName f8284b;

    /* renamed from: c, reason: collision with root package name */
    private final android.content.Context f8285c;

    class a extends androidx.browser.customtabs.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f8286a;

        a(android.content.Context context) {
            this.f8286a = context;
        }

        @Override // androidx.browser.customtabs.e
        public final void onCustomTabsServiceConnected(android.content.ComponentName componentName, androidx.browser.customtabs.c cVar) {
            cVar.h(0L);
            this.f8286a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName componentName) {
        }
    }

    class b extends e.InterfaceC1921a.AbstractBinderC0295a {

        /* renamed from: g, reason: collision with root package name */
        private android.os.Handler f8287g = new android.os.Handler(android.os.Looper.getMainLooper());

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.browser.customtabs.b f8288h;

        class a implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8290a;

            a(android.os.Bundle bundle) {
                this.f8290a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onUnminimized(this.f8290a);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$b$b, reason: collision with other inner class name */
        class RunnableC0147b implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8292a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8293b;

            RunnableC0147b(int i9, android.os.Bundle bundle) {
                this.f8292a = i9;
                this.f8293b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onNavigationEvent(this.f8292a, this.f8293b);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$b$c, reason: collision with other inner class name */
        class RunnableC0148c implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ java.lang.String f8295a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8296b;

            RunnableC0148c(java.lang.String str, android.os.Bundle bundle) {
                this.f8295a = str;
                this.f8296b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.extraCallback(this.f8295a, this.f8296b);
            }
        }

        class d implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8298a;

            d(android.os.Bundle bundle) {
                this.f8298a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onMessageChannelReady(this.f8298a);
            }
        }

        class e implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ java.lang.String f8300a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8301b;

            e(java.lang.String str, android.os.Bundle bundle) {
                this.f8300a = str;
                this.f8301b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onPostMessage(this.f8300a, this.f8301b);
            }
        }

        class f implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8303a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.net.Uri f8304b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8305c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8306d;

            f(int i9, android.net.Uri uri, boolean z9, android.os.Bundle bundle) {
                this.f8303a = i9;
                this.f8304b = uri;
                this.f8305c = z9;
                this.f8306d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onRelationshipValidationResult(this.f8303a, this.f8304b, this.f8305c, this.f8306d);
            }
        }

        class g implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8308a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f8309b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8310c;

            g(int i9, int i10, android.os.Bundle bundle) {
                this.f8308a = i9;
                this.f8309b = i10;
                this.f8310c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onActivityResized(this.f8308a, this.f8309b, this.f8310c);
            }
        }

        class h implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8312a;

            h(android.os.Bundle bundle) {
                this.f8312a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onWarmupCompleted(this.f8312a);
            }
        }

        class i implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8314a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f8315b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f8316c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f8317d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f8318e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8319f;

            i(int i9, int i10, int i11, int i12, int i13, android.os.Bundle bundle) {
                this.f8314a = i9;
                this.f8315b = i10;
                this.f8316c = i11;
                this.f8317d = i12;
                this.f8318e = i13;
                this.f8319f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onActivityLayout(this.f8314a, this.f8315b, this.f8316c, this.f8317d, this.f8318e, this.f8319f);
            }
        }

        class j implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ android.os.Bundle f8321a;

            j(android.os.Bundle bundle) {
                this.f8321a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.browser.customtabs.c.b.this.f8288h.onMinimized(this.f8321a);
            }
        }

        b(androidx.browser.customtabs.b bVar) {
            this.f8288h = bVar;
        }

        @Override // e.InterfaceC1921a
        public void D(int i9, int i10, int i11, int i12, int i13, android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.i(i9, i10, i11, i12, i13, bundle));
        }

        @Override // e.InterfaceC1921a
        public void E0(int i9, int i10, android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.g(i9, i10, bundle));
        }

        @Override // e.InterfaceC1921a
        public void M0(java.lang.String str, android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.RunnableC0148c(str, bundle));
        }

        @Override // e.InterfaceC1921a
        public void Q0(android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.h(bundle));
        }

        @Override // e.InterfaceC1921a
        public void T0(int i9, android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.RunnableC0147b(i9, bundle));
        }

        @Override // e.InterfaceC1921a
        public android.os.Bundle X(java.lang.String str, android.os.Bundle bundle) {
            androidx.browser.customtabs.b bVar = this.f8288h;
            if (bVar == null) {
                return null;
            }
            return bVar.extraCallbackWithResult(str, bundle);
        }

        @Override // e.InterfaceC1921a
        public void m1(java.lang.String str, android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.e(str, bundle));
        }

        @Override // e.InterfaceC1921a
        public void n0(android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.j(bundle));
        }

        @Override // e.InterfaceC1921a
        public void t0(android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.a(bundle));
        }

        @Override // e.InterfaceC1921a
        public void t1(android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.d(bundle));
        }

        @Override // e.InterfaceC1921a
        public void x1(int i9, android.net.Uri uri, boolean z9, android.os.Bundle bundle) {
            if (this.f8288h == null) {
                return;
            }
            this.f8287g.post(new androidx.browser.customtabs.c.b.f(i9, uri, z9, bundle));
        }
    }

    c(e.b bVar, android.content.ComponentName componentName, android.content.Context context) {
        this.f8283a = bVar;
        this.f8284b = componentName;
        this.f8285c = context;
    }

    public static boolean a(android.content.Context context, java.lang.String str, androidx.browser.customtabs.e eVar) {
        eVar.setApplicationContext(context.getApplicationContext());
        android.content.Intent intent = new android.content.Intent("android.support.customtabs.action.CustomTabsService");
        if (!android.text.TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    public static boolean b(android.content.Context context, java.lang.String str) {
        if (str == null) {
            return false;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        try {
            return a(applicationContext, str, new androidx.browser.customtabs.c.a(applicationContext));
        } catch (java.lang.SecurityException unused) {
            return false;
        }
    }

    private e.InterfaceC1921a.AbstractBinderC0295a c(androidx.browser.customtabs.b bVar) {
        return new androidx.browser.customtabs.c.b(bVar);
    }

    public static java.lang.String d(android.content.Context context, java.util.List list) {
        return e(context, list, false);
    }

    public static java.lang.String e(android.content.Context context, java.util.List list, boolean z9) {
        android.content.pm.ResolveInfo resolveActivity;
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        java.util.List<java.lang.String> arrayList = list == null ? new java.util.ArrayList() : list;
        android.content.Intent intent = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("http://"));
        if (!z9 && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            java.lang.String str = resolveActivity.activityInfo.packageName;
            java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        android.content.Intent intent2 = new android.content.Intent("android.support.customtabs.action.CustomTabsService");
        for (java.lang.String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (android.os.Build.VERSION.SDK_INT < 30) {
            return null;
        }
        android.util.Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    private androidx.browser.customtabs.f g(androidx.browser.customtabs.b bVar, android.app.PendingIntent pendingIntent) {
        boolean Z02;
        e.InterfaceC1921a.AbstractBinderC0295a c9 = c(bVar);
        try {
            if (pendingIntent != null) {
                android.os.Bundle bundle = new android.os.Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                Z02 = this.f8283a.g1(c9, bundle);
            } else {
                Z02 = this.f8283a.Z0(c9);
            }
            if (Z02) {
                return new androidx.browser.customtabs.f(this.f8283a, c9, this.f8284b, pendingIntent);
            }
            return null;
        } catch (android.os.RemoteException unused) {
            return null;
        }
    }

    public androidx.browser.customtabs.f f(androidx.browser.customtabs.b bVar) {
        return g(bVar, null);
    }

    public boolean h(long j9) {
        try {
            return this.f8283a.l0(j9);
        } catch (android.os.RemoteException unused) {
            return false;
        }
    }
}
