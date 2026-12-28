package n2;

/* renamed from: n2.K, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2984K {

    /* renamed from: a, reason: collision with root package name */
    public static final n2.C2984K f29421a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f29422b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.List f29423c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.List f29424d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Map f29425e;

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f29426f;

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.Integer[] f29427g;

    /* renamed from: n2.K$a */
    private static final class a extends n2.C2984K.e {
        @Override // n2.C2984K.e
        public /* bridge */ /* synthetic */ java.lang.String c() {
            return (java.lang.String) g();
        }

        @Override // n2.C2984K.e
        public java.lang.String d() {
            return "com.facebook.arstudio.player";
        }

        public java.lang.Void g() {
            return null;
        }
    }

    /* renamed from: n2.K$b */
    private static final class b extends n2.C2984K.e {
        @Override // n2.C2984K.e
        public java.lang.String c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // n2.C2984K.e
        public java.lang.String d() {
            return "com.instagram.android";
        }

        @Override // n2.C2984K.e
        public java.lang.String e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    /* renamed from: n2.K$c */
    private static final class c extends n2.C2984K.e {
        private final boolean g() {
            return com.facebook.e.l().getApplicationInfo().targetSdkVersion >= 30;
        }

        @Override // n2.C2984K.e
        public java.lang.String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // n2.C2984K.e
        public java.lang.String d() {
            return "com.facebook.katana";
        }

        @Override // n2.C2984K.e
        public void f() {
            if (g()) {
                android.util.Log.w(n2.C2984K.f29422b, "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            }
        }
    }

    /* renamed from: n2.K$d */
    private static final class d extends n2.C2984K.e {
        @Override // n2.C2984K.e
        public /* bridge */ /* synthetic */ java.lang.String c() {
            return (java.lang.String) g();
        }

        @Override // n2.C2984K.e
        public java.lang.String d() {
            return "com.facebook.orca";
        }

        public java.lang.Void g() {
            return null;
        }
    }

    /* renamed from: n2.K$f */
    public static final class f {

        /* renamed from: c, reason: collision with root package name */
        public static final n2.C2984K.f.a f29429c = new n2.C2984K.f.a(null);

        /* renamed from: a, reason: collision with root package name */
        private n2.C2984K.e f29430a;

        /* renamed from: b, reason: collision with root package name */
        private int f29431b;

        /* renamed from: n2.K$f$a */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final n2.C2984K.f a(n2.C2984K.e eVar, int i9) {
                n2.C2984K.f fVar = new n2.C2984K.f(null);
                fVar.f29430a = eVar;
                fVar.f29431b = i9;
                return fVar;
            }

            public final n2.C2984K.f b() {
                n2.C2984K.f fVar = new n2.C2984K.f(null);
                fVar.f29431b = -1;
                return fVar;
            }

            private a() {
            }
        }

        public /* synthetic */ f(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n2.C2984K.e c() {
            return this.f29430a;
        }

        public final int d() {
            return this.f29431b;
        }

        private f() {
        }
    }

    /* renamed from: n2.K$g */
    private static final class g extends n2.C2984K.e {
        @Override // n2.C2984K.e
        public java.lang.String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // n2.C2984K.e
        public java.lang.String d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        n2.C2984K c2984k = new n2.C2984K();
        f29421a = c2984k;
        f29422b = n2.C2984K.class.getName();
        f29423c = c2984k.f();
        f29424d = c2984k.e();
        f29425e = c2984k.d();
        f29426f = new java.util.concurrent.atomic.AtomicBoolean(false);
        f29427g = new java.lang.Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    private C2984K() {
    }

    public static final android.os.Bundle A(android.content.Intent resultIntent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        int z9 = z(resultIntent);
        android.os.Bundle extras = resultIntent.getExtras();
        return (!C(z9) || extras == null) ? extras : extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
    }

    public static final boolean B(android.content.Intent resultIntent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        android.os.Bundle q9 = q(resultIntent);
        return q9 != null ? q9.containsKey("error") : resultIntent.hasExtra("com.facebook.platform.status.ERROR_TYPE");
    }

    public static final boolean C(int i9) {
        return kotlin.collections.AbstractC2701j.w(f29427g, java.lang.Integer.valueOf(i9)) && i9 >= 20140701;
    }

    public static final void D(android.content.Intent intent, java.lang.String str, java.lang.String str2, int i9, android.os.Bundle bundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        java.lang.String m9 = com.facebook.e.m();
        java.lang.String n9 = com.facebook.e.n();
        intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i9).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", m9);
        if (!C(i9)) {
            intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
            if (!n2.W.d0(n9)) {
                intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", n9);
            }
            if (bundle != null) {
                intent.putExtras(bundle);
                return;
            }
            return;
        }
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putString("action_id", str);
        n2.W.s0(bundle2, "app_name", n9);
        intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
        if (bundle == null) {
            bundle = new android.os.Bundle();
        }
        intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
    }

    public static final void E() {
        if (f29426f.compareAndSet(false, true)) {
            com.facebook.e.t().execute(new java.lang.Runnable() { // from class: n2.J
                @Override // java.lang.Runnable
                public final void run() {
                    n2.C2984K.F();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F() {
        try {
            java.util.Iterator it = f29423c.iterator();
            while (it.hasNext()) {
                ((n2.C2984K.e) it.next()).a(true);
            }
        } finally {
            f29426f.set(false);
        }
    }

    public static final android.content.Intent G(android.content.Context context, android.content.Intent intent, n2.C2984K.e eVar) {
        android.content.pm.ResolveInfo resolveActivity;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null || (resolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
            return null;
        }
        java.lang.String packageName = resolveActivity.activityInfo.packageName;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (n2.C3003p.a(context, packageName)) {
            return intent;
        }
        return null;
    }

    public static final android.content.Intent H(android.content.Context context, android.content.Intent intent, n2.C2984K.e eVar) {
        android.content.pm.ResolveInfo resolveService;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null || (resolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
            return null;
        }
        java.lang.String packageName = resolveService.serviceInfo.packageName;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (n2.C3003p.a(context, packageName)) {
            return intent;
        }
        return null;
    }

    private final java.util.Map d() {
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(new n2.C2984K.d());
        java.util.List list = f29423c;
        hashMap.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.FEED_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
        hashMap.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
        hashMap.put("com.facebook.platform.action.request.CAMERA_EFFECT", f29424d);
        hashMap.put("com.facebook.platform.action.request.SHARE_STORY", list);
        return hashMap;
    }

    private final java.util.List e() {
        java.util.ArrayList g9 = kotlin.collections.CollectionsKt.g(new n2.C2984K.a());
        g9.addAll(f());
        return g9;
    }

    private final java.util.List f() {
        return kotlin.collections.CollectionsKt.g(new n2.C2984K.c(), new n2.C2984K.g());
    }

    private final android.net.Uri g(n2.C2984K.e eVar) {
        android.net.Uri parse = android.net.Uri.parse("content://" + eVar.d() + ".provider.PlatformProvider/versions");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    public static final int h(java.util.TreeSet treeSet, int i9, int[] versionSpec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(versionSpec, "versionSpec");
        if (treeSet == null) {
            return -1;
        }
        int length = versionSpec.length - 1;
        java.util.Iterator descendingIterator = treeSet.descendingIterator();
        int i10 = -1;
        while (true) {
            if (!descendingIterator.hasNext()) {
                break;
            }
            java.lang.Integer num = (java.lang.Integer) descendingIterator.next();
            kotlin.jvm.internal.Intrinsics.c(num);
            i10 = java.lang.Math.max(i10, num.intValue());
            while (length >= 0 && versionSpec[length] > num.intValue()) {
                length--;
            }
            if (length < 0) {
                return -1;
            }
            if (versionSpec[length] == num.intValue()) {
                if (length % 2 == 0) {
                    return java.lang.Math.min(i10, i9);
                }
            }
        }
        return -1;
    }

    public static final android.os.Bundle i(R1.j jVar) {
        if (jVar == null) {
            return null;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("error_description", jVar.toString());
        if (jVar instanceof R1.l) {
            bundle.putString("error_type", "UserCanceled");
        }
        return bundle;
    }

    public static final android.content.Intent j(android.content.Context context, java.lang.String applicationId, java.util.Collection permissions, java.lang.String e2e, boolean z9, boolean z10, com.facebook.login.EnumC1144d defaultAudience, java.lang.String clientState, java.lang.String authType, java.lang.String str, boolean z11, boolean z12, boolean z13) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permissions, "permissions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e2e, "e2e");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientState, "clientState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authType, "authType");
        n2.C2984K.b bVar = new n2.C2984K.b();
        return G(context, f29421a.k(bVar, applicationId, permissions, e2e, z10, defaultAudience, clientState, authType, false, str, z11, com.facebook.login.z.f14498d, z12, z13, "", null, null), bVar);
    }

    private final android.content.Intent k(n2.C2984K.e eVar, java.lang.String str, java.util.Collection collection, java.lang.String str2, boolean z9, com.facebook.login.EnumC1144d enumC1144d, java.lang.String str3, java.lang.String str4, boolean z10, java.lang.String str5, boolean z11, com.facebook.login.z zVar, boolean z12, boolean z13, java.lang.String str6, java.lang.String str7, java.lang.String str8) {
        java.lang.String c9 = eVar.c();
        if (c9 == null) {
            return null;
        }
        android.content.Intent putExtra = new android.content.Intent().setClassName(eVar.d(), c9).putExtra("client_id", str);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
        putExtra.putExtra("facebook_sdk_version", com.facebook.e.B());
        if (!n2.W.e0(collection)) {
            putExtra.putExtra("scope", android.text.TextUtils.join(",", collection));
        }
        if (!n2.W.d0(str2)) {
            putExtra.putExtra("e2e", str2);
        }
        putExtra.putExtra("state", str3);
        putExtra.putExtra("response_type", eVar.e());
        putExtra.putExtra("nonce", str6);
        putExtra.putExtra("return_scopes", "true");
        if (z9) {
            putExtra.putExtra("default_audience", enumC1144d.b());
        }
        putExtra.putExtra("legacy_override", com.facebook.e.w());
        putExtra.putExtra("auth_type", str4);
        if (z10) {
            putExtra.putExtra("fail_on_logged_out", true);
        }
        putExtra.putExtra("messenger_page_id", str5);
        putExtra.putExtra("reset_messenger_state", z11);
        if (z12) {
            putExtra.putExtra("fx_app", zVar.toString());
        }
        if (z13) {
            putExtra.putExtra("skip_dedupe", true);
        }
        return putExtra;
    }

    public static final android.content.Intent l(android.content.Context context, java.lang.String str, java.lang.String str2, n2.C2984K.f fVar, android.os.Bundle bundle) {
        n2.C2984K.e c9;
        android.content.Intent G9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (fVar == null || (c9 = fVar.c()) == null || (G9 = G(context, new android.content.Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(c9.d()).addCategory("android.intent.category.DEFAULT"), c9)) == null) {
            return null;
        }
        D(G9, str, str2, fVar.d(), bundle);
        return G9;
    }

    public static final android.content.Intent m(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        for (n2.C2984K.e eVar : f29423c) {
            android.content.Intent H9 = H(context, new android.content.Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.d()).addCategory("android.intent.category.DEFAULT"), eVar);
            if (H9 != null) {
                return H9;
            }
        }
        return null;
    }

    public static final android.content.Intent n(android.content.Intent requestIntent, android.os.Bundle bundle, R1.j jVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requestIntent, "requestIntent");
        java.util.UUID r9 = r(requestIntent);
        if (r9 == null) {
            return null;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", z(requestIntent));
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putString("action_id", r9.toString());
        if (jVar != null) {
            bundle2.putBundle("error", i(jVar));
        }
        intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
        if (bundle != null) {
            intent.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
        }
        return intent;
    }

    public static final java.util.List o(android.content.Context context, java.lang.String str, java.util.Collection collection, java.lang.String str2, boolean z9, boolean z10, com.facebook.login.EnumC1144d enumC1144d, java.lang.String str3, java.lang.String str4, boolean z11, java.lang.String str5, boolean z12, boolean z13, boolean z14, java.lang.String str6, java.lang.String str7, java.lang.String str8) {
        java.lang.String applicationId = str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        java.util.Collection permissions = collection;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permissions, "permissions");
        java.lang.String e2e = str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e2e, "e2e");
        com.facebook.login.EnumC1144d defaultAudience = enumC1144d;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
        java.lang.String clientState = str3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientState, "clientState");
        java.lang.String authType = str4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authType, "authType");
        java.util.List list = f29423c;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            java.util.ArrayList arrayList2 = arrayList;
            java.util.Iterator it2 = it;
            android.content.Intent k9 = f29421a.k((n2.C2984K.e) it.next(), applicationId, permissions, e2e, z10, defaultAudience, clientState, authType, z11, str5, z12, com.facebook.login.z.f14497c, z13, z14, str6, str7, str8);
            if (k9 != null) {
                arrayList2.add(k9);
            }
            applicationId = str;
            permissions = collection;
            e2e = str2;
            defaultAudience = enumC1144d;
            clientState = str3;
            authType = str4;
            arrayList = arrayList2;
            it = it2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.TreeSet p(n2.C2984K.e eVar) {
        android.content.pm.ProviderInfo providerInfo;
        java.util.TreeSet treeSet = new java.util.TreeSet();
        android.content.ContentResolver contentResolver = com.facebook.e.l().getContentResolver();
        java.lang.String[] strArr = {"version"};
        android.net.Uri g9 = g(eVar);
        android.database.Cursor cursor = null;
        try {
            try {
                providerInfo = com.facebook.e.l().getPackageManager().resolveContentProvider(eVar.d() + ".provider.PlatformProvider", 0);
            } catch (java.lang.RuntimeException e9) {
                android.util.Log.e(f29422b, "Failed to query content resolver.", e9);
                providerInfo = null;
            }
            if (providerInfo != null) {
                try {
                    cursor = contentResolver.query(g9, strArr, null, null, null);
                } catch (java.lang.IllegalArgumentException unused) {
                    android.util.Log.e(f29422b, "Failed to query content resolver.");
                } catch (java.lang.NullPointerException unused2) {
                    android.util.Log.e(f29422b, "Failed to query content resolver.");
                } catch (java.lang.SecurityException unused3) {
                    android.util.Log.e(f29422b, "Failed to query content resolver.");
                }
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        treeSet.add(java.lang.Integer.valueOf(cursor.getInt(cursor.getColumnIndex("version"))));
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return treeSet;
        } finally {
        }
    }

    public static final android.os.Bundle q(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (C(z(intent))) {
            return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
        }
        return null;
    }

    public static final java.util.UUID r(android.content.Intent intent) {
        java.lang.String stringExtra;
        if (intent == null) {
            return null;
        }
        if (C(z(intent))) {
            android.os.Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
        } else {
            stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
        }
        if (stringExtra != null) {
            try {
                return java.util.UUID.fromString(stringExtra);
            } catch (java.lang.IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static final android.os.Bundle s(android.content.Intent resultIntent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        if (!B(resultIntent)) {
            return null;
        }
        android.os.Bundle q9 = q(resultIntent);
        return q9 != null ? q9.getBundle("error") : resultIntent.getExtras();
    }

    public static final R1.j t(android.os.Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        java.lang.String string = bundle.getString("error_type");
        if (string == null) {
            string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
        }
        java.lang.String string2 = bundle.getString("error_description");
        if (string2 == null) {
            string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
        }
        return (string == null || !kotlin.text.StringsKt.y(string, "UserCanceled", true)) ? new R1.j(string2) : new R1.l(string2);
    }

    public static final n2.C2984K.f u(java.lang.String action, int[] versionSpec) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(versionSpec, "versionSpec");
        java.util.List list = (java.util.List) f29425e.get(action);
        if (list == null) {
            list = kotlin.collections.CollectionsKt.k();
        }
        return f29421a.v(list, versionSpec);
    }

    private final n2.C2984K.f v(java.util.List list, int[] iArr) {
        E();
        if (list == null) {
            return n2.C2984K.f.f29429c.b();
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            n2.C2984K.e eVar = (n2.C2984K.e) it.next();
            int h9 = h(eVar.b(), x(), iArr);
            if (h9 != -1) {
                return n2.C2984K.f.f29429c.a(eVar, h9);
            }
        }
        return n2.C2984K.f.f29429c.b();
    }

    public static final int w(int i9) {
        return f29421a.v(f29423c, new int[]{i9}).d();
    }

    public static final int x() {
        return f29427g[0].intValue();
    }

    public static final android.os.Bundle y(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        return !C(z(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
    }

    public static final int z(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
    }

    /* renamed from: n2.K$e */
    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        private java.util.TreeSet f29428a;

        public final synchronized void a(boolean z9) {
            java.util.TreeSet treeSet;
            if (!z9) {
                try {
                    java.util.TreeSet treeSet2 = this.f29428a;
                    if (treeSet2 != null && treeSet2 != null && !treeSet2.isEmpty()) {
                        treeSet = this.f29428a;
                        if (treeSet != null || treeSet.isEmpty()) {
                            f();
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            this.f29428a = n2.C2984K.f29421a.p(this);
            treeSet = this.f29428a;
            if (treeSet != null) {
            }
            f();
        }

        public final java.util.TreeSet b() {
            java.util.TreeSet treeSet = this.f29428a;
            if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                a(false);
            }
            return this.f29428a;
        }

        public abstract java.lang.String c();

        public abstract java.lang.String d();

        public java.lang.String e() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void f() {
        }
    }
}
