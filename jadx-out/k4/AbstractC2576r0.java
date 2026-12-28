package k4;

/* renamed from: k4.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC2576r0 extends java.util.AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    private transient java.util.Set f27143a;

    /* renamed from: b, reason: collision with root package name */
    private transient java.util.Collection f27144b;

    AbstractC2576r0() {
    }

    abstract java.util.Set c();

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
        java.util.Set set = this.f27143a;
        if (set != null) {
            return set;
        }
        java.util.Set c9 = c();
        this.f27143a = c9;
        return c9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Collection values() {
        java.util.Collection collection = this.f27144b;
        if (collection != null) {
            return collection;
        }
        k4.C2566q0 c2566q0 = new k4.C2566q0(this);
        this.f27144b = c2566q0;
        return c2566q0;
    }
}
