package s7;

/* renamed from: s7.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3247t implements java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f30741a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f30742b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f30743c;

    public C3247t(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        this.f30741a = obj;
        this.f30742b = obj2;
        this.f30743c = obj3;
    }

    public final java.lang.Object a() {
        return this.f30741a;
    }

    public final java.lang.Object b() {
        return this.f30742b;
    }

    public final java.lang.Object c() {
        return this.f30743c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s7.C3247t)) {
            return false;
        }
        s7.C3247t c3247t = (s7.C3247t) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f30741a, c3247t.f30741a) && kotlin.jvm.internal.Intrinsics.a(this.f30742b, c3247t.f30742b) && kotlin.jvm.internal.Intrinsics.a(this.f30743c, c3247t.f30743c);
    }

    public int hashCode() {
        java.lang.Object obj = this.f30741a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        java.lang.Object obj2 = this.f30742b;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        java.lang.Object obj3 = this.f30743c;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public java.lang.String toString() {
        return '(' + this.f30741a + ", " + this.f30742b + ", " + this.f30743c + ')';
    }
}
