package T;

import android.os.Build;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static Method f2479a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f2480b;

    private static class a {
        static String a(TelephonyManager telephonyManager, int i5) {
            return telephonyManager.getDeviceId(i5);
        }
    }

    /* renamed from: T.b$b, reason: collision with other inner class name */
    private static class C0051b {
        static String a(TelephonyManager telephonyManager) {
            return telephonyManager.getImei();
        }
    }

    private static class c {
        static int a(TelephonyManager telephonyManager) {
            return telephonyManager.getSubscriptionId();
        }
    }

    public static String a(TelephonyManager telephonyManager) {
        int b5;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            return C0051b.a(telephonyManager);
        }
        if (i5 < 22 || (b5 = b(telephonyManager)) == Integer.MAX_VALUE || b5 == -1) {
            return telephonyManager.getDeviceId();
        }
        int a5 = T.a.a(b5);
        if (i5 >= 23) {
            return a.a(telephonyManager, a5);
        }
        try {
            if (f2479a == null) {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getDeviceId", Integer.TYPE);
                f2479a = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return (String) f2479a.invoke(telephonyManager, Integer.valueOf(a5));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static int b(TelephonyManager telephonyManager) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            return c.a(telephonyManager);
        }
        if (i5 < 22) {
            return Integer.MAX_VALUE;
        }
        try {
            if (f2480b == null) {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getSubId", null);
                f2480b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Integer num = (Integer) f2480b.invoke(telephonyManager, null);
            if (num == null || num.intValue() == -1) {
                return Integer.MAX_VALUE;
            }
            return num.intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return Integer.MAX_VALUE;
        }
    }
}
