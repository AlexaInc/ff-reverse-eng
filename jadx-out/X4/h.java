package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h {
    private static java.lang.String a(int i9, int i10, java.lang.String str) {
        if (i9 < 0) {
            return X4.j.a("%s (%s) must not be negative", str, java.lang.Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return X4.j.a("%s (%s) must be less than size (%s)", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i10);
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    private static java.lang.String b(int i9, int i10, java.lang.String str) {
        if (i9 < 0) {
            return X4.j.a("%s (%s) must not be negative", str, java.lang.Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return X4.j.a("%s (%s) must not be greater than size (%s)", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i10);
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    private static java.lang.String c(int i9, int i10, int i11) {
        return (i9 < 0 || i9 > i11) ? b(i9, i11, "start index") : (i10 < 0 || i10 > i11) ? b(i10, i11, "end index") : X4.j.a("end index (%s) must not be less than start index (%s)", java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i9));
    }

    public static void d(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    public static void e(boolean z9, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.valueOf(obj));
        }
    }

    public static int f(int i9, int i10) {
        return g(i9, i10, "index");
    }

    public static int g(int i9, int i10, java.lang.String str) {
        if (i9 < 0 || i9 >= i10) {
            throw new java.lang.IndexOutOfBoundsException(a(i9, i10, str));
        }
        return i9;
    }

    public static java.lang.Object h(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    public static java.lang.Object i(java.lang.Object obj, java.lang.Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(java.lang.String.valueOf(obj2));
    }

    public static int j(int i9, int i10) {
        return k(i9, i10, "index");
    }

    public static int k(int i9, int i10, java.lang.String str) {
        if (i9 < 0 || i9 > i10) {
            throw new java.lang.IndexOutOfBoundsException(b(i9, i10, str));
        }
        return i9;
    }

    public static void l(int i9, int i10, int i11) {
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            throw new java.lang.IndexOutOfBoundsException(c(i9, i10, i11));
        }
    }

    public static void m(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalStateException();
        }
    }

    public static void n(boolean z9, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalStateException(java.lang.String.valueOf(obj));
        }
    }

    public static void o(boolean z9, java.lang.String str, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalStateException(X4.j.a(str, obj));
        }
    }
}
