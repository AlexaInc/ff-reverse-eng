package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V1 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final k4.V1 f26895a = new k4.V1();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f26896b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f26897c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f26898d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f26899e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f26900f;

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f26901g;

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f26902h;

    static {
        G5.c.b a9 = G5.c.a("errorCode");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f26896b = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("hasResult");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f26897c = a10.b(j03.b()).a();
        G5.c.b a11 = G5.c.a("isColdCall");
        k4.J0 j04 = new k4.J0();
        j04.a(3);
        f26898d = a11.b(j04.b()).a();
        G5.c.b a12 = G5.c.a("imageInfo");
        k4.J0 j05 = new k4.J0();
        j05.a(4);
        f26899e = a12.b(j05.b()).a();
        G5.c.b a13 = G5.c.a("options");
        k4.J0 j06 = new k4.J0();
        j06.a(5);
        f26900f = a13.b(j06.b()).a();
        G5.c.b a14 = G5.c.a("detectedBarcodeFormats");
        k4.J0 j07 = new k4.J0();
        j07.a(6);
        f26901g = a14.b(j07.b()).a();
        G5.c.b a15 = G5.c.a("detectedBarcodeValueTypes");
        k4.J0 j08 = new k4.J0();
        j08.a(7);
        f26902h = a15.b(j08.b()).a();
    }

    private V1() {
    }

    @Override // G5.d
    public final /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
        k4.C2413c1 c2413c1 = (k4.C2413c1) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f26896b, c2413c1.c());
        eVar.a(f26897c, null);
        eVar.a(f26898d, c2413c1.e());
        eVar.a(f26899e, null);
        eVar.a(f26900f, c2413c1.d());
        eVar.a(f26901g, c2413c1.a());
        eVar.a(f26902h, c2413c1.b());
    }
}
