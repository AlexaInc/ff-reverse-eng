package T;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Method f4270a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Method f4271b;

    private static class a {
        static java.lang.String a(android.telephony.TelephonyManager telephonyManager, int i9) {
            return telephonyManager.getDeviceId(i9);
        }
    }

    /* renamed from: T.b$b, reason: collision with other inner class name */
    private static class C0089b {
        static java.lang.String a(android.telephony.TelephonyManager telephonyManager) {
            return telephonyManager.getImei();
        }
    }

    private static class c {
        static int a(android.telephony.TelephonyManager telephonyManager) {
            return telephonyManager.getSubscriptionId();
        }
    }

    public static java.lang.String a(android.telephony.TelephonyManager telephonyManager) {
        int b9;
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            return T.b.C0089b.a(telephonyManager);
        }
        if (i9 < 22 || (b9 = b(telephonyManager)) == Integer.MAX_VALUE || b9 == -1) {
            return telephonyManager.getDeviceId();
        }
        int a9 = T.a.a(b9);
        if (i9 >= 23) {
            return T.b.a.a(telephonyManager, a9);
        }
        try {
            if (f4270a == null) {
                java.lang.reflect.Method declaredMethod = android.telephony.TelephonyManager.class.getDeclaredMethod("getDeviceId", java.lang.Integer.TYPE);
                f4270a = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return (java.lang.String) f4270a.invoke(telephonyManager, java.lang.Integer.valueOf(a9));
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }

    public static int b(android.telephony.TelephonyManager telephonyManager) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            return T.b.c.a(telephonyManager);
        }
        if (i9 < 22) {
            return com.google.protobuf.Reader.READ_DONE;
        }
        try {
            if (f4271b == null) {
                java.lang.reflect.Method declaredMethod = android.telephony.TelephonyManager.class.getDeclaredMethod("getSubId", null);
                f4271b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            java.lang.Integer num = (java.lang.Integer) f4271b.invoke(telephonyManager, null);
            return (num == null || num.intValue() == -1) ? com.google.protobuf.Reader.READ_DONE : num.intValue();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused) {
            return com.google.protobuf.Reader.READ_DONE;
        }
    }
}
