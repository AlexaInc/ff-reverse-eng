package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class p implements com.google.android.gms.common.api.a.d {

    /* renamed from: b, reason: collision with root package name */
    public static final z3.p f33082b = a().a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f33083a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f33084a;

        /* synthetic */ a(z3.s sVar) {
        }

        public z3.p a() {
            return new z3.p(this.f33084a, null);
        }

        public z3.p.a b(java.lang.String str) {
            this.f33084a = str;
            return this;
        }
    }

    /* synthetic */ p(java.lang.String str, z3.s sVar) {
        this.f33083a = str;
    }

    public static z3.p.a a() {
        return new z3.p.a(null);
    }

    public final android.os.Bundle b() {
        android.os.Bundle bundle = new android.os.Bundle();
        java.lang.String str = this.f33083a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z3.p) {
            return z3.AbstractC3517i.a(this.f33083a, ((z3.p) obj).f33083a);
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f33083a);
    }
}
