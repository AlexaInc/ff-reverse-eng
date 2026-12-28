package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new w();

    /* renamed from: a, reason: collision with root package name */
    private final long f13376a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13377b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13378c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f13379d;

    zzq(long j5, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f13376a = j5;
        this.f13377b = (byte[]) AbstractC2546k.l(bArr);
        this.f13378c = (byte[]) AbstractC2546k.l(bArr2);
        this.f13379d = (byte[]) AbstractC2546k.l(bArr3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.f13376a == zzqVar.f13376a && Arrays.equals(this.f13377b, zzqVar.f13377b) && Arrays.equals(this.f13378c, zzqVar.f13378c) && Arrays.equals(this.f13379d, zzqVar.f13379d);
    }

    public final int hashCode() {
        return AbstractC2544i.b(Long.valueOf(this.f13376a), this.f13377b, this.f13378c, this.f13379d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, this.f13376a);
        A3.b.g(parcel, 2, this.f13377b, false);
        A3.b.g(parcel, 3, this.f13378c, false);
        A3.b.g(parcel, 4, this.f13379d, false);
        A3.b.b(parcel, a5);
    }
}
