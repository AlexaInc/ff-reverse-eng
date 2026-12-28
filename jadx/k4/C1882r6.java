package k4;

/* renamed from: k4.r6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1882r6 {

    /* renamed from: a, reason: collision with root package name */
    private EnumC1893s6 f20511a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f20512b;

    public final C1882r6 a(EnumC1893s6 enumC1893s6) {
        this.f20511a = enumC1893s6;
        return this;
    }

    public final C1882r6 b(Integer num) {
        this.f20512b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C1915u6 d() {
        return new C1915u6(this, null);
    }
}
