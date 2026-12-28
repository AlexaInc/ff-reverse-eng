package k4;

/* renamed from: k4.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2500k0 extends k4.AbstractC2412c0 implements j$.util.Set, java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient k4.AbstractC2467h0 f27075b;

    AbstractC2500k0() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        return k4.C0.b(this, obj);
    }

    public final k4.AbstractC2467h0 f() {
        k4.AbstractC2467h0 abstractC2467h0 = this.f27075b;
        if (abstractC2467h0 != null) {
            return abstractC2467h0;
        }
        k4.AbstractC2467h0 g9 = g();
        this.f27075b = g9;
        return g9;
    }

    k4.AbstractC2467h0 g() {
        java.lang.Object[] array = toArray();
        int i9 = k4.AbstractC2467h0.f27055c;
        return k4.AbstractC2467h0.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return k4.C0.a(this);
    }
}
