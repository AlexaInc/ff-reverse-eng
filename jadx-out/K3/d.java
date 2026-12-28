package K3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.internal.drive.zzh zzhVar = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 2) {
                A3.a.L(parcel, D9);
            } else {
                zzhVar = (com.google.android.gms.internal.drive.zzh) A3.a.p(parcel, D9, com.google.android.gms.internal.drive.zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.events.zzr(zzhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.events.zzr[i9];
    }
}
