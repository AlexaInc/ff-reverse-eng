package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final k8.j.a f27318d = new k8.j.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.reflect.Method f27319a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.reflect.Method f27320b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.reflect.Method f27321c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k8.j a() {
            java.lang.reflect.Method method;
            java.lang.reflect.Method method2;
            java.lang.reflect.Method method3 = null;
            try {
                java.lang.Class<?> cls = java.lang.Class.forName("dalvik.system.CloseGuard");
                java.lang.reflect.Method method4 = cls.getMethod("get", null);
                method2 = cls.getMethod("open", java.lang.String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (java.lang.Exception unused) {
                method = null;
                method2 = null;
            }
            return new k8.j(method3, method2, method);
        }

        private a() {
        }
    }

    public j(java.lang.reflect.Method method, java.lang.reflect.Method method2, java.lang.reflect.Method method3) {
        this.f27319a = method;
        this.f27320b = method2;
        this.f27321c = method3;
    }

    public final java.lang.Object a(java.lang.String closer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(closer, "closer");
        java.lang.reflect.Method method = this.f27319a;
        if (method != null) {
            try {
                java.lang.Object invoke = method.invoke(null, null);
                java.lang.reflect.Method method2 = this.f27320b;
                kotlin.jvm.internal.Intrinsics.c(method2);
                method2.invoke(invoke, closer);
                return invoke;
            } catch (java.lang.Exception unused) {
            }
        }
        return null;
    }

    public final boolean b(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            java.lang.reflect.Method method = this.f27321c;
            kotlin.jvm.internal.Intrinsics.c(method);
            method.invoke(obj, null);
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }
}
