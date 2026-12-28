package com.google.android.gms.internal.measurement;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class L3 extends AbstractC0982i4 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f14315a;

    /* renamed from: b, reason: collision with root package name */
    private final X4.k f14316b;

    L3(Context context, X4.k kVar) {
        this.f14315a = context;
        this.f14316b = kVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0982i4
    final Context a() {
        return this.f14315a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0982i4
    final X4.k b() {
        return this.f14316b;
    }

    public final boolean equals(Object obj) {
        X4.k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0982i4) {
            AbstractC0982i4 abstractC0982i4 = (AbstractC0982i4) obj;
            if (this.f14315a.equals(abstractC0982i4.a()) && ((kVar = this.f14316b) != null ? kVar.equals(abstractC0982i4.b()) : abstractC0982i4.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f14315a.hashCode() ^ 1000003;
        X4.k kVar = this.f14316b;
        return (hashCode * 1000003) ^ (kVar == null ? 0 : kVar.hashCode());
    }

    public final String toString() {
        X4.k kVar = this.f14316b;
        return "FlagsContext{context=" + this.f14315a.toString() + ", hermeticFileOverrides=" + String.valueOf(kVar) + "}";
    }
}
