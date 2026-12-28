package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.HashSet;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new R3.r();

    /* renamed from: a, reason: collision with root package name */
    private final List f13380a;

    public zzs(List list) {
        this.f13380a = (List) AbstractC2546k.l(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.f13380a.containsAll(zzsVar.f13380a) && zzsVar.f13380a.containsAll(this.f13380a);
    }

    public final int hashCode() {
        return AbstractC2544i.b(new HashSet(this.f13380a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f13380a, false);
        A3.b.b(parcel, a5);
    }
}
