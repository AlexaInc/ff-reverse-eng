package h4;

import com.google.android.gms.common.api.a;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f1 implements a.d {

    /* renamed from: a, reason: collision with root package name */
    public final int f19183a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19184b;

    /* synthetic */ f1(int i5, String str, e1 e1Var) {
        this.f19183a = i5;
        this.f19184b = str;
    }

    public static d1 a() {
        return new d1(null);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return this.f19183a == f1Var.f19183a && AbstractC2544i.a(this.f19184b, f1Var.f19184b);
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f19183a), this.f19184b);
    }
}
