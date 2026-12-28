package P7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final P7.d f3351a;
    private static volatile android.view.Choreographer choreographer;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        java.lang.Object b9;
        java.lang.Object[] objArr = 0;
        java.lang.Object[] objArr2 = 0;
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(new P7.c(a(android.os.Looper.getMainLooper(), true), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0));
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        f3351a = (P7.d) (s7.C3243p.f(b9) ? null : b9);
    }

    public static final android.os.Handler a(android.os.Looper looper, boolean z9) {
        if (!z9) {
            return new android.os.Handler(looper);
        }
        if (android.os.Build.VERSION.SDK_INT < 28) {
            try {
                return (android.os.Handler) android.os.Handler.class.getDeclaredConstructor(android.os.Looper.class, android.os.Handler.Callback.class, java.lang.Boolean.TYPE).newInstance(looper, null, java.lang.Boolean.TRUE);
            } catch (java.lang.NoSuchMethodException unused) {
                return new android.os.Handler(looper);
            }
        }
        java.lang.Object invoke = android.os.Handler.class.getDeclaredMethod("createAsync", android.os.Looper.class).invoke(null, looper);
        kotlin.jvm.internal.Intrinsics.d(invoke, "null cannot be cast to non-null type android.os.Handler");
        return (android.os.Handler) invoke;
    }
}
