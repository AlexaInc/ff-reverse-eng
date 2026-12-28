package k4;

/* renamed from: k4.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1745f0 extends AbstractC1908u {

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1767h0 f20403c;

    C1745f0(AbstractC1767h0 abstractC1767h0, int i5) {
        super(abstractC1767h0.size(), i5);
        this.f20403c = abstractC1767h0;
    }

    @Override // k4.AbstractC1908u
    protected final Object a(int i5) {
        return this.f20403c.get(i5);
    }
}
