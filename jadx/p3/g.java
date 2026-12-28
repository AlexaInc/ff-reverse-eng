package p3;

import android.os.Bundle;
import com.google.android.gms.common.api.a;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g implements a.d {

    /* renamed from: d, reason: collision with root package name */
    public static final g f22838d = new g(new f());

    /* renamed from: a, reason: collision with root package name */
    private final String f22839a = null;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f22840b;

    /* renamed from: c, reason: collision with root package name */
    private final String f22841c;

    public g(f fVar) {
        this.f22840b = fVar.f22836a.booleanValue();
        this.f22841c = fVar.f22837b;
    }

    static /* bridge */ /* synthetic */ String b(g gVar) {
        String str = gVar.f22839a;
        return null;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", this.f22840b);
        bundle.putString("log_session_id", this.f22841c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        String str = gVar.f22839a;
        return AbstractC2544i.a(null, null) && this.f22840b == gVar.f22840b && AbstractC2544i.a(this.f22841c, gVar.f22841c);
    }

    public final int hashCode() {
        return AbstractC2544i.b(null, Boolean.valueOf(this.f22840b), this.f22841c);
    }
}
