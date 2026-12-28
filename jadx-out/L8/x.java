package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class x<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Z7.D f2294a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f2295b;

    /* renamed from: c, reason: collision with root package name */
    private final Z7.E f2296c;

    private x(Z7.D d9, java.lang.Object obj, Z7.E e9) {
        this.f2294a = d9;
        this.f2295b = obj;
        this.f2296c = e9;
    }

    public static L8.x c(Z7.E e9, Z7.D d9) {
        j$.util.Objects.requireNonNull(e9, "body == null");
        j$.util.Objects.requireNonNull(d9, "rawResponse == null");
        if (d9.m()) {
            throw new java.lang.IllegalArgumentException("rawResponse should not be successful response");
        }
        return new L8.x(d9, null, e9);
    }

    public static L8.x h(java.lang.Object obj, Z7.D d9) {
        j$.util.Objects.requireNonNull(d9, "rawResponse == null");
        if (d9.m()) {
            return new L8.x(d9, obj, null);
        }
        throw new java.lang.IllegalArgumentException("rawResponse must be successful response");
    }

    public java.lang.Object a() {
        return this.f2295b;
    }

    public int b() {
        return this.f2294a.e();
    }

    public Z7.E d() {
        return this.f2296c;
    }

    public Z7.u e() {
        return this.f2294a.k();
    }

    public boolean f() {
        return this.f2294a.m();
    }

    public java.lang.String g() {
        return this.f2294a.n();
    }

    public java.lang.String toString() {
        return this.f2294a.toString();
    }
}
