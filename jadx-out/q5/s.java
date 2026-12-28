package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class s {
    public static void a(boolean z9, java.lang.String str) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static java.lang.Object b(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    public static java.lang.Object c(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(str);
    }

    public static void d(boolean z9, java.lang.String str) {
        if (!z9) {
            throw new java.lang.IllegalStateException(str);
        }
    }
}
