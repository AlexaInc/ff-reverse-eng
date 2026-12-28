package f0;

/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1948e extends f0.v {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f23659b;

    /* renamed from: c, reason: collision with root package name */
    private final int f23660c;

    public C1948e(java.lang.Object obj, int i9, int i10) {
        super(i10, null);
        this.f23659b = obj;
        this.f23660c = i9;
    }

    public final void b() {
        java.lang.Object obj = this.f23659b;
        if ((obj != null ? obj.hashCode() : 0) != this.f23660c) {
            throw new java.lang.IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final java.lang.Object c() {
        return this.f23659b;
    }
}
