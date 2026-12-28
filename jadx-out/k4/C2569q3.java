package k4;

/* renamed from: k4.q3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2569q3 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final k4.C2569q3 f27135a = new k4.C2569q3();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f27136b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f27137c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f27138d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f27139e;

    static {
        G5.c.b a9 = G5.c.a("imageFormat");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f27136b = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("originalImageSize");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f27137c = a10.b(j03.b()).a();
        G5.c.b a11 = G5.c.a("compressedImageSize");
        k4.J0 j04 = new k4.J0();
        j04.a(3);
        f27138d = a11.b(j04.b()).a();
        G5.c.b a12 = G5.c.a("isOdmlImage");
        k4.J0 j05 = new k4.J0();
        j05.a(4);
        f27139e = a12.b(j05.b()).a();
    }

    private C2569q3() {
    }

    @Override // G5.d
    public final /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
        k4.C2615u6 c2615u6 = (k4.C2615u6) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f27136b, c2615u6.a());
        eVar.a(f27137c, c2615u6.b());
        eVar.a(f27138d, null);
        eVar.a(f27139e, null);
    }
}
