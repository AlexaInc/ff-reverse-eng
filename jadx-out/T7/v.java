package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final T7.v f4674a;

    /* renamed from: b, reason: collision with root package name */
    public static final O7.D0 f4675b;

    static {
        T7.v vVar = new T7.v();
        f4674a = vVar;
        T7.H.f("kotlinx.coroutines.fast.service.loader", true);
        f4675b = vVar.a();
    }

    private v() {
    }

    private final O7.D0 a() {
        java.lang.Object next;
        O7.D0 e9;
        try {
            java.util.List x9 = M7.i.x(M7.i.d(java.util.ServiceLoader.load(T7.u.class, T7.u.class.getClassLoader()).iterator()));
            java.util.Iterator it = x9.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int c9 = ((T7.u) next).c();
                    do {
                        java.lang.Object next2 = it.next();
                        int c10 = ((T7.u) next2).c();
                        if (c9 < c10) {
                            next = next2;
                            c9 = c10;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            T7.u uVar = (T7.u) next;
            if (uVar != null && (e9 = T7.w.e(uVar, x9)) != null) {
                return e9;
            }
            T7.w.b(null, null, 3, null);
            return null;
        } catch (java.lang.Throwable th) {
            T7.w.b(th, null, 2, null);
            return null;
        }
    }
}
