package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class Objects {
    public static boolean equals(java.lang.Object obj, java.lang.Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int hashCode(java.lang.Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static int hash(java.lang.Object... objArr) {
        return java.util.Arrays.hashCode(objArr);
    }

    public static java.lang.String toString(java.lang.Object obj) {
        return java.lang.String.valueOf(obj);
    }

    public static java.lang.String toString(java.lang.Object obj, java.lang.String str) {
        return obj != null ? obj.toString() : str;
    }

    public static <T> T requireNonNull(T t9) {
        t9.getClass();
        return t9;
    }

    public static <T> T requireNonNull(T t9, java.lang.String str) {
        if (t9 != null) {
            return t9;
        }
        throw new java.lang.NullPointerException(str);
    }
}
