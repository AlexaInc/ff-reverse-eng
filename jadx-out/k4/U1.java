package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class U1 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final k4.U1 f26885a = new k4.U1();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f26886b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f26887c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f26888d;

    static {
        G5.c.b a9 = G5.c.a("logEventKey");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f26886b = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("eventCount");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f26887c = a10.b(j03.b()).a();
        G5.c.b a11 = G5.c.a("inferenceDurationStats");
        k4.J0 j04 = new k4.J0();
        j04.a(3);
        f26888d = a11.b(j04.b()).a();
    }

    private U1() {
    }

    @Override // G5.d
    public final /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
        k4.C2435e1 c2435e1 = (k4.C2435e1) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f26886b, c2435e1.a());
        eVar.a(f26887c, c2435e1.c());
        eVar.a(f26888d, c2435e1.b());
    }
}
