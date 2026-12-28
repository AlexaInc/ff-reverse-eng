package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s {
    public static void a(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalStateException();
        }
    }

    public static int b(int i9, int i10, java.lang.String str) {
        java.lang.String a9;
        if (i9 >= 0 && i9 < i10) {
            return i9;
        }
        if (i9 < 0) {
            a9 = f4.t.a("%s (%s) must not be negative", "index", java.lang.Integer.valueOf(i9));
        } else {
            if (i10 < 0) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i10).length() + 15);
                sb.append("negative size: ");
                sb.append(i10);
                throw new java.lang.IllegalArgumentException(sb.toString());
            }
            a9 = f4.t.a("%s (%s) must be less than size (%s)", "index", java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
        }
        throw new java.lang.IndexOutOfBoundsException(a9);
    }

    public static int c(int i9, int i10, java.lang.String str) {
        if (i9 < 0 || i9 > i10) {
            throw new java.lang.IndexOutOfBoundsException(e(i9, i10, "index"));
        }
        return i9;
    }

    public static void d(int i9, int i10, int i11) {
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            throw new java.lang.IndexOutOfBoundsException((i9 < 0 || i9 > i11) ? e(i9, i11, "start index") : (i10 < 0 || i10 > i11) ? e(i10, i11, "end index") : f4.t.a("end index (%s) must not be less than start index (%s)", java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i9)));
        }
    }

    private static java.lang.String e(int i9, int i10, java.lang.String str) {
        if (i9 < 0) {
            return f4.t.a("%s (%s) must not be negative", str, java.lang.Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return f4.t.a("%s (%s) must not be greater than size (%s)", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i10).length() + 15);
        sb.append("negative size: ");
        sb.append(i10);
        throw new java.lang.IllegalArgumentException(sb.toString());
    }
}
