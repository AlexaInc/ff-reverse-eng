package V4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class n {
    public static void a(Object obj, Class cls) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }
}
