package n2;

/* renamed from: n2.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2991d {

    /* renamed from: a, reason: collision with root package name */
    public static final n2.C2991d f29524a = new n2.C2991d();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Map f29525b;

    /* renamed from: n2.d$a */
    public static final class a implements n2.C2991d.h {
        a() {
        }

        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            bundle.putBoolean(key, ((java.lang.Boolean) value).booleanValue());
        }
    }

    /* renamed from: n2.d$b */
    public static final class b implements n2.C2991d.h {
        b() {
        }

        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            bundle.putInt(key, ((java.lang.Integer) value).intValue());
        }
    }

    /* renamed from: n2.d$c */
    public static final class c implements n2.C2991d.h {
        c() {
        }

        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            bundle.putLong(key, ((java.lang.Long) value).longValue());
        }
    }

    /* renamed from: n2.d$d, reason: collision with other inner class name */
    public static final class C0359d implements n2.C2991d.h {
        C0359d() {
        }

        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            bundle.putDouble(key, ((java.lang.Double) value).doubleValue());
        }
    }

    /* renamed from: n2.d$e */
    public static final class e implements n2.C2991d.h {
        e() {
        }

        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            bundle.putString(key, (java.lang.String) value);
        }
    }

    /* renamed from: n2.d$f */
    public static final class f implements n2.C2991d.h {
        f() {
        }

        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            throw new java.lang.IllegalArgumentException("Unexpected type from JSON");
        }
    }

    /* renamed from: n2.d$g */
    public static final class g implements n2.C2991d.h {
        g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // n2.C2991d.h
        public void a(android.os.Bundle bundle, java.lang.String key, java.lang.Object value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            org.json.JSONArray jSONArray = (org.json.JSONArray) value;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (jSONArray.length() == 0) {
                bundle.putStringArrayList(key, arrayList);
                return;
            }
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                java.lang.Object obj = jSONArray.get(i9);
                if (!(obj instanceof java.lang.String)) {
                    throw new java.lang.IllegalArgumentException("Unexpected type in an array: " + obj.getClass());
                }
                arrayList.add(obj);
            }
            bundle.putStringArrayList(key, arrayList);
        }
    }

    /* renamed from: n2.d$h */
    public interface h {
        void a(android.os.Bundle bundle, java.lang.String str, java.lang.Object obj);
    }

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f29525b = hashMap;
        hashMap.put(java.lang.Boolean.class, new n2.C2991d.a());
        hashMap.put(java.lang.Integer.class, new n2.C2991d.b());
        hashMap.put(java.lang.Long.class, new n2.C2991d.c());
        hashMap.put(java.lang.Double.class, new n2.C2991d.C0359d());
        hashMap.put(java.lang.String.class, new n2.C2991d.e());
        hashMap.put(java.lang.String[].class, new n2.C2991d.f());
        hashMap.put(org.json.JSONArray.class, new n2.C2991d.g());
    }

    private C2991d() {
    }

    public static final android.os.Bundle a(org.json.JSONObject jsonObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        android.os.Bundle bundle = new android.os.Bundle();
        java.util.Iterator<java.lang.String> keys = jsonObject.keys();
        while (keys.hasNext()) {
            java.lang.String next = keys.next();
            java.lang.Object obj = jsonObject.get(next);
            if (obj != org.json.JSONObject.NULL) {
                if (obj instanceof org.json.JSONObject) {
                    bundle.putBundle(next, a((org.json.JSONObject) obj));
                } else {
                    n2.C2991d.h hVar = (n2.C2991d.h) f29525b.get(obj.getClass());
                    if (hVar == null) {
                        throw new java.lang.IllegalArgumentException("Unsupported type: " + obj.getClass());
                    }
                    kotlin.jvm.internal.Intrinsics.c(next);
                    kotlin.jvm.internal.Intrinsics.c(obj);
                    hVar.a(bundle, next, obj);
                }
            }
        }
        return bundle;
    }
}
