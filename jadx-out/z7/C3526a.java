package z7;

/* renamed from: z7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3526a {

    /* renamed from: z7.a$a, reason: collision with other inner class name */
    private static final class C0430a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final z7.C3526a.C0430a f33101a = new z7.C3526a.C0430a();

        /* renamed from: b, reason: collision with root package name */
        public static final java.lang.reflect.Method f33102b;

        /* renamed from: c, reason: collision with root package name */
        public static final java.lang.reflect.Method f33103c;

        static {
            java.lang.reflect.Method method;
            java.lang.reflect.Method method2;
            java.lang.reflect.Method[] methods = java.lang.Throwable.class.getMethods();
            kotlin.jvm.internal.Intrinsics.c(methods);
            int length = methods.length;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (kotlin.jvm.internal.Intrinsics.a(method2.getName(), "addSuppressed")) {
                    java.lang.Class<?>[] parameterTypes = method2.getParameterTypes();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (kotlin.jvm.internal.Intrinsics.a(kotlin.collections.AbstractC2701j.N(parameterTypes), java.lang.Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f33102b = method2;
            int length2 = methods.length;
            while (true) {
                if (i9 >= length2) {
                    break;
                }
                java.lang.reflect.Method method3 = methods[i9];
                if (kotlin.jvm.internal.Intrinsics.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i9++;
            }
            f33103c = method;
        }

        private C0430a() {
        }
    }

    public void a(java.lang.Throwable cause, java.lang.Throwable exception) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cause, "cause");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(exception, "exception");
        java.lang.reflect.Method method = z7.C3526a.C0430a.f33102b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public kotlin.random.c b() {
        return new kotlin.random.b();
    }
}
