package j4;

/* renamed from: j4.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1672y extends AbstractC1642D {

    /* renamed from: a, reason: collision with root package name */
    private String f19548a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f19549b;

    /* renamed from: c, reason: collision with root package name */
    private int f19550c;

    /* renamed from: d, reason: collision with root package name */
    private byte f19551d;

    C1672y() {
    }

    @Override // j4.AbstractC1642D
    public final AbstractC1642D a(boolean z5) {
        this.f19549b = true;
        this.f19551d = (byte) (1 | this.f19551d);
        return this;
    }

    @Override // j4.AbstractC1642D
    public final AbstractC1642D b(int i5) {
        this.f19550c = 1;
        this.f19551d = (byte) (this.f19551d | 2);
        return this;
    }

    @Override // j4.AbstractC1642D
    public final AbstractC1643E c() {
        String str;
        if (this.f19551d == 3 && (str = this.f19548a) != null) {
            return new C1639A(str, this.f19549b, this.f19550c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f19548a == null) {
            sb.append(" libraryName");
        }
        if ((this.f19551d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.f19551d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final AbstractC1642D d(String str) {
        this.f19548a = "common";
        return this;
    }
}
