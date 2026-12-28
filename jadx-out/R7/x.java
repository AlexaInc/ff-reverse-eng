package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final T7.G f3967a = new T7.G("NONE");

    /* renamed from: b, reason: collision with root package name */
    private static final T7.G f3968b = new T7.G("PENDING");

    public static final R7.r a(java.lang.Object obj) {
        if (obj == null) {
            obj = S7.q.f4248a;
        }
        return new R7.w(obj);
    }

    public static final R7.e d(R7.v vVar, kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar) {
        return (((i9 < 0 || i9 >= 2) && i9 != -2) || aVar != Q7.a.f3601b) ? R7.u.a(vVar, coroutineContext, i9, aVar) : vVar;
    }
}
