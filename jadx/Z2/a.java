package Z2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f3668a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3669b;

    /* renamed from: c, reason: collision with root package name */
    private final f f3670c;

    /* renamed from: d, reason: collision with root package name */
    private final g f3671d;

    a(Integer num, Object obj, f fVar, g gVar, e eVar) {
        this.f3668a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f3669b = obj;
        if (fVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f3670c = fVar;
        this.f3671d = gVar;
    }

    @Override // Z2.d
    public Integer a() {
        return this.f3668a;
    }

    @Override // Z2.d
    public e b() {
        return null;
    }

    @Override // Z2.d
    public Object c() {
        return this.f3669b;
    }

    @Override // Z2.d
    public f d() {
        return this.f3670c;
    }

    @Override // Z2.d
    public g e() {
        return this.f3671d;
    }

    public boolean equals(Object obj) {
        g gVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f3668a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f3669b.equals(dVar.c()) && this.f3670c.equals(dVar.d()) && ((gVar = this.f3671d) != null ? gVar.equals(dVar.e()) : dVar.e() == null)) {
                    dVar.b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f3668a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f3669b.hashCode()) * 1000003) ^ this.f3670c.hashCode()) * 1000003;
        g gVar = this.f3671d;
        return (hashCode ^ (gVar != null ? gVar.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f3668a + ", payload=" + this.f3669b + ", priority=" + this.f3670c + ", productData=" + this.f3671d + ", eventContext=" + ((Object) null) + "}";
    }
}
