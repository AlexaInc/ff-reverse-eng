package T3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4347a;

    private k(java.lang.String str) {
        this.f4347a = str;
    }

    public static T3.k b(com.google.android.gms.internal.games_v2.zzau zzauVar) {
        return new T3.k(zzauVar.zza());
    }

    public java.lang.String a() {
        return this.f4347a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof T3.k) {
            return j$.util.Objects.equals(this.f4347a, ((T3.k) obj).f4347a);
        }
        return false;
    }

    public final int hashCode() {
        return j$.util.Objects.hash(this.f4347a);
    }
}
