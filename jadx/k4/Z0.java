package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Z0 {

    /* renamed from: a, reason: collision with root package name */
    private C1713c1 f20322a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f20323b;

    /* renamed from: c, reason: collision with root package name */
    private C1839n6 f20324c;

    public final Z0 a(Integer num) {
        this.f20323b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final Z0 b(C1839n6 c1839n6) {
        this.f20324c = c1839n6;
        return this;
    }

    public final Z0 c(C1713c1 c1713c1) {
        this.f20322a = c1713c1;
        return this;
    }

    public final C1735e1 e() {
        return new C1735e1(this, null);
    }
}
