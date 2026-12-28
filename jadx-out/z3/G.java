package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class G implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.internal.RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArr = null;
        int[] iArr2 = null;
        boolean z9 = false;
        boolean z10 = false;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    rootTelemetryConfiguration = (com.google.android.gms.common.internal.RootTelemetryConfiguration) A3.a.p(parcel, D9, com.google.android.gms.common.internal.RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 3:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    iArr = A3.a.k(parcel, D9);
                    break;
                case 5:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 6:
                    iArr2 = A3.a.k(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.internal.ConnectionTelemetryConfiguration(rootTelemetryConfiguration, z9, z10, iArr, i9, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.internal.ConnectionTelemetryConfiguration[i9];
    }
}
