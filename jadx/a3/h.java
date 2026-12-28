package a3;

import a3.r;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends r {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f3877a;

    static final class b extends r.a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f3878a;

        b() {
        }

        @Override // a3.r.a
        public r a() {
            return new h(this.f3878a);
        }

        @Override // a3.r.a
        public r.a b(Integer num) {
            this.f3878a = num;
            return this;
        }
    }

    @Override // a3.r
    public Integer b() {
        return this.f3877a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        Integer num = this.f3877a;
        Integer b5 = ((r) obj).b();
        return num == null ? b5 == null : num.equals(b5);
    }

    public int hashCode() {
        Integer num = this.f3877a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f3877a + "}";
    }

    private h(Integer num) {
        this.f3877a = num;
    }
}
