package d3;

/* renamed from: d3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1899d {
    public static void a(java.lang.Object obj, java.lang.Class cls) {
        if (obj != null) {
            return;
        }
        throw new java.lang.IllegalStateException(cls.getCanonicalName() + " must be set");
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

    public static java.lang.Object d(java.lang.Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
