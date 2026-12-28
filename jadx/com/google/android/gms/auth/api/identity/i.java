package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        PendingIntent pendingIntent = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        String str3 = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    pendingIntent = (PendingIntent) A3.a.p(parcel, D5, PendingIntent.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    arrayList = A3.a.s(parcel, D5);
                    break;
                case 5:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    i5 = A3.a.F(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new SaveAccountLinkingTokenRequest(pendingIntent, str, str2, arrayList, str3, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SaveAccountLinkingTokenRequest[i5];
    }
}
