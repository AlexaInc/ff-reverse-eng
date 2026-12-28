package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new R3.g();

    /* renamed from: a, reason: collision with root package name */
    private final String f13365a;

    public zzag(String str) {
        this.f13365a = (String) AbstractC2546k.l(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzag) {
            return this.f13365a.equals(((zzag) obj).f13365a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13365a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f13365a, false);
        A3.b.b(parcel, a5);
    }
}
