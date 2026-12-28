package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i extends X4.g {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f5620a;

    i(java.lang.Object obj) {
        this.f5620a = obj;
    }

    @Override // X4.g
    public java.lang.Object b() {
        return this.f5620a;
    }

    @Override // X4.g
    public boolean c() {
        return true;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof X4.i) {
            return this.f5620a.equals(((X4.i) obj).f5620a);
        }
        return false;
    }

    public int hashCode() {
        return this.f5620a.hashCode() + 1502476572;
    }

    public java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f5620a);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
