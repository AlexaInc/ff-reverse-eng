package D2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final D2.a f540a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ L7.i[] f541b = {G7.D.d(new G7.p(D2.a.class, "isPaymentTestChannelEnabled", "isPaymentTestChannelEnabled()Z", 0)), G7.D.d(new G7.p(D2.a.class, "isObfuscateToken", "isObfuscateToken()Z", 0)), G7.D.d(new G7.p(D2.a.class, "extraUserAgent", "getExtraUserAgent()[Ljava/lang/String;", 0))};

    /* renamed from: c, reason: collision with root package name */
    private static final com.beetalk.sdk.helper.J f542c;

    /* renamed from: d, reason: collision with root package name */
    private static final com.beetalk.sdk.helper.J f543d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.beetalk.sdk.helper.J f544e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f545f;

    static {
        D2.a aVar = new D2.a();
        f540a = aVar;
        java.lang.Boolean bool = java.lang.Boolean.FALSE;
        f542c = new com.beetalk.sdk.helper.J(aVar, bool);
        f543d = new com.beetalk.sdk.helper.J(aVar, bool);
        f544e = new com.beetalk.sdk.helper.J(aVar, new java.lang.String[0]);
    }

    private a() {
    }

    public final java.lang.String[] a() {
        return (java.lang.String[]) f544e.a(this, f541b[2]);
    }

    public final boolean b() {
        return f545f;
    }

    public final boolean c() {
        return ((java.lang.Boolean) f543d.a(this, f541b[1])).booleanValue();
    }

    public final boolean d() {
        return ((java.lang.Boolean) f542c.a(this, f541b[0])).booleanValue();
    }

    public final void e(boolean z9) {
        f545f = z9;
    }

    public final void f(boolean z9) {
        f543d.b(this, f541b[1], java.lang.Boolean.valueOf(z9));
    }

    public final void g(boolean z9) {
        f542c.b(this, f541b[0], java.lang.Boolean.valueOf(z9));
    }
}
