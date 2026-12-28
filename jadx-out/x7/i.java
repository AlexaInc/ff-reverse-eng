package x7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final x7.i f32766a = new x7.i();

    /* renamed from: b, reason: collision with root package name */
    private static final x7.i.a f32767b = new x7.i.a(null, null, null);

    /* renamed from: c, reason: collision with root package name */
    private static x7.i.a f32768c;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f32769a;

        /* renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Method f32770b;

        /* renamed from: c, reason: collision with root package name */
        public final java.lang.reflect.Method f32771c;

        public a(java.lang.reflect.Method method, java.lang.reflect.Method method2, java.lang.reflect.Method method3) {
            this.f32769a = method;
            this.f32770b = method2;
            this.f32771c = method3;
        }
    }

    private i() {
    }

    private final x7.i.a a(x7.AbstractC3459a abstractC3459a) {
        try {
            x7.i.a aVar = new x7.i.a(java.lang.Class.class.getDeclaredMethod("getModule", null), abstractC3459a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), abstractC3459a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f32768c = aVar;
            return aVar;
        } catch (java.lang.Exception unused) {
            x7.i.a aVar2 = f32767b;
            f32768c = aVar2;
            return aVar2;
        }
    }

    public final java.lang.String b(x7.AbstractC3459a continuation) {
        java.lang.reflect.Method method;
        java.lang.Object invoke;
        java.lang.reflect.Method method2;
        java.lang.Object invoke2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        x7.i.a aVar = f32768c;
        if (aVar == null) {
            aVar = a(continuation);
        }
        if (aVar != f32767b && (method = aVar.f32769a) != null && (invoke = method.invoke(continuation.getClass(), null)) != null && (method2 = aVar.f32770b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            java.lang.reflect.Method method3 = aVar.f32771c;
            java.lang.Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof java.lang.String) {
                return (java.lang.String) invoke3;
            }
        }
        return null;
    }
}
