package X7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final T7.G f5644a = new T7.G("NO_OWNER");

    /* renamed from: b, reason: collision with root package name */
    private static final T7.G f5645b = new T7.G("ALREADY_LOCKED_BY_OWNER");

    public static final X7.a a(boolean z9) {
        return new X7.b(z9);
    }

    public static /* synthetic */ X7.a b(boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return a(z9);
    }
}
