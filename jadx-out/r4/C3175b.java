package r4;

/* renamed from: r4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3175b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.os.Bundle bundle = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 1) {
                A3.a.L(parcel, D9);
            } else {
                bundle = A3.a.f(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzap(bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzap[i9];
    }
}
