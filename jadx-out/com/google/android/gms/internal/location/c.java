package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.internal.location.zzba zzbaVar = null;
        android.os.IBinder iBinder = null;
        android.app.PendingIntent pendingIntent = null;
        android.os.IBinder iBinder2 = null;
        android.os.IBinder iBinder3 = null;
        int i9 = 1;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    zzbaVar = (com.google.android.gms.internal.location.zzba) A3.a.p(parcel, D9, com.google.android.gms.internal.location.zzba.CREATOR);
                    break;
                case 3:
                    iBinder = A3.a.E(parcel, D9);
                    break;
                case 4:
                    pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinder2 = A3.a.E(parcel, D9);
                    break;
                case 6:
                    iBinder3 = A3.a.E(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.location.zzbc(i9, zzbaVar, iBinder, pendingIntent, iBinder2, iBinder3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.location.zzbc[i9];
    }
}
