package X4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i extends g {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private final Object f3401a;

    i(Object obj) {
        this.f3401a = obj;
    }

    @Override // X4.g
    public Object b() {
        return this.f3401a;
    }

    @Override // X4.g
    public boolean c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f3401a.equals(((i) obj).f3401a);
        }
        return false;
    }

    public int hashCode() {
        return this.f3401a.hashCode() + 1502476572;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f3401a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
