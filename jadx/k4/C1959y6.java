package k4;

/* renamed from: k4.y6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1959y6 {

    /* renamed from: a, reason: collision with root package name */
    private Long f20624a;

    /* renamed from: b, reason: collision with root package name */
    private L6 f20625b;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f20626c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f20627d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f20628e;

    public final C1959y6 a(Boolean bool) {
        this.f20627d = bool;
        return this;
    }

    public final C1959y6 b(Boolean bool) {
        this.f20628e = bool;
        return this;
    }

    public final C1959y6 c(Long l5) {
        this.f20624a = Long.valueOf(l5.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C1959y6 d(L6 l6) {
        this.f20625b = l6;
        return this;
    }

    public final C1959y6 e(Boolean bool) {
        this.f20626c = bool;
        return this;
    }

    public final A6 f() {
        return new A6(this, null);
    }
}
