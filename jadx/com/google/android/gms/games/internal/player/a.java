package com.google.android.gms.games.internal.player;

import A3.b;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    static void a(MostRecentGameInfoEntity mostRecentGameInfoEntity, Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 1, mostRecentGameInfoEntity.b(), false);
        b.w(parcel, 2, mostRecentGameInfoEntity.f(), false);
        b.r(parcel, 3, mostRecentGameInfoEntity.zza());
        b.u(parcel, 4, mostRecentGameInfoEntity.c(), i5, false);
        b.u(parcel, 5, mostRecentGameInfoEntity.a(), i5, false);
        b.u(parcel, 6, mostRecentGameInfoEntity.zzb(), i5, false);
        b.b(parcel, a5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        Uri uri = null;
        Uri uri2 = null;
        Uri uri3 = null;
        long j5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 3:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 4:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 5:
                    uri2 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 6:
                    uri3 = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new MostRecentGameInfoEntity(str, str2, j5, uri, uri2, uri3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new MostRecentGameInfoEntity[i5];
    }
}
