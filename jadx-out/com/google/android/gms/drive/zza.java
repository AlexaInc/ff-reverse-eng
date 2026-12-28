package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public class zza extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.zza> CREATOR = new J3.a();

    /* renamed from: a, reason: collision with root package name */
    private final long f16269a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16270b;

    /* renamed from: c, reason: collision with root package name */
    private final long f16271c;

    /* renamed from: d, reason: collision with root package name */
    private volatile java.lang.String f16272d = null;

    public zza(long j9, long j10, long j11) {
        z3.AbstractC3519k.a(j9 != -1);
        z3.AbstractC3519k.a(j10 != -1);
        z3.AbstractC3519k.a(j11 != -1);
        this.f16269a = j9;
        this.f16270b = j10;
        this.f16271c = j11;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != null && obj.getClass() == com.google.android.gms.drive.zza.class) {
            com.google.android.gms.drive.zza zzaVar = (com.google.android.gms.drive.zza) obj;
            if (zzaVar.f16270b == this.f16270b && zzaVar.f16271c == this.f16271c && zzaVar.f16269a == this.f16269a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f16269a);
        java.lang.String valueOf2 = java.lang.String.valueOf(this.f16270b);
        java.lang.String valueOf3 = java.lang.String.valueOf(this.f16271c);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(valueOf).length() + java.lang.String.valueOf(valueOf2).length() + java.lang.String.valueOf(valueOf3).length());
        sb.append(valueOf);
        sb.append(valueOf2);
        sb.append(valueOf3);
        return sb.toString().hashCode();
    }

    public java.lang.String toString() {
        if (this.f16272d == null) {
            java.lang.String valueOf = java.lang.String.valueOf(android.util.Base64.encodeToString(((com.google.android.gms.internal.drive.C1209h) ((com.google.android.gms.internal.drive.T0) com.google.android.gms.internal.drive.C1209h.w().v(1).s(this.f16269a).t(this.f16270b).u(this.f16271c).q())).e(), 10));
            this.f16272d = valueOf.length() != 0 ? "ChangeSequenceNumber:".concat(valueOf) : new java.lang.String("ChangeSequenceNumber:");
        }
        return this.f16272d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 2, this.f16269a);
        A3.b.r(parcel, 3, this.f16270b);
        A3.b.r(parcel, 4, this.f16271c);
        A3.b.b(parcel, a9);
    }
}
