package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class O {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24396a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.Status f24397b;

    private O(com.google.android.gms.common.api.Status status, java.lang.String str) {
        this.f24397b = status;
        this.f24396a = str;
    }

    public static h4.O b(com.google.android.gms.common.api.Status status) {
        z3.AbstractC3519k.a(!status.N2());
        return new h4.O(status, null);
    }

    public static h4.O c(java.lang.String str) {
        return new h4.O(com.google.android.gms.common.api.Status.f15802f, str);
    }

    public final android.app.PendingIntent a() {
        return this.f24397b.J2();
    }

    public final java.lang.String d() {
        return this.f24396a;
    }

    public final boolean e() {
        return this.f24397b.N2();
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4.O)) {
            return false;
        }
        h4.O o9 = (h4.O) obj;
        return z3.AbstractC3517i.a(this.f24397b, o9.f24397b) && z3.AbstractC3517i.a(this.f24396a, o9.f24396a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f24397b, this.f24396a);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("status", this.f24397b).a("gameRunToken", this.f24396a).toString();
    }
}
