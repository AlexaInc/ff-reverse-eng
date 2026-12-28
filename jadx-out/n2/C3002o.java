package n2;

/* renamed from: n2.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3002o {

    /* renamed from: g, reason: collision with root package name */
    public static final n2.C3002o.a f29569g = new n2.C3002o.a(null);

    /* renamed from: h, reason: collision with root package name */
    private static n2.C3002o f29570h;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f29571a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f29572b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f29573c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f29574d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f29575e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f29576f;

    /* renamed from: n2.o$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final n2.C3002o c() {
            return new n2.C3002o(null, kotlin.collections.F.k(s7.AbstractC3248u.a(2, null), s7.AbstractC3248u.a(4, null), s7.AbstractC3248u.a(9, null), s7.AbstractC3248u.a(17, null), s7.AbstractC3248u.a(341, null)), kotlin.collections.F.k(s7.AbstractC3248u.a(102, null), s7.AbstractC3248u.a(190, null), s7.AbstractC3248u.a(412, null)), null, null, null);
        }

        private final java.util.Map d(org.json.JSONObject jSONObject) {
            int optInt;
            java.util.HashSet hashSet;
            org.json.JSONArray optJSONArray = jSONObject.optJSONArray("items");
            if (optJSONArray == null || optJSONArray.length() == 0) {
                return null;
            }
            java.util.HashMap hashMap = new java.util.HashMap();
            int length = optJSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                org.json.JSONObject optJSONObject = optJSONArray.optJSONObject(i9);
                if (optJSONObject != null && (optInt = optJSONObject.optInt("code")) != 0) {
                    org.json.JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                    if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new java.util.HashSet();
                        int length2 = optJSONArray2.length();
                        for (int i10 = 0; i10 < length2; i10++) {
                            int optInt2 = optJSONArray2.optInt(i10);
                            if (optInt2 != 0) {
                                hashSet.add(java.lang.Integer.valueOf(optInt2));
                            }
                        }
                    }
                    hashMap.put(java.lang.Integer.valueOf(optInt), hashSet);
                }
            }
            return hashMap;
        }

        public final n2.C3002o a(org.json.JSONArray jSONArray) {
            java.lang.String optString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            java.util.Map map = null;
            java.util.Map map2 = null;
            java.util.Map map3 = null;
            java.lang.String str = null;
            java.lang.String str2 = null;
            java.lang.String str3 = null;
            for (int i9 = 0; i9 < length; i9++) {
                org.json.JSONObject optJSONObject = jSONArray.optJSONObject(i9);
                if (optJSONObject != null && (optString = optJSONObject.optString("name")) != null) {
                    if (kotlin.text.StringsKt.y(optString, "other", true)) {
                        str = optJSONObject.optString("recovery_message", null);
                        map = d(optJSONObject);
                    } else if (kotlin.text.StringsKt.y(optString, com.appff.haptic.base.Utils.EVENT_TYPE_HE_TRANSIENT_NAME, true)) {
                        str2 = optJSONObject.optString("recovery_message", null);
                        map2 = d(optJSONObject);
                    } else if (kotlin.text.StringsKt.y(optString, "login_recoverable", true)) {
                        str3 = optJSONObject.optString("recovery_message", null);
                        map3 = d(optJSONObject);
                    }
                }
            }
            return new n2.C3002o(map, map2, map3, str, str2, str3);
        }

        public final synchronized n2.C3002o b() {
            n2.C3002o c3002o;
            try {
                if (n2.C3002o.f29570h == null) {
                    n2.C3002o.f29570h = c();
                }
                c3002o = n2.C3002o.f29570h;
                kotlin.jvm.internal.Intrinsics.d(c3002o, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            } catch (java.lang.Throwable th) {
                throw th;
            }
            return c3002o;
        }

        private a() {
        }
    }

    /* renamed from: n2.o$b */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29577a;

        static {
            int[] iArr = new int[com.facebook.FacebookRequestError.a.values().length];
            try {
                iArr[com.facebook.FacebookRequestError.a.f14122b.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.facebook.FacebookRequestError.a.f14121a.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.facebook.FacebookRequestError.a.f14123c.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            f29577a = iArr;
        }
    }

    public C3002o(java.util.Map map, java.util.Map map2, java.util.Map map3, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f29571a = map;
        this.f29572b = map2;
        this.f29573c = map3;
        this.f29574d = str;
        this.f29575e = str2;
        this.f29576f = str3;
    }

    public final com.facebook.FacebookRequestError.a c(int i9, int i10, boolean z9) {
        java.util.Set set;
        java.util.Set set2;
        java.util.Set set3;
        if (z9) {
            return com.facebook.FacebookRequestError.a.f14123c;
        }
        java.util.Map map = this.f29571a;
        if (map != null && map.containsKey(java.lang.Integer.valueOf(i9)) && ((set3 = (java.util.Set) this.f29571a.get(java.lang.Integer.valueOf(i9))) == null || set3.contains(java.lang.Integer.valueOf(i10)))) {
            return com.facebook.FacebookRequestError.a.f14122b;
        }
        java.util.Map map2 = this.f29573c;
        if (map2 != null && map2.containsKey(java.lang.Integer.valueOf(i9)) && ((set2 = (java.util.Set) this.f29573c.get(java.lang.Integer.valueOf(i9))) == null || set2.contains(java.lang.Integer.valueOf(i10)))) {
            return com.facebook.FacebookRequestError.a.f14121a;
        }
        java.util.Map map3 = this.f29572b;
        return (map3 != null && map3.containsKey(java.lang.Integer.valueOf(i9)) && ((set = (java.util.Set) this.f29572b.get(java.lang.Integer.valueOf(i9))) == null || set.contains(java.lang.Integer.valueOf(i10)))) ? com.facebook.FacebookRequestError.a.f14123c : com.facebook.FacebookRequestError.a.f14122b;
    }

    public final java.lang.String d(com.facebook.FacebookRequestError.a aVar) {
        int i9 = aVar == null ? -1 : n2.C3002o.b.f29577a[aVar.ordinal()];
        if (i9 == 1) {
            return this.f29574d;
        }
        if (i9 == 2) {
            return this.f29576f;
        }
        if (i9 != 3) {
            return null;
        }
        return this.f29575e;
    }
}
