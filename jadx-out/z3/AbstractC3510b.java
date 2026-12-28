package z3;

/* renamed from: z3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3510b {
    public static void a(java.lang.String str) {
        if (android.os.Looper.getMainLooper().getThread() == java.lang.Thread.currentThread()) {
            return;
        }
        java.lang.String valueOf = java.lang.String.valueOf(java.lang.Thread.currentThread());
        java.lang.String valueOf2 = java.lang.String.valueOf(android.os.Looper.getMainLooper().getThread());
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 56 + valueOf2.length() + 1);
        sb.append("checkMainThread: current thread ");
        sb.append(valueOf);
        sb.append(" IS NOT the main thread ");
        sb.append(valueOf2);
        sb.append("!");
        android.util.Log.e("Asserts", sb.toString());
        throw new java.lang.IllegalStateException(str);
    }

    public static void b(java.lang.String str) {
        if (android.os.Looper.getMainLooper().getThread() != java.lang.Thread.currentThread()) {
            return;
        }
        java.lang.String valueOf = java.lang.String.valueOf(java.lang.Thread.currentThread());
        java.lang.String valueOf2 = java.lang.String.valueOf(android.os.Looper.getMainLooper().getThread());
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 55 + valueOf2.length() + 1);
        sb.append("checkNotMainThread: current thread ");
        sb.append(valueOf);
        sb.append(" IS the main thread ");
        sb.append(valueOf2);
        sb.append("!");
        android.util.Log.e("Asserts", sb.toString());
        throw new java.lang.IllegalStateException(str);
    }

    public static void c(java.lang.Object obj) {
        if (obj == null) {
            throw new java.lang.IllegalArgumentException("null reference");
        }
    }

    public static void d(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalStateException();
        }
    }

    public static void e(boolean z9, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalStateException(java.lang.String.valueOf(obj));
        }
    }
}
