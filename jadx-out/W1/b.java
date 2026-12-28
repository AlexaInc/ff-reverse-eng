package W1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final W1.b.a f5388e = new W1.b.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5389a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f5390b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f5391c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f5392d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(org.json.JSONObject component) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(component, "component");
        java.lang.String string = component.getString("name");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f5389a = string;
        java.lang.String optString = component.optString("value");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        this.f5390b = optString;
        java.lang.String optString2 = component.optString("path_type", "absolute");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        this.f5392d = optString2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        org.json.JSONArray optJSONArray = component.optJSONArray("path");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                org.json.JSONObject jSONObject = optJSONArray.getJSONObject(i9);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                arrayList.add(new W1.c(jSONObject));
            }
        }
        this.f5391c = arrayList;
    }

    public final java.lang.String a() {
        return this.f5389a;
    }

    public final java.util.List b() {
        return this.f5391c;
    }

    public final java.lang.String c() {
        return this.f5392d;
    }

    public final java.lang.String d() {
        return this.f5390b;
    }
}
