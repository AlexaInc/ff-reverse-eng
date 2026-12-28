package T;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Method f4269a;

    /* renamed from: T.a$a, reason: collision with other inner class name */
    private static class C0088a {
        static int a(int i9) {
            return android.telephony.SubscriptionManager.getSlotIndex(i9);
        }
    }

    public static int a(int i9) {
        if (i9 == -1) {
            return -1;
        }
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            return T.a.C0088a.a(i9);
        }
        try {
            if (f4269a == null) {
                java.lang.Class<?> cls = java.lang.Integer.TYPE;
                if (i10 >= 26) {
                    f4269a = androidx.core.content.c.a().getDeclaredMethod("getSlotIndex", cls);
                } else {
                    f4269a = androidx.core.content.c.a().getDeclaredMethod("getSlotId", cls);
                }
                f4269a.setAccessible(true);
            }
            java.lang.Integer num = (java.lang.Integer) f4269a.invoke(null, java.lang.Integer.valueOf(i9));
            if (num != null) {
                return num.intValue();
            }
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused) {
        }
        return -1;
    }
}
