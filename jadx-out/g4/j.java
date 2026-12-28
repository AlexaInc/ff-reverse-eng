package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {
    public static int a(int i9, int i10, java.lang.String str) {
        java.lang.String a9;
        if (i9 >= 0 && i9 < i10) {
            return i9;
        }
        if (i9 < 0) {
            a9 = g4.k.a("%s (%s) must not be negative", "index", java.lang.Integer.valueOf(i9));
        } else {
            if (i10 < 0) {
                throw new java.lang.IllegalArgumentException("negative size: " + i10);
            }
            a9 = g4.k.a("%s (%s) must be less than size (%s)", "index", java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
        }
        throw new java.lang.IndexOutOfBoundsException(a9);
    }

    public static int b(int i9, int i10, java.lang.String str) {
        if (i9 < 0 || i9 > i10) {
            throw new java.lang.IndexOutOfBoundsException(f(i9, i10, "index"));
        }
        return i9;
    }

    public static void c(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    public static void d(boolean z9, java.lang.String str, char c9) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(g4.k.a(str, java.lang.Character.valueOf(c9)));
        }
    }

    public static void e(int i9, int i10, int i11) {
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            throw new java.lang.IndexOutOfBoundsException((i9 < 0 || i9 > i11) ? f(i9, i11, "start index") : (i10 < 0 || i10 > i11) ? f(i10, i11, "end index") : g4.k.a("end index (%s) must not be less than start index (%s)", java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i9)));
        }
    }

    private static java.lang.String f(int i9, int i10, java.lang.String str) {
        if (i9 < 0) {
            return g4.k.a("%s (%s) must not be negative", str, java.lang.Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return g4.k.a("%s (%s) must not be greater than size (%s)", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
        }
        throw new java.lang.IllegalArgumentException("negative size: " + i10);
    }
}
