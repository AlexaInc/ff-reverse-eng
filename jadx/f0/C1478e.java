package f0;

/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1478e extends v {

    /* renamed from: b, reason: collision with root package name */
    private final Object f18502b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18503c;

    public C1478e(Object obj, int i5, int i6) {
        super(i6, null);
        this.f18502b = obj;
        this.f18503c = i5;
    }

    public final void b() {
        Object obj = this.f18502b;
        if ((obj != null ? obj.hashCode() : 0) != this.f18503c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f18502b;
    }
}
