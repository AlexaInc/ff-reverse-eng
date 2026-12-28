package k4;

/* renamed from: k4.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2549o5 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final k4.C2549o5 f27116a = new k4.C2549o5();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f27117b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f27118c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f27119d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f27120e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f27121f;

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f27122g;

    static {
        G5.c.b a9 = G5.c.a("appName");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f27117b = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("sessionId");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f27118c = a10.b(j03.b()).a();
        G5.c.b a11 = G5.c.a("startZoomLevel");
        k4.J0 j04 = new k4.J0();
        j04.a(3);
        f27119d = a11.b(j04.b()).a();
        G5.c.b a12 = G5.c.a("endZoomLevel");
        k4.J0 j05 = new k4.J0();
        j05.a(4);
        f27120e = a12.b(j05.b()).a();
        G5.c.b a13 = G5.c.a("durationMs");
        k4.J0 j06 = new k4.J0();
        j06.a(5);
        f27121f = a13.b(j06.b()).a();
        G5.c.b a14 = G5.c.a("predictedArea");
        k4.J0 j07 = new k4.J0();
        j07.a(6);
        f27122g = a14.b(j07.b()).a();
    }

    private C2549o5() {
    }

    @Override // G5.d
    public final /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
        k4.AbstractC2672z8 abstractC2672z8 = (k4.AbstractC2672z8) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f27117b, abstractC2672z8.e());
        eVar.a(f27118c, abstractC2672z8.f());
        eVar.a(f27119d, abstractC2672z8.c());
        eVar.a(f27120e, abstractC2672z8.b());
        eVar.a(f27121f, abstractC2672z8.d());
        eVar.a(f27122g, abstractC2672z8.a());
    }
}
