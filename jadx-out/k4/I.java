package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class I implements k4.InterfaceC2598t0 {

    /* renamed from: a, reason: collision with root package name */
    private transient java.util.Set f26401a;

    /* renamed from: b, reason: collision with root package name */
    private transient java.util.Map f26402b;

    I() {
    }

    abstract java.util.Map c();

    abstract java.util.Set d();

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k4.InterfaceC2598t0) {
            return k().equals(((k4.InterfaceC2598t0) obj).k());
        }
        return false;
    }

    public final int hashCode() {
        return k().hashCode();
    }

    @Override // k4.InterfaceC2598t0
    public final java.util.Set i() {
        java.util.Set set = this.f26401a;
        if (set != null) {
            return set;
        }
        java.util.Set d9 = d();
        this.f26401a = d9;
        return d9;
    }

    @Override // k4.InterfaceC2598t0
    public final java.util.Map k() {
        java.util.Map map = this.f26402b;
        if (map != null) {
            return map;
        }
        java.util.Map c9 = c();
        this.f26402b = c9;
        return c9;
    }

    public final java.lang.String toString() {
        return k().toString();
    }
}
