package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f1 implements com.google.android.gms.common.api.a.d {

    /* renamed from: a, reason: collision with root package name */
    public final int f24440a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f24441b;

    /* synthetic */ f1(int i9, java.lang.String str, h4.e1 e1Var) {
        this.f24440a = i9;
        this.f24441b = str;
    }

    public static h4.d1 a() {
        return new h4.d1(null);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h4.f1)) {
            return false;
        }
        h4.f1 f1Var = (h4.f1) obj;
        return this.f24440a == f1Var.f24440a && z3.AbstractC3517i.a(this.f24441b, f1Var.f24441b);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f24440a), this.f24441b);
    }
}
