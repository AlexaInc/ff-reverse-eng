package T3;

import com.google.android.gms.internal.games_v2.zzau;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final String f2556a;

    private k(String str) {
        this.f2556a = str;
    }

    public static k b(zzau zzauVar) {
        return new k(zzauVar.zza());
    }

    public String a() {
        return this.f2556a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return Objects.equals(this.f2556a, ((k) obj).f2556a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f2556a});
    }
}
