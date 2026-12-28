package Y1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l {

    /* renamed from: h, reason: collision with root package name */
    private static Y1.l f5828h;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f5830a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f5831b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.reflect.Method f5832c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.reflect.Method f5833d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.reflect.Method f5834e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.reflect.Method f5835f;

    /* renamed from: g, reason: collision with root package name */
    public static final Y1.l.a f5827g = new Y1.l.a(null);

    /* renamed from: i, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f5829i = new java.util.concurrent.atomic.AtomicBoolean(false);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a() {
            java.lang.Class a9 = Y1.m.a("com.android.billingclient.api.SkuDetailsParams");
            java.lang.Class a10 = Y1.m.a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (a9 == null || a10 == null) {
                return;
            }
            java.lang.reflect.Method d9 = Y1.m.d(a9, "newBuilder", new java.lang.Class[0]);
            java.lang.reflect.Method d10 = Y1.m.d(a10, "setType", java.lang.String.class);
            java.lang.reflect.Method d11 = Y1.m.d(a10, "setSkusList", java.util.List.class);
            java.lang.reflect.Method d12 = Y1.m.d(a10, "build", new java.lang.Class[0]);
            if (d9 == null || d10 == null || d11 == null || d12 == null) {
                return;
            }
            Y1.l.f5828h = new Y1.l(a9, a10, d9, d10, d11, d12);
        }

        public final Y1.l b() {
            if (Y1.l.f5829i.get()) {
                return Y1.l.f5828h;
            }
            a();
            Y1.l.f5829i.set(true);
            return Y1.l.f5828h;
        }

        private a() {
        }
    }

    public l(java.lang.Class skuDetailsParamsClazz, java.lang.Class builderClazz, java.lang.reflect.Method newBuilderMethod, java.lang.reflect.Method setTypeMethod, java.lang.reflect.Method setSkusListMethod, java.lang.reflect.Method buildMethod) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builderClazz, "builderClazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newBuilderMethod, "newBuilderMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(setTypeMethod, "setTypeMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(setSkusListMethod, "setSkusListMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buildMethod, "buildMethod");
        this.f5830a = skuDetailsParamsClazz;
        this.f5831b = builderClazz;
        this.f5832c = newBuilderMethod;
        this.f5833d = setTypeMethod;
        this.f5834e = setSkusListMethod;
        this.f5835f = buildMethod;
    }

    public final java.lang.Object d(java.lang.String str, java.util.List list) {
        java.lang.Object e9;
        java.lang.Object e10;
        java.lang.Object e11 = Y1.m.e(this.f5830a, this.f5832c, null, new java.lang.Object[0]);
        if (e11 == null || (e9 = Y1.m.e(this.f5831b, this.f5833d, e11, str)) == null || (e10 = Y1.m.e(this.f5831b, this.f5834e, e9, list)) == null) {
            return null;
        }
        return Y1.m.e(this.f5831b, this.f5835f, e10, new java.lang.Object[0]);
    }

    public final java.lang.Class e() {
        return this.f5830a;
    }
}
