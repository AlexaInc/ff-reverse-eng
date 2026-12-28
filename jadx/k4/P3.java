package k4;

import G5.c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class P3 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final P3 f20198a = new P3();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20199b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20200c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20201d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f20202e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f20203f;

    static {
        c.b a5 = G5.c.a("inferenceCommonLogEvent");
        J0 j02 = new J0();
        j02.a(1);
        f20199b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("options");
        J0 j03 = new J0();
        j03.a(2);
        f20200c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("detectedBarcodeFormats");
        J0 j04 = new J0();
        j04.a(3);
        f20201d = a7.b(j04.b()).a();
        c.b a8 = G5.c.a("detectedBarcodeValueTypes");
        J0 j05 = new J0();
        j05.a(4);
        f20202e = a8.b(j05.b()).a();
        c.b a9 = G5.c.a("imageInfo");
        J0 j06 = new J0();
        j06.a(5);
        f20203f = a9.b(j06.b()).a();
    }

    private P3() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C1708b7 c1708b7 = (C1708b7) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20199b, c1708b7.d());
        eVar.a(f20200c, c1708b7.e());
        eVar.a(f20201d, c1708b7.a());
        eVar.a(f20202e, c1708b7.b());
        eVar.a(f20203f, c1708b7.c());
    }
}
