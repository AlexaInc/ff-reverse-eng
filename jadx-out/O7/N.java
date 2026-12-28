package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f3101a = T7.H.f("kotlinx.coroutines.main.delay", false);

    /* renamed from: b, reason: collision with root package name */
    private static final O7.Q f3102b = b();

    public static final O7.Q a() {
        return f3102b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final O7.Q b() {
        if (!f3101a) {
            return O7.M.f3099i;
        }
        O7.D0 c9 = O7.X.c();
        return (T7.w.c(c9) || !(c9 instanceof O7.Q)) ? O7.M.f3099i : (O7.Q) c9;
    }
}
