package l4;

/* renamed from: l4.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2090p implements G5.g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f21530a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f21531b = false;

    /* renamed from: c, reason: collision with root package name */
    private G5.c f21532c;

    /* renamed from: d, reason: collision with root package name */
    private final C2062l f21533d;

    C2090p(C2062l c2062l) {
        this.f21533d = c2062l;
    }

    private final void b() {
        if (this.f21530a) {
            throw new G5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f21530a = true;
    }

    final void a(G5.c cVar, boolean z5) {
        this.f21530a = false;
        this.f21532c = cVar;
        this.f21531b = z5;
    }

    public final G5.g f(String str) {
        b();
        this.f21533d.h(this.f21532c, str, this.f21531b);
        return this;
    }

    public final G5.g g(boolean z5) {
        b();
        this.f21533d.i(this.f21532c, z5 ? 1 : 0, this.f21531b);
        return this;
    }
}
