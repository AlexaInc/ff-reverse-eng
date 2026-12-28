package kotlin.jvm.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a {
    public static java.util.List a(java.lang.Object obj) {
        if ((obj instanceof H7.a) && !(obj instanceof H7.b)) {
            k(obj, "kotlin.collections.MutableList");
        }
        return d(obj);
    }

    public static java.util.Map b(java.lang.Object obj) {
        if ((obj instanceof H7.a) && !(obj instanceof H7.c)) {
            k(obj, "kotlin.collections.MutableMap");
        }
        return e(obj);
    }

    public static java.lang.Object c(java.lang.Object obj, int i9) {
        if (obj != null && !g(obj, i9)) {
            k(obj, "kotlin.jvm.functions.Function" + i9);
        }
        return obj;
    }

    public static java.util.List d(java.lang.Object obj) {
        try {
            return (java.util.List) obj;
        } catch (java.lang.ClassCastException e9) {
            throw j(e9);
        }
    }

    public static java.util.Map e(java.lang.Object obj) {
        try {
            return (java.util.Map) obj;
        } catch (java.lang.ClassCastException e9) {
            throw j(e9);
        }
    }

    public static int f(java.lang.Object obj) {
        if (obj instanceof G7.i) {
            return ((G7.i) obj).getArity();
        }
        if (obj instanceof kotlin.jvm.functions.Function0) {
            return 0;
        }
        if (obj instanceof kotlin.jvm.functions.Function1) {
            return 1;
        }
        if (obj instanceof kotlin.jvm.functions.Function2) {
            return 2;
        }
        if (obj instanceof F7.n) {
            return 3;
        }
        if (obj instanceof F7.o) {
            return 4;
        }
        return obj instanceof F7.q ? 6 : -1;
    }

    public static boolean g(java.lang.Object obj, int i9) {
        return (obj instanceof s7.InterfaceC3230c) && f(obj) == i9;
    }

    public static boolean h(java.lang.Object obj) {
        if (obj instanceof java.util.Map) {
            return !(obj instanceof H7.a) || (obj instanceof H7.c);
        }
        return false;
    }

    private static java.lang.Throwable i(java.lang.Throwable th) {
        return kotlin.jvm.internal.Intrinsics.j(th, kotlin.jvm.internal.a.class.getName());
    }

    public static java.lang.ClassCastException j(java.lang.ClassCastException classCastException) {
        throw ((java.lang.ClassCastException) i(classCastException));
    }

    public static void k(java.lang.Object obj, java.lang.String str) {
        l((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void l(java.lang.String str) {
        throw j(new java.lang.ClassCastException(str));
    }
}
