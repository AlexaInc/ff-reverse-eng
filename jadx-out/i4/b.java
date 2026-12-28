package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.api.Status status = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 1) {
                A3.a.L(parcel, D9);
            } else {
                status = (com.google.android.gms.common.api.Status) A3.a.p(parcel, D9, com.google.android.gms.common.api.Status.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.location.zzaa(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.location.zzaa[i9];
    }
}
