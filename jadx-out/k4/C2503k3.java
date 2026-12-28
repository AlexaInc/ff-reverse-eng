package k4;

/* renamed from: k4.k3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2503k3 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final k4.C2503k3 f27077a = new k4.C2503k3();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f27078b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f27079c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f27080d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f27081e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f27082f;

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f27083g;

    static {
        G5.c.b a9 = G5.c.a("maxMs");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f27078b = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("minMs");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f27079c = a10.b(j03.b()).a();
        G5.c.b a11 = G5.c.a("avgMs");
        k4.J0 j04 = new k4.J0();
        j04.a(3);
        f27080d = a11.b(j04.b()).a();
        G5.c.b a12 = G5.c.a("firstQuartileMs");
        k4.J0 j05 = new k4.J0();
        j05.a(4);
        f27081e = a12.b(j05.b()).a();
        G5.c.b a13 = G5.c.a("medianMs");
        k4.J0 j06 = new k4.J0();
        j06.a(5);
        f27082f = a13.b(j06.b()).a();
        G5.c.b a14 = G5.c.a("thirdQuartileMs");
        k4.J0 j07 = new k4.J0();
        j07.a(6);
        f27083g = a14.b(j07.b()).a();
    }

    private C2503k3() {
    }

    @Override // G5.d
    public final /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
        k4.C2539n6 c2539n6 = (k4.C2539n6) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f27078b, c2539n6.c());
        eVar.a(f27079c, c2539n6.e());
        eVar.a(f27080d, c2539n6.a());
        eVar.a(f27081e, c2539n6.b());
        eVar.a(f27082f, c2539n6.d());
        eVar.a(f27083g, c2539n6.f());
    }
}
