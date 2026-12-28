package w6;

/* renamed from: w6.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3381d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f31991a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f31992b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f31993c;

    /* renamed from: d, reason: collision with root package name */
    private final w6.EnumC3380c f31994d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f31995e;

    public C3381d(java.lang.String name, java.lang.String description, java.lang.String creatorDisplayName, w6.EnumC3380c category, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(creatorDisplayName, "creatorDisplayName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(category, "category");
        this.f31991a = name;
        this.f31992b = description;
        this.f31993c = creatorDisplayName;
        this.f31994d = category;
        this.f31995e = z9;
        if (name.length() <= 0 || name.length() > 50) {
            throw new java.lang.IllegalArgumentException("String size needs to be less or equal to 50");
        }
        if (description.length() > 200) {
            throw new java.lang.IllegalArgumentException("String size needs to be less or equal to 200");
        }
        if (creatorDisplayName.length() <= 0 || creatorDisplayName.length() > 50) {
            throw new java.lang.IllegalArgumentException("String size needs to be less or equal to 50");
        }
    }

    public final java.lang.String a() {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("name", this.f31991a);
            jSONObject.put("description", this.f31992b);
            jSONObject.put("creatorDisplayName", this.f31993c);
            jSONObject.put("category", this.f31994d.b());
            jSONObject.put("allowSearch", this.f31995e);
            java.lang.String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "{\n        JSONObject().a…       }.toString()\n    }");
            return jSONObject2;
        } catch (org.json.JSONException unused) {
            return "{}";
        }
    }
}
