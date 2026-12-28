package l4;

/* renamed from: l4.x3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2149x3 {

    /* renamed from: a, reason: collision with root package name */
    private Long f21781a;

    /* renamed from: b, reason: collision with root package name */
    private EnumC2156y3 f21782b;

    /* renamed from: c, reason: collision with root package name */
    private EnumC2114s3 f21783c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f21784d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f21785e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f21786f;

    /* renamed from: g, reason: collision with root package name */
    private Integer f21787g;

    public final C2149x3 b(Long l5) {
        this.f21781a = Long.valueOf(l5.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C2149x3 c(Integer num) {
        this.f21784d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C2149x3 d(EnumC2114s3 enumC2114s3) {
        this.f21783c = enumC2114s3;
        return this;
    }

    public final C2149x3 e(Integer num) {
        this.f21786f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C2149x3 f(EnumC2156y3 enumC2156y3) {
        this.f21782b = enumC2156y3;
        return this;
    }

    public final C2149x3 g(Integer num) {
        this.f21785e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C2149x3 h(Integer num) {
        this.f21787g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final A3 j() {
        return new A3(this, null);
    }
}
