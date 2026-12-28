package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c6 implements android.os.Parcelable.Creator {
    static void a(com.google.android.gms.measurement.internal.zzqb zzqbVar, android.os.Parcel parcel, int i9) {
        int i10 = zzqbVar.f19818a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, zzqbVar.f19819b, false);
        A3.b.r(parcel, 3, zzqbVar.f19820c);
        A3.b.s(parcel, 4, zzqbVar.f19821d, false);
        A3.b.l(parcel, 5, null, false);
        A3.b.w(parcel, 6, zzqbVar.f19822e, false);
        A3.b.w(parcel, 7, zzqbVar.f19823f, false);
        A3.b.j(parcel, 8, zzqbVar.f19824g, false);
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.Long l9 = null;
        java.lang.Float f9 = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.Double d9 = null;
        long j9 = 0;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 4:
                    l9 = A3.a.I(parcel, D9);
                    break;
                case 5:
                    f9 = A3.a.C(parcel, D9);
                    break;
                case 6:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    d9 = A3.a.A(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzqb(i9, str, j9, l9, f9, str2, str3, d9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzqb[i9];
    }
}
