package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class T0 implements G5.g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f26876a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f26877b = false;

    /* renamed from: c, reason: collision with root package name */
    private G5.c f26878c;

    /* renamed from: d, reason: collision with root package name */
    private final k4.P0 f26879d;

    T0(k4.P0 p02) {
        this.f26879d = p02;
    }

    private final void b() {
        if (this.f26876a) {
            throw new G5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f26876a = true;
    }

    final void a(G5.c cVar, boolean z9) {
        this.f26876a = false;
        this.f26878c = cVar;
        this.f26877b = z9;
    }

    @Override // G5.g
    public final G5.g f(java.lang.String str) {
        b();
        this.f26879d.h(this.f26878c, str, this.f26877b);
        return this;
    }

    @Override // G5.g
    public final G5.g g(boolean z9) {
        b();
        this.f26879d.i(this.f26878c, z9 ? 1 : 0, this.f26877b);
        return this;
    }
}
