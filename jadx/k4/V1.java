package k4;

import G5.c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V1 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final V1 f20257a = new V1();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20258b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20259c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20260d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f20261e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f20262f;

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f20263g;

    /* renamed from: h, reason: collision with root package name */
    private static final G5.c f20264h;

    static {
        c.b a5 = G5.c.a("errorCode");
        J0 j02 = new J0();
        j02.a(1);
        f20258b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("hasResult");
        J0 j03 = new J0();
        j03.a(2);
        f20259c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("isColdCall");
        J0 j04 = new J0();
        j04.a(3);
        f20260d = a7.b(j04.b()).a();
        c.b a8 = G5.c.a("imageInfo");
        J0 j05 = new J0();
        j05.a(4);
        f20261e = a8.b(j05.b()).a();
        c.b a9 = G5.c.a("options");
        J0 j06 = new J0();
        j06.a(5);
        f20262f = a9.b(j06.b()).a();
        c.b a10 = G5.c.a("detectedBarcodeFormats");
        J0 j07 = new J0();
        j07.a(6);
        f20263g = a10.b(j07.b()).a();
        c.b a11 = G5.c.a("detectedBarcodeValueTypes");
        J0 j08 = new J0();
        j08.a(7);
        f20264h = a11.b(j08.b()).a();
    }

    private V1() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C1713c1 c1713c1 = (C1713c1) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20258b, c1713c1.c());
        eVar.a(f20259c, (Object) null);
        eVar.a(f20260d, c1713c1.e());
        eVar.a(f20261e, (Object) null);
        eVar.a(f20262f, c1713c1.d());
        eVar.a(f20263g, c1713c1.a());
        eVar.a(f20264h, c1713c1.b());
    }
}
