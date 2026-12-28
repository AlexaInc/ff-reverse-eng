package l4;

/* renamed from: l4.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2823p implements G5.g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f28345a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f28346b = false;

    /* renamed from: c, reason: collision with root package name */
    private G5.c f28347c;

    /* renamed from: d, reason: collision with root package name */
    private final l4.C2795l f28348d;

    C2823p(l4.C2795l c2795l) {
        this.f28348d = c2795l;
    }

    private final void b() {
        if (this.f28345a) {
            throw new G5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f28345a = true;
    }

    final void a(G5.c cVar, boolean z9) {
        this.f28345a = false;
        this.f28347c = cVar;
        this.f28346b = z9;
    }

    @Override // G5.g
    public final G5.g f(java.lang.String str) {
        b();
        this.f28348d.h(this.f28347c, str, this.f28346b);
        return this;
    }

    @Override // G5.g
    public final G5.g g(boolean z9) {
        b();
        this.f28348d.i(this.f28347c, z9 ? 1 : 0, this.f28346b);
        return this;
    }
}
