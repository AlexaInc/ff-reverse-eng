package V;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {
    public static void a(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    public static void b(boolean z9, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.valueOf(obj));
        }
    }

    public static int c(int i9, int i10, int i11, java.lang.String str) {
        if (i9 < i10) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.US, "%s is out of range of [%d, %d] (too low)", str, java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11)));
        }
        if (i9 <= i11) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.US, "%s is out of range of [%d, %d] (too high)", str, java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11)));
    }

    public static int d(int i9) {
        if (i9 >= 0) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException();
    }

    public static int e(int i9, java.lang.String str) {
        if (i9 >= 0) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException(str);
    }

    public static int f(int i9, int i10) {
        if ((i9 & i10) == i9) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException("Requested flags 0x" + java.lang.Integer.toHexString(i9) + ", but only 0x" + java.lang.Integer.toHexString(i10) + " are allowed");
    }

    public static java.lang.Object g(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    public static java.lang.Object h(java.lang.Object obj, java.lang.Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(java.lang.String.valueOf(obj2));
    }

    public static void i(boolean z9, java.lang.String str) {
        if (!z9) {
            throw new java.lang.IllegalStateException(str);
        }
    }
}
