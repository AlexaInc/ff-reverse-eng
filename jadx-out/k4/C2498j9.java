package k4;

/* renamed from: k4.j9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2498j9 extends k4.AbstractC2553o9 {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f27071a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f27072b;

    /* renamed from: c, reason: collision with root package name */
    private int f27073c;

    /* renamed from: d, reason: collision with root package name */
    private byte f27074d;

    C2498j9() {
    }

    @Override // k4.AbstractC2553o9
    public final k4.AbstractC2553o9 a(boolean z9) {
        this.f27072b = true;
        this.f27074d = (byte) (1 | this.f27074d);
        return this;
    }

    @Override // k4.AbstractC2553o9
    public final k4.AbstractC2553o9 b(int i9) {
        this.f27073c = 1;
        this.f27074d = (byte) (this.f27074d | 2);
        return this;
    }

    @Override // k4.AbstractC2553o9
    public final k4.AbstractC2564p9 c() {
        java.lang.String str;
        if (this.f27074d == 3 && (str = this.f27071a) != null) {
            return new k4.C2520l9(str, this.f27072b, this.f27073c, null);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.f27071a == null) {
            sb.append(" libraryName");
        }
        if ((this.f27074d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.f27074d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new java.lang.IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final k4.AbstractC2553o9 d(java.lang.String str) {
        this.f27071a = str;
        return this;
    }
}
