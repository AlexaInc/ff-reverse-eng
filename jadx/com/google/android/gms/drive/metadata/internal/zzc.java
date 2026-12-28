package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new M3.b();

    /* renamed from: a, reason: collision with root package name */
    final CustomPropertyKey f13137a;

    /* renamed from: b, reason: collision with root package name */
    final String f13138b;

    public zzc(CustomPropertyKey customPropertyKey, String str) {
        AbstractC2546k.m(customPropertyKey, "key");
        this.f13137a = customPropertyKey;
        this.f13138b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zzc.class) {
            zzc zzcVar = (zzc) obj;
            if (AbstractC2544i.a(this.f13137a, zzcVar.f13137a) && AbstractC2544i.a(this.f13138b, zzcVar.f13138b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13137a, this.f13138b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f13137a, i5, false);
        A3.b.w(parcel, 3, this.f13138b, false);
        A3.b.b(parcel, a5);
    }
}
