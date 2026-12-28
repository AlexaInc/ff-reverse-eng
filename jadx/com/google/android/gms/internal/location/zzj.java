package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.zzs;
import java.util.Collections;
import java.util.List;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzj extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final zzs f14205a;

    /* renamed from: b, reason: collision with root package name */
    final List f14206b;

    /* renamed from: c, reason: collision with root package name */
    final String f14207c;

    /* renamed from: d, reason: collision with root package name */
    static final List f14203d = Collections.EMPTY_LIST;

    /* renamed from: e, reason: collision with root package name */
    static final zzs f14204e = new zzs();
    public static final Parcelable.Creator<zzj> CREATOR = new d();

    zzj(zzs zzsVar, List list, String str) {
        this.f14205a = zzsVar;
        this.f14206b = list;
        this.f14207c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzj)) {
            return false;
        }
        zzj zzjVar = (zzj) obj;
        return AbstractC2544i.a(this.f14205a, zzjVar.f14205a) && AbstractC2544i.a(this.f14206b, zzjVar.f14206b) && AbstractC2544i.a(this.f14207c, zzjVar.f14207c);
    }

    public final int hashCode() {
        return this.f14205a.hashCode();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f14205a);
        String valueOf2 = String.valueOf(this.f14206b);
        String str = this.f14207c;
        int length = valueOf.length();
        StringBuilder sb = new StringBuilder(length + 77 + valueOf2.length() + String.valueOf(str).length());
        sb.append("DeviceOrientationRequestInternal{deviceOrientationRequest=");
        sb.append(valueOf);
        sb.append(", clients=");
        sb.append(valueOf2);
        sb.append(", tag='");
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f14205a, i5, false);
        A3.b.A(parcel, 2, this.f14206b, false);
        A3.b.w(parcel, 3, this.f14207c, false);
        A3.b.b(parcel, a5);
    }
}
