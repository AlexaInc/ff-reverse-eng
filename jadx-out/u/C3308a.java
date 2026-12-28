package u;

/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3308a extends u.C3309b {

    /* renamed from: e, reason: collision with root package name */
    private final java.util.HashMap f30918e = new java.util.HashMap();

    public boolean contains(java.lang.Object obj) {
        return this.f30918e.containsKey(obj);
    }

    @Override // u.C3309b
    protected u.C3309b.c d(java.lang.Object obj) {
        return (u.C3309b.c) this.f30918e.get(obj);
    }

    @Override // u.C3309b
    public java.lang.Object h(java.lang.Object obj, java.lang.Object obj2) {
        u.C3309b.c d9 = d(obj);
        if (d9 != null) {
            return d9.f30924b;
        }
        this.f30918e.put(obj, g(obj, obj2));
        return null;
    }

    @Override // u.C3309b
    public java.lang.Object j(java.lang.Object obj) {
        java.lang.Object j9 = super.j(obj);
        this.f30918e.remove(obj);
        return j9;
    }

    public java.util.Map.Entry k(java.lang.Object obj) {
        if (contains(obj)) {
            return ((u.C3309b.c) this.f30918e.get(obj)).f30926d;
        }
        return null;
    }
}
