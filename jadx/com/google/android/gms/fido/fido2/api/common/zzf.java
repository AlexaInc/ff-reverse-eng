package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new R3.p();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13372a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13373b;

    public zzf(byte[] bArr, byte[] bArr2) {
        this.f13372a = bArr;
        this.f13373b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return Arrays.equals(this.f13372a, zzfVar.f13372a) && Arrays.equals(this.f13373b, zzfVar.f13373b);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13372a, this.f13373b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 1, this.f13372a, false);
        A3.b.g(parcel, 2, this.f13373b, false);
        A3.b.b(parcel, a5);
    }
}
