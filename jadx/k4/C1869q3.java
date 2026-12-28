package k4;

import G5.c;

/* renamed from: k4.q3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1869q3 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final C1869q3 f20497a = new C1869q3();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20498b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20499c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20500d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f20501e;

    static {
        c.b a5 = G5.c.a("imageFormat");
        J0 j02 = new J0();
        j02.a(1);
        f20498b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("originalImageSize");
        J0 j03 = new J0();
        j03.a(2);
        f20499c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("compressedImageSize");
        J0 j04 = new J0();
        j04.a(3);
        f20500d = a7.b(j04.b()).a();
        c.b a8 = G5.c.a("isOdmlImage");
        J0 j05 = new J0();
        j05.a(4);
        f20501e = a8.b(j05.b()).a();
    }

    private C1869q3() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C1915u6 c1915u6 = (C1915u6) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20498b, c1915u6.a());
        eVar.a(f20499c, c1915u6.b());
        eVar.a(f20500d, (Object) null);
        eVar.a(f20501e, (Object) null);
    }
}
