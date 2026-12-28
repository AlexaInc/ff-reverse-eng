package E3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.common.Feature.CREATOR);
            } else if (w9 == 2) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 == 3) {
                str = A3.a.q(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                str2 = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest(arrayList, z9, str, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest[i9];
    }
}
