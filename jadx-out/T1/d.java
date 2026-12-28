package T1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final T1.d.a f4290d = new T1.d.a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Set f4291e = new java.util.concurrent.CopyOnWriteArraySet();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4292a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4293b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f4294c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(org.json.JSONObject jSONObject) {
            java.util.Iterator<java.lang.String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                java.lang.String next = keys.next();
                org.json.JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject != null) {
                    java.lang.String optString = optJSONObject.optString("k");
                    java.lang.String optString2 = optJSONObject.optString("v");
                    kotlin.jvm.internal.Intrinsics.c(optString);
                    if (optString.length() != 0) {
                        java.util.Set set = T1.d.f4291e;
                        kotlin.jvm.internal.Intrinsics.c(next);
                        java.util.List split$default = kotlin.text.StringsKt.split$default(optString, new java.lang.String[]{","}, false, 0, 6, null);
                        kotlin.jvm.internal.Intrinsics.c(optString2);
                        set.add(new T1.d(next, split$default, optString2, null));
                    }
                }
            }
        }

        public final java.util.Set b() {
            java.util.HashSet hashSet = new java.util.HashSet();
            java.util.Iterator it = T1.d.f4291e.iterator();
            while (it.hasNext()) {
                hashSet.add(((T1.d) it.next()).c());
            }
            return hashSet;
        }

        public final java.util.Set c() {
            return new java.util.HashSet(T1.d.f4291e);
        }

        public final void d(java.lang.String rulesFromServer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rulesFromServer, "rulesFromServer");
            try {
                T1.d.f4291e.clear();
                a(new org.json.JSONObject(rulesFromServer));
            } catch (org.json.JSONException unused) {
            }
        }

        private a() {
        }
    }

    public /* synthetic */ d(java.lang.String str, java.util.List list, java.lang.String str2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    public final java.util.List b() {
        return new java.util.ArrayList(this.f4294c);
    }

    public final java.lang.String c() {
        return this.f4292a;
    }

    public final java.lang.String d() {
        return this.f4293b;
    }

    private d(java.lang.String str, java.util.List list, java.lang.String str2) {
        this.f4292a = str;
        this.f4293b = str2;
        this.f4294c = list;
    }
}
