package com.google.android.gms.drive;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.drive.C0849h;
import com.google.android.gms.internal.drive.T0;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new J3.a();

    /* renamed from: a, reason: collision with root package name */
    private final long f13186a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13187b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13188c;

    /* renamed from: d, reason: collision with root package name */
    private volatile String f13189d = null;

    public zza(long j5, long j6, long j7) {
        AbstractC2546k.a(j5 != -1);
        AbstractC2546k.a(j6 != -1);
        AbstractC2546k.a(j7 != -1);
        this.f13186a = j5;
        this.f13187b = j6;
        this.f13188c = j7;
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zza.class) {
            zza zzaVar = (zza) obj;
            if (zzaVar.f13187b == this.f13187b && zzaVar.f13188c == this.f13188c && zzaVar.f13186a == this.f13186a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String valueOf = String.valueOf(this.f13186a);
        String valueOf2 = String.valueOf(this.f13187b);
        String valueOf3 = String.valueOf(this.f13188c);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append(valueOf);
        sb.append(valueOf2);
        sb.append(valueOf3);
        return sb.toString().hashCode();
    }

    public String toString() {
        if (this.f13189d == null) {
            String valueOf = String.valueOf(Base64.encodeToString(((C0849h) ((T0) C0849h.w().v(1).s(this.f13186a).t(this.f13187b).u(this.f13188c).q())).e(), 10));
            this.f13189d = valueOf.length() != 0 ? "ChangeSequenceNumber:".concat(valueOf) : new String("ChangeSequenceNumber:");
        }
        return this.f13189d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.r(parcel, 2, this.f13186a);
        b.r(parcel, 3, this.f13187b);
        b.r(parcel, 4, this.f13188c);
        b.b(parcel, a5);
    }
}
