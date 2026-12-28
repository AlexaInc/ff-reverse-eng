package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.app.PendingIntent pendingIntent = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.util.ArrayList arrayList = null;
        java.lang.String str3 = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 5:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    i9 = A3.a.F(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest(pendingIntent, str, str2, arrayList, str3, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest[i9];
    }
}
