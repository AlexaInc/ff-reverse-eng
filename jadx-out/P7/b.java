package P7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b extends kotlin.coroutines.a implements O7.F {
    private volatile java.lang.Object _preHandler;

    public b() {
        super(O7.F.f3086n);
        this._preHandler = this;
    }

    private final java.lang.reflect.Method o() {
        java.lang.Object obj = this._preHandler;
        if (obj != this) {
            return (java.lang.reflect.Method) obj;
        }
        java.lang.reflect.Method method = null;
        try {
            java.lang.reflect.Method declaredMethod = java.lang.Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (java.lang.reflect.Modifier.isPublic(declaredMethod.getModifiers())) {
                if (java.lang.reflect.Modifier.isStatic(declaredMethod.getModifiers())) {
                    method = declaredMethod;
                }
            }
        } catch (java.lang.Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }

    @Override // O7.F
    public void L(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Throwable th) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (26 > i9 || i9 >= 28) {
            return;
        }
        java.lang.reflect.Method o9 = o();
        java.lang.Object invoke = o9 != null ? o9.invoke(null, null) : null;
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = invoke instanceof java.lang.Thread.UncaughtExceptionHandler ? (java.lang.Thread.UncaughtExceptionHandler) invoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(java.lang.Thread.currentThread(), th);
        }
    }
}
