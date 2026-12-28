package j4;

/* renamed from: j4.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2361y extends j4.AbstractC2331D {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f26067a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f26068b;

    /* renamed from: c, reason: collision with root package name */
    private int f26069c;

    /* renamed from: d, reason: collision with root package name */
    private byte f26070d;

    C2361y() {
    }

    @Override // j4.AbstractC2331D
    public final j4.AbstractC2331D a(boolean z9) {
        this.f26068b = true;
        this.f26070d = (byte) (1 | this.f26070d);
        return this;
    }

    @Override // j4.AbstractC2331D
    public final j4.AbstractC2331D b(int i9) {
        this.f26069c = 1;
        this.f26070d = (byte) (this.f26070d | 2);
        return this;
    }

    @Override // j4.AbstractC2331D
    public final j4.AbstractC2332E c() {
        java.lang.String str;
        if (this.f26070d == 3 && (str = this.f26067a) != null) {
            return new j4.C2328A(str, this.f26068b, this.f26069c, null);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.f26067a == null) {
            sb.append(" libraryName");
        }
        if ((this.f26070d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.f26070d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new java.lang.IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final j4.AbstractC2331D d(java.lang.String str) {
        this.f26067a = "common";
        return this;
    }
}
