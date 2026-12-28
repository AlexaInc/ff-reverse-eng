package H8;

/* loaded from: /home/user/ff_apk/classes3.dex */
class g implements H8.a {

    /* renamed from: a, reason: collision with root package name */
    protected final java.math.BigInteger f1548a;

    g(java.math.BigInteger bigInteger) {
        this.f1548a = bigInteger;
    }

    @Override // H8.a
    public int b() {
        return 1;
    }

    @Override // H8.a
    public java.math.BigInteger c() {
        return this.f1548a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H8.g) {
            return this.f1548a.equals(((H8.g) obj).f1548a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1548a.hashCode();
    }
}
