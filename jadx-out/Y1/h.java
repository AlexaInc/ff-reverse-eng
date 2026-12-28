package Y1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h {

    /* renamed from: u, reason: collision with root package name */
    private static Y1.h f5789u;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f5793a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f5794b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Class f5795c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Class f5796d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Class f5797e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.Class f5798f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Class f5799g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Class f5800h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.Class f5801i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.reflect.Method f5802j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.reflect.Method f5803k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.reflect.Method f5804l;

    /* renamed from: m, reason: collision with root package name */
    private final java.lang.reflect.Method f5805m;

    /* renamed from: n, reason: collision with root package name */
    private final java.lang.reflect.Method f5806n;

    /* renamed from: o, reason: collision with root package name */
    private final java.lang.reflect.Method f5807o;

    /* renamed from: p, reason: collision with root package name */
    private final java.lang.reflect.Method f5808p;

    /* renamed from: q, reason: collision with root package name */
    private final Y1.l f5809q;

    /* renamed from: r, reason: collision with root package name */
    private final java.util.Set f5810r;

    /* renamed from: s, reason: collision with root package name */
    public static final Y1.h.b f5787s = new Y1.h.b(null);

    /* renamed from: t, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f5788t = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: v, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f5790v = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: w, reason: collision with root package name */
    private static final java.util.Map f5791w = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: x, reason: collision with root package name */
    private static final java.util.Map f5792x = new j$.util.concurrent.ConcurrentHashMap();

    public static final class a implements java.lang.reflect.InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method m9, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(m9, "m");
            if (kotlin.jvm.internal.Intrinsics.a(m9.getName(), "onBillingSetupFinished")) {
                Y1.h.f5787s.f().set(true);
            } else {
                java.lang.String name = m9.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (kotlin.text.StringsKt.x(name, "onBillingServiceDisconnected", false, 2, null)) {
                    Y1.h.f5787s.f().set(false);
                }
            }
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final java.lang.Object a(android.content.Context context, java.lang.Class cls) {
            java.lang.Object e9;
            java.lang.Object e10;
            java.lang.Object e11;
            java.lang.Class a9 = Y1.m.a("com.android.billingclient.api.BillingClient$Builder");
            java.lang.Class a10 = Y1.m.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (a9 != null && a10 != null) {
                java.lang.reflect.Method d9 = Y1.m.d(cls, "newBuilder", android.content.Context.class);
                java.lang.reflect.Method d10 = Y1.m.d(a9, "enablePendingPurchases", new java.lang.Class[0]);
                java.lang.reflect.Method d11 = Y1.m.d(a9, "setListener", a10);
                java.lang.reflect.Method d12 = Y1.m.d(a9, "build", new java.lang.Class[0]);
                if (d9 == null || d10 == null || d11 == null || d12 == null || (e9 = Y1.m.e(cls, d9, null, context)) == null || (e10 = Y1.m.e(a9, d11, e9, java.lang.reflect.Proxy.newProxyInstance(a10.getClassLoader(), new java.lang.Class[]{a10}, new Y1.h.d()))) == null || (e11 = Y1.m.e(a9, d10, e10, new java.lang.Object[0])) == null) {
                    return null;
                }
                return Y1.m.e(a9, d12, e11, new java.lang.Object[0]);
            }
            return null;
        }

        private final void b(android.content.Context context) {
            Y1.l b9 = Y1.l.f5827g.b();
            if (b9 != null) {
                java.lang.Class a9 = Y1.m.a("com.android.billingclient.api.BillingClient");
                java.lang.Class a10 = Y1.m.a("com.android.billingclient.api.Purchase");
                java.lang.Class a11 = Y1.m.a("com.android.billingclient.api.Purchase$PurchasesResult");
                java.lang.Class a12 = Y1.m.a("com.android.billingclient.api.SkuDetails");
                java.lang.Class a13 = Y1.m.a("com.android.billingclient.api.PurchaseHistoryRecord");
                java.lang.Class a14 = Y1.m.a("com.android.billingclient.api.SkuDetailsResponseListener");
                java.lang.Class a15 = Y1.m.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
                if (a9 != null && a11 != null && a10 != null && a12 != null && a14 != null && a13 != null && a15 != null) {
                    java.lang.reflect.Method d9 = Y1.m.d(a9, "queryPurchases", java.lang.String.class);
                    java.lang.reflect.Method d10 = Y1.m.d(a11, "getPurchasesList", new java.lang.Class[0]);
                    java.lang.reflect.Method d11 = Y1.m.d(a10, "getOriginalJson", new java.lang.Class[0]);
                    java.lang.reflect.Method d12 = Y1.m.d(a12, "getOriginalJson", new java.lang.Class[0]);
                    java.lang.reflect.Method d13 = Y1.m.d(a13, "getOriginalJson", new java.lang.Class[0]);
                    java.lang.reflect.Method d14 = Y1.m.d(a9, "querySkuDetailsAsync", b9.e(), a14);
                    java.lang.reflect.Method d15 = Y1.m.d(a9, "queryPurchaseHistoryAsync", java.lang.String.class, a15);
                    if (d9 != null && d10 != null && d11 != null && d12 != null && d13 != null && d14 != null && d15 != null) {
                        java.lang.Object a16 = a(context, a9);
                        if (a16 == null) {
                            return;
                        }
                        Y1.h.f5789u = new Y1.h(context, a16, a9, a11, a10, a12, a13, a14, a15, d9, d10, d11, d12, d13, d14, d15, b9, null);
                        Y1.h hVar = Y1.h.f5789u;
                        kotlin.jvm.internal.Intrinsics.d(hVar, "null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
                        hVar.t();
                    }
                }
            }
        }

        public final synchronized Y1.h c(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            if (Y1.h.f5788t.get()) {
                return Y1.h.f5789u;
            }
            b(context);
            Y1.h.f5788t.set(true);
            return Y1.h.f5789u;
        }

        public final java.util.Map d() {
            return Y1.h.f5791w;
        }

        public final java.util.Map e() {
            return Y1.h.f5792x;
        }

        public final java.util.concurrent.atomic.AtomicBoolean f() {
            return Y1.h.f5790v;
        }

        private b() {
        }
    }

    public final class c implements java.lang.reflect.InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Runnable f5811a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Y1.h f5812b;

        public c(Y1.h hVar, java.lang.Runnable runnable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f5812b = hVar;
            this.f5811a = runnable;
        }

        private final void a(java.util.List list) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    java.lang.Object e9 = Y1.m.e(this.f5812b.f5799g, this.f5812b.f5806n, it.next(), new java.lang.Object[0]);
                    java.lang.String str = e9 instanceof java.lang.String ? (java.lang.String) e9 : null;
                    if (str != null) {
                        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                        jSONObject.put("packageName", this.f5812b.f5793a.getPackageName());
                        if (jSONObject.has("productId")) {
                            java.lang.String string = jSONObject.getString("productId");
                            this.f5812b.f5810r.add(string);
                            java.util.Map d9 = Y1.h.f5787s.d();
                            kotlin.jvm.internal.Intrinsics.c(string);
                            d9.put(string, jSONObject);
                        }
                    }
                } catch (java.lang.Exception unused) {
                }
            }
            this.f5811a.run();
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
            if (kotlin.jvm.internal.Intrinsics.a(method.getName(), "onPurchaseHistoryResponse")) {
                java.lang.Object obj = objArr != null ? objArr[1] : null;
                if (obj != null && (obj instanceof java.util.List)) {
                    a((java.util.List) obj);
                }
            }
            return null;
        }
    }

    public static final class d implements java.lang.reflect.InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method m9, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(m9, "m");
            return null;
        }
    }

    public final class e implements java.lang.reflect.InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Runnable f5813a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Y1.h f5814b;

        public e(Y1.h hVar, java.lang.Runnable runnable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f5814b = hVar;
            this.f5813a = runnable;
        }

        public final void a(java.util.List skuDetailsObjectList) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(skuDetailsObjectList, "skuDetailsObjectList");
            java.util.Iterator it = skuDetailsObjectList.iterator();
            while (it.hasNext()) {
                try {
                    java.lang.Object e9 = Y1.m.e(this.f5814b.f5798f, this.f5814b.f5805m, it.next(), new java.lang.Object[0]);
                    java.lang.String str = e9 instanceof java.lang.String ? (java.lang.String) e9 : null;
                    if (str != null) {
                        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                        if (jSONObject.has("productId")) {
                            java.lang.String string = jSONObject.getString("productId");
                            java.util.Map e10 = Y1.h.f5787s.e();
                            kotlin.jvm.internal.Intrinsics.c(string);
                            e10.put(string, jSONObject);
                        }
                    }
                } catch (java.lang.Exception unused) {
                }
            }
            this.f5813a.run();
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method m9, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(m9, "m");
            if (kotlin.jvm.internal.Intrinsics.a(m9.getName(), "onSkuDetailsResponse")) {
                java.lang.Object obj = objArr != null ? objArr[1] : null;
                if (obj != null && (obj instanceof java.util.List)) {
                    a((java.util.List) obj);
                }
            }
            return null;
        }
    }

    public /* synthetic */ h(android.content.Context context, java.lang.Object obj, java.lang.Class cls, java.lang.Class cls2, java.lang.Class cls3, java.lang.Class cls4, java.lang.Class cls5, java.lang.Class cls6, java.lang.Class cls7, java.lang.reflect.Method method, java.lang.reflect.Method method2, java.lang.reflect.Method method3, java.lang.reflect.Method method4, java.lang.reflect.Method method5, java.lang.reflect.Method method6, java.lang.reflect.Method method7, Y1.l lVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Y1.h this$0, java.lang.Runnable queryPurchaseHistoryRunnable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "$queryPurchaseHistoryRunnable");
        this$0.s("inapp", new java.util.ArrayList(this$0.f5810r), queryPurchaseHistoryRunnable);
    }

    private final void r(java.lang.String str, java.lang.Runnable runnable) {
        Y1.m.e(this.f5795c, this.f5808p, this.f5794b, str, java.lang.reflect.Proxy.newProxyInstance(this.f5801i.getClassLoader(), new java.lang.Class[]{this.f5801i}, new Y1.h.c(this, runnable)));
    }

    private final void s(java.lang.String str, java.util.List list, java.lang.Runnable runnable) {
        java.lang.Object newProxyInstance = java.lang.reflect.Proxy.newProxyInstance(this.f5800h.getClassLoader(), new java.lang.Class[]{this.f5800h}, new Y1.h.e(this, runnable));
        Y1.m.e(this.f5795c, this.f5807o, this.f5794b, this.f5809q.d(str, list), newProxyInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        java.lang.reflect.Method d9;
        java.lang.Class a9 = Y1.m.a("com.android.billingclient.api.BillingClientStateListener");
        if (a9 == null || (d9 = Y1.m.d(this.f5795c, "startConnection", a9)) == null) {
            return;
        }
        Y1.m.e(this.f5795c, d9, this.f5794b, java.lang.reflect.Proxy.newProxyInstance(a9.getClassLoader(), new java.lang.Class[]{a9}, new Y1.h.a()));
    }

    public final void o(java.lang.String skuType, java.lang.Runnable querySkuRunnable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(skuType, "skuType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(querySkuRunnable, "querySkuRunnable");
        java.lang.Object e9 = Y1.m.e(this.f5796d, this.f5803k, Y1.m.e(this.f5795c, this.f5802j, this.f5794b, "inapp"), new java.lang.Object[0]);
        java.util.List list = e9 instanceof java.util.List ? (java.util.List) e9 : null;
        if (list == null) {
            return;
        }
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                java.lang.Object e10 = Y1.m.e(this.f5797e, this.f5804l, it.next(), new java.lang.Object[0]);
                java.lang.String str = e10 instanceof java.lang.String ? (java.lang.String) e10 : null;
                if (str != null) {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                    if (jSONObject.has("productId")) {
                        java.lang.String string = jSONObject.getString("productId");
                        arrayList.add(string);
                        java.util.Map map = f5791w;
                        kotlin.jvm.internal.Intrinsics.c(string);
                        map.put(string, jSONObject);
                    }
                }
            }
            s(skuType, arrayList, querySkuRunnable);
        } catch (org.json.JSONException unused) {
        }
    }

    public final void p(java.lang.String skuType, final java.lang.Runnable queryPurchaseHistoryRunnable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(skuType, "skuType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "queryPurchaseHistoryRunnable");
        r(skuType, new java.lang.Runnable() { // from class: Y1.g
            @Override // java.lang.Runnable
            public final void run() {
                Y1.h.q(Y1.h.this, queryPurchaseHistoryRunnable);
            }
        });
    }

    private h(android.content.Context context, java.lang.Object obj, java.lang.Class cls, java.lang.Class cls2, java.lang.Class cls3, java.lang.Class cls4, java.lang.Class cls5, java.lang.Class cls6, java.lang.Class cls7, java.lang.reflect.Method method, java.lang.reflect.Method method2, java.lang.reflect.Method method3, java.lang.reflect.Method method4, java.lang.reflect.Method method5, java.lang.reflect.Method method6, java.lang.reflect.Method method7, Y1.l lVar) {
        this.f5793a = context;
        this.f5794b = obj;
        this.f5795c = cls;
        this.f5796d = cls2;
        this.f5797e = cls3;
        this.f5798f = cls4;
        this.f5799g = cls5;
        this.f5800h = cls6;
        this.f5801i = cls7;
        this.f5802j = method;
        this.f5803k = method2;
        this.f5804l = method3;
        this.f5805m = method4;
        this.f5806n = method5;
        this.f5807o = method6;
        this.f5808p = method7;
        this.f5809q = lVar;
        this.f5810r = new java.util.concurrent.CopyOnWriteArraySet();
    }
}
