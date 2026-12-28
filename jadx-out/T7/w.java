package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class w {
    private static final T7.x a(java.lang.Throwable th, java.lang.String str) {
        if (th != null) {
            throw th;
        }
        d();
        throw new s7.C3232e();
    }

    static /* synthetic */ T7.x b(java.lang.Throwable th, java.lang.String str, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            th = null;
        }
        if ((i9 & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(O7.D0 d02) {
        return d02.Q() instanceof T7.x;
    }

    public static final java.lang.Void d() {
        throw new java.lang.IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final O7.D0 e(T7.u uVar, java.util.List list) {
        try {
            return uVar.b(list);
        } catch (java.lang.Throwable th) {
            return a(th, uVar.a());
        }
    }
}
