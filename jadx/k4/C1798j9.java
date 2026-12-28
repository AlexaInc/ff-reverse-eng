package k4;

/* renamed from: k4.j9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1798j9 extends AbstractC1853o9 {

    /* renamed from: a, reason: collision with root package name */
    private String f20433a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f20434b;

    /* renamed from: c, reason: collision with root package name */
    private int f20435c;

    /* renamed from: d, reason: collision with root package name */
    private byte f20436d;

    C1798j9() {
    }

    @Override // k4.AbstractC1853o9
    public final AbstractC1853o9 a(boolean z5) {
        this.f20434b = true;
        this.f20436d = (byte) (1 | this.f20436d);
        return this;
    }

    @Override // k4.AbstractC1853o9
    public final AbstractC1853o9 b(int i5) {
        this.f20435c = 1;
        this.f20436d = (byte) (this.f20436d | 2);
        return this;
    }

    @Override // k4.AbstractC1853o9
    public final AbstractC1864p9 c() {
        String str;
        if (this.f20436d == 3 && (str = this.f20433a) != null) {
            return new C1820l9(str, this.f20434b, this.f20435c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f20433a == null) {
            sb.append(" libraryName");
        }
        if ((this.f20436d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.f20436d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final AbstractC1853o9 d(String str) {
        this.f20433a = str;
        return this;
    }
}
