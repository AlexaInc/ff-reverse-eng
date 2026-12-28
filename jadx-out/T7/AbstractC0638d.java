package T7;

/* renamed from: T7.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0638d {

    /* renamed from: a, reason: collision with root package name */
    private static final T7.G f4637a = new T7.G("CLOSED");

    public static final T7.AbstractC0639e b(T7.AbstractC0639e abstractC0639e) {
        while (true) {
            java.lang.Object g9 = abstractC0639e.g();
            if (g9 == f4637a) {
                return abstractC0639e;
            }
            T7.AbstractC0639e abstractC0639e2 = (T7.AbstractC0639e) g9;
            if (abstractC0639e2 != null) {
                abstractC0639e = abstractC0639e2;
            } else if (abstractC0639e.m()) {
                return abstractC0639e;
            }
        }
    }

    public static final java.lang.Object c(T7.D d9, long j9, kotlin.jvm.functions.Function2 function2) {
        while (true) {
            if (d9.f4615c >= j9 && !d9.k()) {
                return T7.E.a(d9);
            }
            java.lang.Object g9 = d9.g();
            if (g9 == f4637a) {
                return T7.E.a(f4637a);
            }
            T7.D d10 = (T7.D) ((T7.AbstractC0639e) g9);
            if (d10 == null) {
                d10 = (T7.D) function2.invoke(java.lang.Long.valueOf(d9.f4615c + 1), d9);
                if (d9.o(d10)) {
                    if (d9.k()) {
                        d9.n();
                    }
                }
            }
            d9 = d10;
        }
    }
}
