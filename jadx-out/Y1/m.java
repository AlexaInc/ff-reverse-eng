package Y1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final Y1.m f5836a = new Y1.m();

    private m() {
    }

    public static final java.lang.Class a(java.lang.String className) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(className, "className");
        try {
            return java.lang.Class.forName(className);
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }

    public static final java.lang.Class b(android.content.Context context, java.lang.String className) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(className, "className");
        try {
            return context.getClassLoader().loadClass(className);
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }

    public static final java.lang.reflect.Method c(java.lang.Class clazz, java.lang.String methodName, java.lang.Class... args) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clazz, "clazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(methodName, "methodName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        try {
            return clazz.getDeclaredMethod(methodName, (java.lang.Class[]) java.util.Arrays.copyOf(args, args.length));
        } catch (java.lang.NoSuchMethodException unused) {
            return null;
        }
    }

    public static final java.lang.reflect.Method d(java.lang.Class clazz, java.lang.String methodName, java.lang.Class... args) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clazz, "clazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(methodName, "methodName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        try {
            return clazz.getMethod(methodName, (java.lang.Class[]) java.util.Arrays.copyOf(args, args.length));
        } catch (java.lang.NoSuchMethodException unused) {
            return null;
        }
    }

    public static final java.lang.Object e(java.lang.Class clazz, java.lang.reflect.Method method, java.lang.Object obj, java.lang.Object... args) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clazz, "clazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        if (obj != null) {
            obj = clazz.cast(obj);
        }
        try {
            return method.invoke(obj, java.util.Arrays.copyOf(args, args.length));
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }
}
