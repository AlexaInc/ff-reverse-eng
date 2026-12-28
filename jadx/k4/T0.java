package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T0 implements G5.g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f20238a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f20239b = false;

    /* renamed from: c, reason: collision with root package name */
    private G5.c f20240c;

    /* renamed from: d, reason: collision with root package name */
    private final P0 f20241d;

    T0(P0 p02) {
        this.f20241d = p02;
    }

    private final void b() {
        if (this.f20238a) {
            throw new G5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f20238a = true;
    }

    final void a(G5.c cVar, boolean z5) {
        this.f20238a = false;
        this.f20240c = cVar;
        this.f20239b = z5;
    }

    public final G5.g f(String str) {
        b();
        this.f20241d.h(this.f20240c, str, this.f20239b);
        return this;
    }

    public final G5.g g(boolean z5) {
        b();
        this.f20241d.i(this.f20240c, z5 ? 1 : 0, this.f20239b);
        return this;
    }
}
