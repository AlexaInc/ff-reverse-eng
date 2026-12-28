package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class A0 {

    /* renamed from: a, reason: collision with root package name */
    private static final T7.G f3071a = new T7.G("COMPLETING_ALREADY");

    /* renamed from: b, reason: collision with root package name */
    public static final T7.G f3072b = new T7.G("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c, reason: collision with root package name */
    private static final T7.G f3073c = new T7.G("COMPLETING_RETRY");

    /* renamed from: d, reason: collision with root package name */
    private static final T7.G f3074d = new T7.G("TOO_LATE_TO_CANCEL");

    /* renamed from: e, reason: collision with root package name */
    private static final T7.G f3075e = new T7.G("SEALED");

    /* renamed from: f, reason: collision with root package name */
    private static final O7.C0517a0 f3076f = new O7.C0517a0(false);

    /* renamed from: g, reason: collision with root package name */
    private static final O7.C0517a0 f3077g = new O7.C0517a0(true);

    public static final java.lang.Object g(java.lang.Object obj) {
        return obj instanceof O7.InterfaceC0541m0 ? new O7.C0543n0((O7.InterfaceC0541m0) obj) : obj;
    }

    public static final java.lang.Object h(java.lang.Object obj) {
        O7.InterfaceC0541m0 interfaceC0541m0;
        O7.C0543n0 c0543n0 = obj instanceof O7.C0543n0 ? (O7.C0543n0) obj : null;
        return (c0543n0 == null || (interfaceC0541m0 = c0543n0.f3150a) == null) ? obj : interfaceC0541m0;
    }
}
