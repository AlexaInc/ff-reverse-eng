package Z2;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b extends Z2.g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f5956a;

    b(java.lang.Integer num) {
        this.f5956a = num;
    }

    @Override // Z2.g
    public java.lang.Integer a() {
        return this.f5956a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Z2.g)) {
            return false;
        }
        java.lang.Integer num = this.f5956a;
        java.lang.Integer a9 = ((Z2.g) obj).a();
        return num == null ? a9 == null : num.equals(a9);
    }

    public int hashCode() {
        java.lang.Integer num = this.f5956a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public java.lang.String toString() {
        return "ProductData{productId=" + this.f5956a + "}";
    }
}
