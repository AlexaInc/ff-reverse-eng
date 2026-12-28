package T7;

/* renamed from: T7.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0642h {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Collection f4641a = M7.i.x(M7.i.d(java.util.ServiceLoader.load(O7.F.class, O7.F.class.getClassLoader()).iterator()));

    public static final java.util.Collection a() {
        return f4641a;
    }

    public static final void b(java.lang.Throwable th) {
        java.lang.Thread currentThread = java.lang.Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
