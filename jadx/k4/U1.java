package k4;

import G5.c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U1 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final U1 f20247a = new U1();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20248b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20249c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20250d;

    static {
        c.b a5 = G5.c.a("logEventKey");
        J0 j02 = new J0();
        j02.a(1);
        f20248b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("eventCount");
        J0 j03 = new J0();
        j03.a(2);
        f20249c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("inferenceDurationStats");
        J0 j04 = new J0();
        j04.a(3);
        f20250d = a7.b(j04.b()).a();
    }

    private U1() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C1735e1 c1735e1 = (C1735e1) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20248b, c1735e1.a());
        eVar.a(f20249c, c1735e1.c());
        eVar.a(f20250d, c1735e1.b());
    }
}
