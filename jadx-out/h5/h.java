package h5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class h implements Z4.w {

    /* renamed from: a, reason: collision with root package name */
    private static final h5.h f24517a = new h5.h();

    private static class b implements h5.g {

        /* renamed from: a, reason: collision with root package name */
        private final Z4.v f24518a;

        private b(Z4.v vVar) {
            this.f24518a = vVar;
        }
    }

    private h() {
    }

    static void d() {
        Z4.x.n(f24517a);
    }

    @Override // Z4.w
    public java.lang.Class a() {
        return h5.g.class;
    }

    @Override // Z4.w
    public java.lang.Class c() {
        return h5.g.class;
    }

    @Override // Z4.w
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public h5.g b(Z4.v vVar) {
        if (vVar == null) {
            throw new java.security.GeneralSecurityException("primitive set must be non-null");
        }
        if (vVar.e() == null) {
            throw new java.security.GeneralSecurityException("no primary in primitive set");
        }
        java.util.Iterator it = vVar.c().iterator();
        while (it.hasNext()) {
            java.util.Iterator it2 = ((java.util.List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new h5.h.b(vVar);
    }
}
