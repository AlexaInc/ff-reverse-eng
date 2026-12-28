package l4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class L5 extends I2 {

    /* renamed from: c, reason: collision with root package name */
    private final N5 f21105c;

    L5(N5 n5, int i5) {
        super(n5.size(), i5);
        this.f21105c = n5;
    }

    @Override // l4.I2
    protected final Object a(int i5) {
        return this.f21105c.get(i5);
    }
}
