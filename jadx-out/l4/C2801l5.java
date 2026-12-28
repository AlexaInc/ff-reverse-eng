package l4;

/* renamed from: l4.l5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2801l5 extends l4.AbstractC2842r5 {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f28285a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f28286b;

    /* renamed from: c, reason: collision with root package name */
    private int f28287c;

    /* renamed from: d, reason: collision with root package name */
    private byte f28288d;

    C2801l5() {
    }

    @Override // l4.AbstractC2842r5
    public final l4.AbstractC2842r5 a(boolean z9) {
        this.f28286b = true;
        this.f28288d = (byte) (1 | this.f28288d);
        return this;
    }

    @Override // l4.AbstractC2842r5
    public final l4.AbstractC2842r5 b(int i9) {
        this.f28287c = 1;
        this.f28288d = (byte) (this.f28288d | 2);
        return this;
    }

    @Override // l4.AbstractC2842r5
    public final l4.AbstractC2849s5 c() {
        java.lang.String str;
        if (this.f28288d == 3 && (str = this.f28285a) != null) {
            return new l4.C2822o5(str, this.f28286b, this.f28287c, null);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.f28285a == null) {
            sb.append(" libraryName");
        }
        if ((this.f28288d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.f28288d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new java.lang.IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final l4.AbstractC2842r5 d(java.lang.String str) {
        this.f28285a = "vision-common";
        return this;
    }
}
