package A;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final s7.InterfaceC3236i f0a = s7.AbstractC3237j.a(A.a.C0000a.f2b);

    /* renamed from: b, reason: collision with root package name */
    private static final long f1b;

    /* renamed from: A.a$a, reason: collision with other inner class name */
    static final class C0000a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final A.a.C0000a f2b = new A.a.C0000a();

        C0000a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final A.e invoke() {
            return android.os.Looper.getMainLooper() != null ? A.c.f3a : A.h.f10a;
        }
    }

    static {
        long j9;
        try {
            j9 = android.os.Looper.getMainLooper().getThread().getId();
        } catch (java.lang.Exception unused) {
            j9 = -1;
        }
        f1b = j9;
    }

    public static final long a() {
        return f1b;
    }
}
