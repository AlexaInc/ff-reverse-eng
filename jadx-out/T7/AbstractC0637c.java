package T7;

/* renamed from: T7.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0637c {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.reflect.Method f4636a;

    static {
        java.lang.reflect.Method method;
        try {
            method = java.util.concurrent.ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", java.lang.Boolean.TYPE);
        } catch (java.lang.Throwable unused) {
            method = null;
        }
        f4636a = method;
    }

    public static final boolean a(java.util.concurrent.Executor executor) {
        java.lang.reflect.Method method;
        try {
            java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof java.util.concurrent.ScheduledThreadPoolExecutor ? (java.util.concurrent.ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor == null || (method = f4636a) == null) {
                return false;
            }
            method.invoke(scheduledThreadPoolExecutor, java.lang.Boolean.TRUE);
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }
}
