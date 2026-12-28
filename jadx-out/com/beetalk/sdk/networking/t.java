package com.beetalk.sdk.networking;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.networking.t.b f13529a = new com.beetalk.sdk.networking.t.b(null);

    /* renamed from: b, reason: collision with root package name */
    private static final s7.InterfaceC3236i f13530b = s7.AbstractC3237j.a(com.beetalk.sdk.networking.t.a.f13531b);

    @kotlin.Metadata
    static final class a extends G7.n implements kotlin.jvm.functions.Function0<com.beetalk.sdk.networking.t> {

        /* renamed from: b, reason: collision with root package name */
        public static final com.beetalk.sdk.networking.t.a f13531b = new com.beetalk.sdk.networking.t.a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.networking.t invoke() {
            return new com.beetalk.sdk.networking.t(null);
        }
    }

    @kotlin.Metadata
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.beetalk.sdk.networking.t a() {
            return (com.beetalk.sdk.networking.t) com.beetalk.sdk.networking.t.f13530b.getValue();
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @kotlin.Metadata
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final com.beetalk.sdk.networking.t.c f13532a = new com.beetalk.sdk.networking.t.c("FORM", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.beetalk.sdk.networking.t.c f13533b = new com.beetalk.sdk.networking.t.c("JSON", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ com.beetalk.sdk.networking.t.c[] f13534c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f13535d;

        static {
            com.beetalk.sdk.networking.t.c[] a9 = a();
            f13534c = a9;
            f13535d = y7.AbstractC3489b.a(a9);
        }

        private c(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.beetalk.sdk.networking.t.c[] a() {
            return new com.beetalk.sdk.networking.t.c[]{f13532a, f13533b};
        }

        public static com.beetalk.sdk.networking.t.c valueOf(java.lang.String str) {
            return (com.beetalk.sdk.networking.t.c) java.lang.Enum.valueOf(com.beetalk.sdk.networking.t.c.class, str);
        }

        public static com.beetalk.sdk.networking.t.c[] values() {
            return (com.beetalk.sdk.networking.t.c[]) f13534c.clone();
        }
    }

    @kotlin.Metadata
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13536a;

        static {
            int[] iArr = new int[com.beetalk.sdk.networking.t.c.values().length];
            try {
                iArr[com.beetalk.sdk.networking.t.c.f13532a.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.beetalk.sdk.networking.t.c.f13533b.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            f13536a = iArr;
        }
    }

    public /* synthetic */ t(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final com.beetalk.sdk.networking.t b() {
        return f13529a.a();
    }

    private final java.lang.String d(Z7.z zVar, Z7.v vVar, java.util.Map map, java.util.List list, boolean z9) {
        java.util.Set<java.util.Map.Entry> entrySet = map.entrySet();
        Z7.v.a k9 = vVar.k();
        for (java.util.Map.Entry entry : entrySet) {
            k9.b((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
        }
        java.lang.String vVar2 = k9.c().toString();
        if (list == null) {
            list = kotlin.collections.CollectionsKt.k();
        }
        Z7.B.a aVar = new Z7.B.a();
        for (com.beetalk.sdk.networking.c cVar : list) {
            java.lang.String key = cVar.f13431a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "key");
            java.lang.String value = cVar.f13432b;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "value");
            aVar.a(key, value);
        }
        return q(zVar, aVar.l(vVar2).d().b(), z9);
    }

    public static /* synthetic */ java.lang.String i(com.beetalk.sdk.networking.t tVar, java.lang.String str, java.util.Map map, boolean z9, java.util.List list, boolean z10, int i9, java.lang.Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        if ((i9 & 8) != 0) {
            list = null;
        }
        if ((i9 & 16) != 0) {
            z10 = false;
        }
        return tVar.h(str, map, z9, list, z10);
    }

    private final java.lang.String j(Z7.z zVar, java.lang.String str, java.util.List list, Z7.C c9, boolean z9) {
        if (list == null) {
            list = kotlin.collections.CollectionsKt.k();
        }
        Z7.B.a aVar = new Z7.B.a();
        for (com.beetalk.sdk.networking.c cVar : list) {
            java.lang.String key = cVar.f13431a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "key");
            java.lang.String value = cVar.f13432b;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "value");
            aVar.a(key, value);
        }
        return q(zVar, aVar.l(str).h(c9).b(), z9);
    }

    public static /* synthetic */ java.lang.String p(com.beetalk.sdk.networking.t tVar, java.lang.String str, java.util.List list, java.util.Map map, boolean z9, java.lang.String str2, Z7.z zVar, boolean z10, com.beetalk.sdk.networking.t.c cVar, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            list = null;
        }
        if ((i9 & 8) != 0) {
            z9 = false;
        }
        if ((i9 & 16) != 0) {
            str2 = null;
        }
        if ((i9 & 32) != 0) {
            zVar = null;
        }
        if ((i9 & 64) != 0) {
            z10 = false;
        }
        if ((i9 & 128) != 0) {
            cVar = com.beetalk.sdk.networking.t.c.f13532a;
        }
        return tVar.n(str, list, map, z9, str2, zVar, z10, cVar);
    }

    private final java.lang.String q(Z7.z zVar, Z7.B b9, boolean z9) {
        Z7.D i9;
        int e9;
        try {
            i9 = zVar.a(b9).i();
            try {
                e9 = i9.e();
            } finally {
            }
        } catch (java.lang.Exception e10) {
            com.beetalk.sdk.helper.C1073k.b(e10);
            if (e10 instanceof javax.net.ssl.SSLHandshakeException) {
                return "{\n    \"error\":\"ssl_failure\"\n}";
            }
        }
        if (e9 == 429 || e9 == 503) {
            C7.b.a(i9, null);
            return "{\n    \"error\":\"error_too_many_requests\"\n}";
        }
        if (!i9.m() && !z9) {
            kotlin.Unit unit = kotlin.Unit.f27331a;
            C7.b.a(i9, null);
            return null;
        }
        Z7.E a9 = i9.a();
        java.lang.String i10 = a9 != null ? a9.i() : null;
        C7.b.a(i9, null);
        return i10;
    }

    public final java.lang.String c() {
        java.lang.String str;
        java.lang.Object systemService = com.beetalk.sdk.X.M().getSystemService("phone");
        android.telephony.TelephonyManager telephonyManager = systemService instanceof android.telephony.TelephonyManager ? (android.telephony.TelephonyManager) systemService : null;
        java.lang.String str2 = (telephonyManager == null || telephonyManager.getPhoneType() != 0) ? "" : "tablet";
        java.lang.String str3 = android.os.Build.MODEL;
        if (str3 != null && str3.length() != 0) {
            str2 = str3 + " " + str2;
        }
        java.lang.String str4 = android.os.Build.VERSION.RELEASE;
        if (str4 == null || str4.length() == 0) {
            str = "Android";
        } else {
            str = "Android " + str4;
        }
        java.lang.String c9 = com.beetalk.sdk.helper.A.c();
        java.lang.String a9 = com.beetalk.sdk.helper.A.a();
        java.lang.String A9 = com.beetalk.sdk.helper.t.A();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(A9, "obtainVersionName(...)");
        java.lang.String z9 = com.beetalk.sdk.helper.t.z();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(z9, "obtainVersionCode(...)");
        java.lang.String str5 = "app " + A9 + " " + z9;
        java.lang.String L9 = kotlin.collections.AbstractC2701j.L(D2.a.f540a.a(), ";", null, null, 0, null, null, 62, null);
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format(java.util.Locale.getDefault(), "%s/%s(%s;%s;%s;%s;%s;%s)", java.util.Arrays.copyOf(new java.lang.Object[]{"GarenaMSDK", "4.0.44", str2, str, c9, a9, str5, L9}, 8));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final java.lang.String e(java.lang.String baseUrl, java.util.Map getData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getData, "getData");
        return i(this, baseUrl, getData, false, null, false, 28, null);
    }

    public final java.lang.String f(java.lang.String baseUrl, java.util.Map getData, java.lang.String signatureKey, boolean z9, boolean z10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getData, "getData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signatureKey, "signatureKey");
        Z7.v f9 = Z7.v.f6366k.f(baseUrl);
        if (f9 == null) {
            return null;
        }
        return d(com.beetalk.sdk.networking.m.f13460a.q(signatureKey, z10), f9, getData, null, z9);
    }

    public final java.lang.String g(java.lang.String baseUrl, java.util.Map getData, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getData, "getData");
        return i(this, baseUrl, getData, z9, null, false, 24, null);
    }

    public final java.lang.String h(java.lang.String baseUrl, java.util.Map getData, boolean z9, java.util.List list, boolean z10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getData, "getData");
        Z7.v f9 = Z7.v.f6366k.f(baseUrl);
        if (f9 == null) {
            return null;
        }
        return d(com.beetalk.sdk.networking.m.j(com.beetalk.sdk.networking.m.f13460a, z10, null, null, 6, null), f9, getData, list, z9);
    }

    public final java.lang.String k(java.lang.String url, java.util.List list, java.util.Map postData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postData, "postData");
        return p(this, url, list, postData, false, null, null, false, null, 248, null);
    }

    public final java.lang.String l(java.lang.String url, java.util.List list, java.util.Map postData, boolean z9, java.lang.String str, Z7.z zVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postData, "postData");
        return p(this, url, list, postData, z9, str, zVar, false, null, 192, null);
    }

    public final java.lang.String m(java.lang.String url, java.util.List list, java.util.Map postData, boolean z9, java.lang.String str, Z7.z zVar, boolean z10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postData, "postData");
        return p(this, url, list, postData, z9, str, zVar, z10, null, 128, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final java.lang.String n(java.lang.String url, java.util.List list, java.util.Map postData, boolean z9, java.lang.String str, Z7.z zVar, boolean z10, com.beetalk.sdk.networking.t.c reqBodyFormat) {
        Z7.C c9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postData, "postData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reqBodyFormat, "reqBodyFormat");
        if (zVar == null) {
            zVar = (str == null || str.length() == 0) ? com.beetalk.sdk.networking.m.j(com.beetalk.sdk.networking.m.f13460a, z10, null, null, 6, null) : com.beetalk.sdk.networking.m.f13460a.n(str, z10);
        }
        Z7.z zVar2 = zVar;
        int i9 = com.beetalk.sdk.networking.t.d.f13536a[reqBodyFormat.ordinal()];
        int i10 = 1;
        if (i9 == 1) {
            java.util.Set<java.util.Map.Entry> entrySet = postData.entrySet();
            Z7.s.a aVar = new Z7.s.a(null, i10, 0 == true ? 1 : 0);
            for (java.util.Map.Entry entry : entrySet) {
                aVar.a((java.lang.String) entry.getKey(), entry.getValue().toString());
            }
            c9 = aVar.c();
        } else {
            if (i9 != 2) {
                throw new s7.C3241n();
            }
            Z7.x b9 = Z7.x.f6387e.b("application/json");
            Z7.C.a aVar2 = Z7.C.f6042a;
            java.lang.String json = new com.google.gson.Gson().toJson(kotlin.collections.F.h(postData));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            c9 = aVar2.a(b9, json);
        }
        return j(zVar2, url, list, c9, z9);
    }

    public final java.lang.String o(java.lang.String url, java.util.Map postData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postData, "postData");
        return p(this, url, null, postData, false, null, null, false, null, 250, null);
    }

    private t() {
    }
}
