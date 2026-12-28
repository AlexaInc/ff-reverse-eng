package z2;

/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3498b {

    /* renamed from: a, reason: collision with root package name */
    public static final z2.C3498b f33007a = new z2.C3498b();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.HashMap f33008b = kotlin.collections.F.k(s7.AbstractC3248u.a(java.lang.String.class, new z2.C3498b.a()), s7.AbstractC3248u.a(java.lang.String[].class, new z2.C3498b.C0429b()), s7.AbstractC3248u.a(org.json.JSONArray.class, new z2.C3498b.c()));

    /* renamed from: z2.b$a */
    public static final class a implements z2.C3498b.d {
        a() {
        }

        @Override // z2.C3498b.d
        public void a(org.json.JSONObject json, java.lang.String key, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            json.put(key, obj);
        }
    }

    /* renamed from: z2.b$b, reason: collision with other inner class name */
    public static final class C0429b implements z2.C3498b.d {
        C0429b() {
        }

        @Override // z2.C3498b.d
        public void a(org.json.JSONObject json, java.lang.String key, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            org.json.JSONArray jSONArray = new org.json.JSONArray();
            kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
            for (java.lang.String str : (java.lang.String[]) obj) {
                jSONArray.put(str);
            }
            json.put(key, jSONArray);
        }
    }

    /* renamed from: z2.b$c */
    public static final class c implements z2.C3498b.d {
        c() {
        }

        @Override // z2.C3498b.d
        public void a(org.json.JSONObject json, java.lang.String key, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            throw new java.lang.IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    /* renamed from: z2.b$d */
    private interface d {
        void a(org.json.JSONObject jSONObject, java.lang.String str, java.lang.Object obj);
    }

    private C3498b() {
    }

    public static final org.json.JSONObject a(com.facebook.share.model.CameraEffectArguments cameraEffectArguments) {
        if (cameraEffectArguments == null) {
            return null;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        for (java.lang.String str : cameraEffectArguments.m()) {
            java.lang.Object l9 = cameraEffectArguments.l(str);
            if (l9 != null) {
                z2.C3498b.d dVar = (z2.C3498b.d) f33008b.get(l9.getClass());
                if (dVar == null) {
                    throw new java.lang.IllegalArgumentException("Unsupported type: " + l9.getClass());
                }
                dVar.a(jSONObject, str, l9);
            }
        }
        return jSONObject;
    }
}
