package Z2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b extends g {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f3672a;

    b(Integer num) {
        this.f3672a = num;
    }

    @Override // Z2.g
    public Integer a() {
        return this.f3672a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        Integer num = this.f3672a;
        Integer a5 = ((g) obj).a();
        return num == null ? a5 == null : num.equals(a5);
    }

    public int hashCode() {
        Integer num = this.f3672a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f3672a + "}";
    }
}
