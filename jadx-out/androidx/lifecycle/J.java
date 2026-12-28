package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class J {

    /* renamed from: f, reason: collision with root package name */
    public static final androidx.lifecycle.J.a f10237f = new androidx.lifecycle.J.a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.Class[] f10238g = {java.lang.Boolean.TYPE, boolean[].class, java.lang.Double.TYPE, double[].class, java.lang.Integer.TYPE, int[].class, java.lang.Long.TYPE, long[].class, java.lang.String.class, java.lang.String[].class, android.os.Binder.class, android.os.Bundle.class, java.lang.Byte.TYPE, byte[].class, java.lang.Character.TYPE, char[].class, java.lang.CharSequence.class, java.lang.CharSequence[].class, java.util.ArrayList.class, java.lang.Float.TYPE, float[].class, android.os.Parcelable.class, android.os.Parcelable[].class, java.io.Serializable.class, java.lang.Short.TYPE, short[].class, android.util.SparseArray.class, android.util.Size.class, android.util.SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f10239a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f10240b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f10241c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f10242d;

    /* renamed from: e, reason: collision with root package name */
    private final F0.d.c f10243e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.lifecycle.J a(android.os.Bundle bundle, android.os.Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new androidx.lifecycle.J();
                }
                java.util.HashMap hashMap = new java.util.HashMap();
                for (java.lang.String key : bundle2.keySet()) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "key");
                    hashMap.put(key, bundle2.get(key));
                }
                return new androidx.lifecycle.J(hashMap);
            }
            java.lang.ClassLoader classLoader = androidx.lifecycle.J.class.getClassLoader();
            kotlin.jvm.internal.Intrinsics.c(classLoader);
            bundle.setClassLoader(classLoader);
            java.util.ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            java.util.ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new java.lang.IllegalStateException("Invalid bundle passed as restored state");
            }
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                java.lang.Object obj = parcelableArrayList.get(i9);
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((java.lang.String) obj, parcelableArrayList2.get(i9));
            }
            return new androidx.lifecycle.J(linkedHashMap);
        }

        public final boolean b(java.lang.Object obj) {
            if (obj == null) {
                return true;
            }
            for (java.lang.Class cls : androidx.lifecycle.J.f10238g) {
                kotlin.jvm.internal.Intrinsics.c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public J(java.util.Map initialState) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initialState, "initialState");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.f10239a = linkedHashMap;
        this.f10240b = new java.util.LinkedHashMap();
        this.f10241c = new java.util.LinkedHashMap();
        this.f10242d = new java.util.LinkedHashMap();
        this.f10243e = new F0.d.c() { // from class: androidx.lifecycle.I
            @Override // F0.d.c
            public final android.os.Bundle a() {
                android.os.Bundle d9;
                d9 = androidx.lifecycle.J.d(androidx.lifecycle.J.this);
                return d9;
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.os.Bundle d(androidx.lifecycle.J this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (java.util.Map.Entry entry : kotlin.collections.F.t(this$0.f10240b).entrySet()) {
            this$0.e((java.lang.String) entry.getKey(), ((F0.d.c) entry.getValue()).a());
        }
        java.util.Set<java.lang.String> keySet = this$0.f10239a.keySet();
        java.util.ArrayList arrayList = new java.util.ArrayList(keySet.size());
        java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList.size());
        for (java.lang.String str : keySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f10239a.get(str));
        }
        return R.c.a(s7.AbstractC3248u.a("keys", arrayList), s7.AbstractC3248u.a("values", arrayList2));
    }

    public final F0.d.c c() {
        return this.f10243e;
    }

    public final void e(java.lang.String key, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        if (!f10237f.b(obj)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("Can't put value with type ");
            kotlin.jvm.internal.Intrinsics.c(obj);
            sb.append(obj.getClass());
            sb.append(" into saved state");
            throw new java.lang.IllegalArgumentException(sb.toString());
        }
        java.lang.Object obj2 = this.f10241c.get(key);
        androidx.lifecycle.A a9 = obj2 instanceof androidx.lifecycle.A ? (androidx.lifecycle.A) obj2 : null;
        if (a9 != null) {
            a9.o(obj);
        } else {
            this.f10239a.put(key, obj);
        }
        R7.r rVar = (R7.r) this.f10242d.get(key);
        if (rVar == null) {
            return;
        }
        rVar.setValue(obj);
    }

    public J() {
        this.f10239a = new java.util.LinkedHashMap();
        this.f10240b = new java.util.LinkedHashMap();
        this.f10241c = new java.util.LinkedHashMap();
        this.f10242d = new java.util.LinkedHashMap();
        this.f10243e = new F0.d.c() { // from class: androidx.lifecycle.I
            @Override // F0.d.c
            public final android.os.Bundle a() {
                android.os.Bundle d9;
                d9 = androidx.lifecycle.J.d(androidx.lifecycle.J.this);
                return d9;
            }
        };
    }
}
