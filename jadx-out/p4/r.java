package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class r implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        java.lang.String str = null;
        java.util.ArrayList arrayList2 = null;
        java.lang.String str2 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.location.ActivityTransition.CREATOR);
            } else if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                arrayList2 = A3.a.u(parcel, D9, com.google.android.gms.common.internal.ClientIdentity.CREATOR);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                str2 = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.ActivityTransitionRequest(arrayList, str, arrayList2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.ActivityTransitionRequest[i9];
    }
}
