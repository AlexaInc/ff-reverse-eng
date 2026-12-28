package D5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f559a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f560b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.StackTraceElement[] f561c;

    /* renamed from: d, reason: collision with root package name */
    public final D5.e f562d;

    private e(java.lang.String str, java.lang.String str2, java.lang.StackTraceElement[] stackTraceElementArr, D5.e eVar) {
        this.f559a = str;
        this.f560b = str2;
        this.f561c = stackTraceElementArr;
        this.f562d = eVar;
    }

    public static D5.e a(java.lang.Throwable th, D5.d dVar) {
        java.util.Stack stack = new java.util.Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        D5.e eVar = null;
        while (!stack.isEmpty()) {
            java.lang.Throwable th2 = (java.lang.Throwable) stack.pop();
            eVar = new D5.e(th2.getLocalizedMessage(), th2.getClass().getName(), dVar.a(th2.getStackTrace()), eVar);
        }
        return eVar;
    }
}
