package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new R3.q();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13374a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13375b;

    public zzh(boolean z5, byte[] bArr) {
        this.f13374a = z5;
        this.f13375b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.f13374a == zzhVar.f13374a && Arrays.equals(this.f13375b, zzhVar.f13375b);
    }

    public final int hashCode() {
        return AbstractC2544i.b(Boolean.valueOf(this.f13374a), this.f13375b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f13374a);
        A3.b.g(parcel, 2, this.f13375b, false);
        A3.b.b(parcel, a5);
    }
}
