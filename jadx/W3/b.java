package W3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.player.zze;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 2:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 3:
                    z7 = A3.a.x(parcel, D5);
                    break;
                case 4:
                    z8 = A3.a.x(parcel, D5);
                    break;
                case 5:
                    z9 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    z10 = A3.a.x(parcel, D5);
                    break;
                case 7:
                    z11 = A3.a.x(parcel, D5);
                    break;
                case 8:
                    z12 = A3.a.x(parcel, D5);
                    break;
                case 9:
                    z13 = A3.a.x(parcel, D5);
                    break;
                case 10:
                    z14 = A3.a.x(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zze(z5, z6, z7, z8, z9, z10, z11, z12, z13, z14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zze[i5];
    }
}
