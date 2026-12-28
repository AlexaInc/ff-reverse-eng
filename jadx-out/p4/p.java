package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class p implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        android.os.Bundle bundle = null;
        long j9 = 0;
        long j10 = 0;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.location.DetectedActivity.CREATOR);
            } else if (w9 == 2) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 3) {
                j10 = A3.a.H(parcel, D9);
            } else if (w9 == 4) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                bundle = A3.a.f(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.ActivityRecognitionResult(arrayList, j9, j10, i9, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.ActivityRecognitionResult[i9];
    }
}
