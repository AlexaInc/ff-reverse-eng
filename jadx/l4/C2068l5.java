package l4;

/* renamed from: l4.l5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2068l5 extends AbstractC2109r5 {

    /* renamed from: a, reason: collision with root package name */
    private String f21470a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f21471b;

    /* renamed from: c, reason: collision with root package name */
    private int f21472c;

    /* renamed from: d, reason: collision with root package name */
    private byte f21473d;

    C2068l5() {
    }

    @Override // l4.AbstractC2109r5
    public final AbstractC2109r5 a(boolean z5) {
        this.f21471b = true;
        this.f21473d = (byte) (1 | this.f21473d);
        return this;
    }

    @Override // l4.AbstractC2109r5
    public final AbstractC2109r5 b(int i5) {
        this.f21472c = 1;
        this.f21473d = (byte) (this.f21473d | 2);
        return this;
    }

    @Override // l4.AbstractC2109r5
    public final AbstractC2116s5 c() {
        String str;
        if (this.f21473d == 3 && (str = this.f21470a) != null) {
            return new C2089o5(str, this.f21471b, this.f21472c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f21470a == null) {
            sb.append(" libraryName");
        }
        if ((this.f21473d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.f21473d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final AbstractC2109r5 d(String str) {
        this.f21470a = "vision-common";
        return this;
    }
}
