package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n {
    public static void a(java.lang.Object obj, java.lang.Class cls) {
        if (obj == null) {
            throw new java.lang.IllegalStateException(java.lang.String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }
}
