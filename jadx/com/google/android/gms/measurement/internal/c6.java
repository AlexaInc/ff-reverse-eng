package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c6 implements Parcelable.Creator {
    static void a(zzqb zzqbVar, Parcel parcel, int i5) {
        int i6 = zzqbVar.f16735a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.w(parcel, 2, zzqbVar.f16736b, false);
        A3.b.r(parcel, 3, zzqbVar.f16737c);
        A3.b.s(parcel, 4, zzqbVar.f16738d, false);
        A3.b.l(parcel, 5, null, false);
        A3.b.w(parcel, 6, zzqbVar.f16739e, false);
        A3.b.w(parcel, 7, zzqbVar.f16740f, false);
        A3.b.j(parcel, 8, zzqbVar.f16741g, false);
        A3.b.b(parcel, a5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        Long l5 = null;
        Float f5 = null;
        String str2 = null;
        String str3 = null;
        Double d5 = null;
        long j5 = 0;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 4:
                    l5 = A3.a.I(parcel, D5);
                    break;
                case 5:
                    f5 = A3.a.C(parcel, D5);
                    break;
                case 6:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    d5 = A3.a.A(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzqb(i5, str, j5, l5, f5, str2, str3, d5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzqb[i5];
    }
}
