package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    private static H6.l f1409b;

    /* renamed from: c, reason: collision with root package name */
    public static H6.p f1410c;

    /* renamed from: d, reason: collision with root package name */
    private static I6.c f1411d;

    /* renamed from: f, reason: collision with root package name */
    private static int f1413f;

    /* renamed from: a, reason: collision with root package name */
    public static final H6.i f1408a = new H6.i();

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.ArrayList f1412e = new java.util.ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private static final s7.InterfaceC3236i f1414g = s7.AbstractC3237j.a(H6.i.b.f1416b);

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final H6.i.a f1415b = new H6.i.a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final java.util.List invoke() {
            I6.c cVar = H6.i.f1411d;
            if (cVar == null) {
                kotlin.jvm.internal.Intrinsics.q("authManager");
                cVar = null;
            }
            I6.a b9 = cVar.b();
            return b9 == null ? kotlin.collections.CollectionsKt.e(new H6.m("", null, 0, 0L, com.vk.dto.common.id.UserId.f23023c)) : kotlin.collections.CollectionsKt.e(new H6.m(b9.b(), b9.e(), b9.d(), b9.c(), b9.f()));
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final H6.i.b f1416b = new H6.i.b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final S6.m invoke() {
            return new S6.m();
        }
    }

    private i() {
    }

    public static final void e(final M6.a request, final H6.k kVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        H6.A.f1393a.c().submit(new java.lang.Runnable(kVar) { // from class: H6.f
            @Override // java.lang.Runnable
            public final void run() {
                H6.i.g(M6.a.this, null);
            }
        });
    }

    public static /* synthetic */ void f(M6.a aVar, H6.k kVar, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            kVar = null;
        }
        e(aVar, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M6.a request, final H6.k kVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "$request");
        try {
            final java.lang.Object j9 = j(request);
            H6.A.e(new java.lang.Runnable(kVar, j9) { // from class: H6.g

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ java.lang.Object f1406a;

                {
                    this.f1406a = j9;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    H6.i.h(null, this.f1406a);
                }
            }, 0L, 2, null);
        } catch (java.lang.Exception e9) {
            H6.A.e(new java.lang.Runnable(e9, kVar) { // from class: H6.h

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ java.lang.Exception f1407a;

                @Override // java.lang.Runnable
                public final void run() {
                    H6.i.i(this.f1407a, null);
                }
            }, 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(H6.k kVar, java.lang.Object obj) {
        if (kVar != null) {
            kVar.b(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(java.lang.Exception e9, H6.k kVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e9, "$e");
        if ((e9 instanceof K6.g) && ((K6.g) e9).o()) {
            f1408a.p();
        }
        if (kVar != null) {
            kVar.a(e9);
        }
    }

    public static final java.lang.Object j(M6.a cmd) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cmd, "cmd");
        return cmd.execute(f1408a.k());
    }

    public static final java.lang.String l() {
        H6.l lVar = f1409b;
        if (lVar == null) {
            kotlin.jvm.internal.Intrinsics.q("config");
            lVar = null;
        }
        return lVar.u();
    }

    private final int m(android.content.Context context) {
        int i9 = f1413f;
        if (i9 != 0) {
            return i9;
        }
        int integer = context.getResources().getInteger(H6.AbstractC0498b.f1401a);
        if (integer == 0) {
            throw new java.lang.RuntimeException("<integer name=\"com_vk_sdk_AppId\">your_app_id</integer> is not found in your resources.xml");
        }
        f1413f = integer;
        return integer;
    }

    public static final com.vk.dto.common.id.UserId o() {
        com.vk.dto.common.id.UserId f9;
        I6.c cVar = f1411d;
        if (cVar == null) {
            kotlin.jvm.internal.Intrinsics.q("authManager");
            cVar = null;
        }
        I6.a b9 = cVar.b();
        return (b9 == null || (f9 = b9.f()) == null) ? com.vk.dto.common.id.UserId.f23023c : f9;
    }

    public static final void q(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        H6.i iVar = f1408a;
        v(new H6.l(context, iVar.m(context), new H6.t(context), null, null, null, null, null, null, null, null, null, false, null, 0, null, null, null, null, 0L, 0L, null, null, null, null, null, null, null, null, 536870904, null));
        if (r()) {
            iVar.x();
        }
    }

    public static final boolean r() {
        I6.c cVar = f1411d;
        if (cVar == null) {
            kotlin.jvm.internal.Intrinsics.q("authManager");
            cVar = null;
        }
        return cVar.c();
    }

    public static final void s() {
        I6.c cVar = f1411d;
        if (cVar == null) {
            kotlin.jvm.internal.Intrinsics.q("authManager");
            cVar = null;
        }
        cVar.a();
        S6.n.f4195a.a();
    }

    public static final void t(com.vk.dto.common.id.UserId userId, java.lang.String accessToken, java.lang.String str, int i9, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        w(userId, accessToken, str, i9, j9, true);
    }

    public static final void v(H6.l config) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        f1409b = config;
        H6.i iVar = f1408a;
        iVar.u(new H6.p(config));
        f1411d = new I6.c(config.j());
        iVar.k().o(s7.AbstractC3237j.a(H6.i.a.f1415b));
    }

    public static final void w(com.vk.dto.common.id.UserId userId, java.lang.String accessToken, java.lang.String str, int i9, long j9, boolean z9) {
        long j10;
        int i10;
        java.lang.String str2;
        java.lang.String str3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        if (z9) {
            j10 = j9;
            i10 = i9;
            str2 = str;
            str3 = accessToken;
            I6.a aVar = new I6.a(userId, str3, str2, i10, j10);
            H6.l lVar = f1409b;
            if (lVar == null) {
                kotlin.jvm.internal.Intrinsics.q("config");
                lVar = null;
            }
            aVar.h(lVar.j());
        } else {
            j10 = j9;
            i10 = i9;
            str2 = str;
            str3 = accessToken;
        }
        f1408a.k().n(kotlin.collections.CollectionsKt.e(new H6.m(str3, str2, i10, j10, userId)));
    }

    public final H6.p k() {
        H6.p pVar = f1410c;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.Intrinsics.q("apiManager");
        return null;
    }

    public final S6.c n() {
        H6.l lVar = f1409b;
        if (lVar == null) {
            throw new java.lang.RuntimeException("please call VK.initialize first!");
        }
        H6.l lVar2 = null;
        if (lVar == null) {
            kotlin.jvm.internal.Intrinsics.q("config");
            lVar = null;
        }
        android.content.pm.PackageManager packageManager = lVar.d().getPackageManager();
        H6.l lVar3 = f1409b;
        if (lVar3 == null) {
            kotlin.jvm.internal.Intrinsics.q("config");
            lVar3 = null;
        }
        android.content.pm.ApplicationInfo applicationInfo = packageManager.getApplicationInfo(lVar3.d().getPackageName(), 128);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationInfo, "config.context.packageMa…ageManager.GET_META_DATA)");
        java.lang.String valueOf = java.lang.String.valueOf(applicationInfo.metaData.get("VKSdkVersion"));
        java.lang.String valueOf2 = java.lang.String.valueOf(applicationInfo.metaData.get("VKSdkVersionCode"));
        S6.n nVar = S6.n.f4195a;
        H6.l lVar4 = f1409b;
        if (lVar4 == null) {
            kotlin.jvm.internal.Intrinsics.q("config");
        } else {
            lVar2 = lVar4;
        }
        return new S6.c("VKAndroidSDK", valueOf, valueOf2, nVar.h(lVar2.d()));
    }

    public final void p() {
        I6.c cVar = f1411d;
        if (cVar == null) {
            kotlin.jvm.internal.Intrinsics.q("authManager");
            cVar = null;
        }
        cVar.a();
        java.util.Iterator it = f1412e.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public final void u(H6.p pVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        f1410c = pVar;
    }

    public final void x() {
        f(new O6.a("stats.trackVisitor"), null, 2, null);
    }
}
