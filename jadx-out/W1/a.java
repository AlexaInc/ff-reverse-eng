package W1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: j, reason: collision with root package name */
    public static final W1.a.b f5369j = new W1.a.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5370a;

    /* renamed from: b, reason: collision with root package name */
    private final W1.a.c f5371b;

    /* renamed from: c, reason: collision with root package name */
    private final W1.a.EnumC0118a f5372c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f5373d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f5374e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f5375f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f5376g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f5377h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f5378i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: W1.a$a, reason: collision with other inner class name */
    public static final class EnumC0118a {

        /* renamed from: a, reason: collision with root package name */
        public static final W1.a.EnumC0118a f5379a = new W1.a.EnumC0118a("CLICK", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final W1.a.EnumC0118a f5380b = new W1.a.EnumC0118a("SELECTED", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final W1.a.EnumC0118a f5381c = new W1.a.EnumC0118a("TEXT_CHANGED", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ W1.a.EnumC0118a[] f5382d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f5383e;

        static {
            W1.a.EnumC0118a[] a9 = a();
            f5382d = a9;
            f5383e = y7.AbstractC3489b.a(a9);
        }

        private EnumC0118a(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ W1.a.EnumC0118a[] a() {
            return new W1.a.EnumC0118a[]{f5379a, f5380b, f5381c};
        }

        public static W1.a.EnumC0118a valueOf(java.lang.String str) {
            return (W1.a.EnumC0118a) java.lang.Enum.valueOf(W1.a.EnumC0118a.class, str);
        }

        public static W1.a.EnumC0118a[] values() {
            return (W1.a.EnumC0118a[]) f5382d.clone();
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W1.a a(org.json.JSONObject mapping) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
            java.lang.String string = mapping.getString("event_name");
            java.lang.String string2 = mapping.getString("method");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            java.util.Locale ENGLISH = java.util.Locale.ENGLISH;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            java.lang.String upperCase = string2.toUpperCase(ENGLISH);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            W1.a.c valueOf = W1.a.c.valueOf(upperCase);
            java.lang.String string3 = mapping.getString("event_type");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            java.lang.String upperCase2 = string3.toUpperCase(ENGLISH);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            W1.a.EnumC0118a valueOf2 = W1.a.EnumC0118a.valueOf(upperCase2);
            java.lang.String string4 = mapping.getString("app_version");
            org.json.JSONArray jSONArray = mapping.getJSONArray("path");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i9);
                kotlin.jvm.internal.Intrinsics.c(jSONObject);
                arrayList.add(new W1.c(jSONObject));
            }
            java.lang.String optString = mapping.optString("path_type", "absolute");
            org.json.JSONArray optJSONArray = mapping.optJSONArray("parameters");
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            if (optJSONArray != null) {
                int length2 = optJSONArray.length();
                for (int i10 = 0; i10 < length2; i10++) {
                    org.json.JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                    kotlin.jvm.internal.Intrinsics.c(jSONObject2);
                    arrayList2.add(new W1.b(jSONObject2));
                }
            }
            java.lang.String optString2 = mapping.optString("component_id");
            java.lang.String optString3 = mapping.optString("activity_name");
            kotlin.jvm.internal.Intrinsics.c(string);
            kotlin.jvm.internal.Intrinsics.c(string4);
            kotlin.jvm.internal.Intrinsics.c(optString2);
            kotlin.jvm.internal.Intrinsics.c(optString);
            kotlin.jvm.internal.Intrinsics.c(optString3);
            return new W1.a(string, valueOf, valueOf2, string4, arrayList, arrayList2, optString2, optString, optString3);
        }

        public final java.util.List b(org.json.JSONArray jSONArray) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (jSONArray != null) {
                try {
                    int length = jSONArray.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        org.json.JSONObject jSONObject = jSONArray.getJSONObject(i9);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                        arrayList.add(a(jSONObject));
                    }
                } catch (java.lang.IllegalArgumentException | org.json.JSONException unused) {
                }
            }
            return arrayList;
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final W1.a.c f5384a = new W1.a.c("MANUAL", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final W1.a.c f5385b = new W1.a.c("INFERENCE", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ W1.a.c[] f5386c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f5387d;

        static {
            W1.a.c[] a9 = a();
            f5386c = a9;
            f5387d = y7.AbstractC3489b.a(a9);
        }

        private c(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ W1.a.c[] a() {
            return new W1.a.c[]{f5384a, f5385b};
        }

        public static W1.a.c valueOf(java.lang.String str) {
            return (W1.a.c) java.lang.Enum.valueOf(W1.a.c.class, str);
        }

        public static W1.a.c[] values() {
            return (W1.a.c[]) f5386c.clone();
        }
    }

    public a(java.lang.String eventName, W1.a.c method, W1.a.EnumC0118a type, java.lang.String appVersion, java.util.List path, java.util.List parameters, java.lang.String componentId, java.lang.String pathType, java.lang.String activityName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eventName, "eventName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "parameters");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(componentId, "componentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pathType, "pathType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.f5370a = eventName;
        this.f5371b = method;
        this.f5372c = type;
        this.f5373d = appVersion;
        this.f5374e = path;
        this.f5375f = parameters;
        this.f5376g = componentId;
        this.f5377h = pathType;
        this.f5378i = activityName;
    }

    public final java.lang.String a() {
        return this.f5378i;
    }

    public final java.lang.String b() {
        return this.f5370a;
    }

    public final java.util.List c() {
        java.util.List unmodifiableList = j$.util.DesugarCollections.unmodifiableList(this.f5375f);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }

    public final java.util.List d() {
        java.util.List unmodifiableList = j$.util.DesugarCollections.unmodifiableList(this.f5374e);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }
}
