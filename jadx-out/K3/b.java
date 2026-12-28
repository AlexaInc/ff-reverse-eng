package K3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.events.zze zzeVar = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 3) {
                A3.a.L(parcel, D9);
            } else {
                zzeVar = (com.google.android.gms.drive.events.zze) A3.a.p(parcel, D9, com.google.android.gms.drive.events.zze.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.events.zzb(zzeVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.events.zzb[i9];
    }
}
