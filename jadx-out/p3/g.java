package p3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g implements com.google.android.gms.common.api.a.d {

    /* renamed from: d, reason: collision with root package name */
    public static final p3.g f30166d = new p3.g(new p3.f());

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30167a = null;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f30168b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f30169c;

    public g(p3.f fVar) {
        this.f30168b = fVar.f30164a.booleanValue();
        this.f30169c = fVar.f30165b;
    }

    static /* bridge */ /* synthetic */ java.lang.String b(p3.g gVar) {
        java.lang.String str = gVar.f30167a;
        return null;
    }

    public final android.os.Bundle a() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", this.f30168b);
        bundle.putString("log_session_id", this.f30169c);
        return bundle;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p3.g)) {
            return false;
        }
        p3.g gVar = (p3.g) obj;
        java.lang.String str = gVar.f30167a;
        return z3.AbstractC3517i.a(null, null) && this.f30168b == gVar.f30168b && z3.AbstractC3517i.a(this.f30169c, gVar.f30169c);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(null, java.lang.Boolean.valueOf(this.f30168b), this.f30169c);
    }
}
