package T;

import android.os.Build;
import android.telephony.SubscriptionManager;
import androidx.core.content.c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static Method f2478a;

    /* renamed from: T.a$a, reason: collision with other inner class name */
    private static class C0050a {
        static int a(int i5) {
            return SubscriptionManager.getSlotIndex(i5);
        }
    }

    public static int a(int i5) {
        if (i5 == -1) {
            return -1;
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            return C0050a.a(i5);
        }
        try {
            if (f2478a == null) {
                Class<?> cls = Integer.TYPE;
                if (i6 >= 26) {
                    f2478a = c.a().getDeclaredMethod("getSlotIndex", cls);
                } else {
                    f2478a = c.a().getDeclaredMethod("getSlotId", cls);
                }
                f2478a.setAccessible(true);
            }
            Integer num = (Integer) f2478a.invoke(null, Integer.valueOf(i5));
            if (num != null) {
                return num.intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return -1;
    }
}
