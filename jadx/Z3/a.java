package Z3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.video.VideoCapabilities;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        boolean[] zArr = null;
        boolean[] zArr2 = null;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 == 2) {
                z6 = A3.a.x(parcel, D5);
            } else if (w5 == 3) {
                z7 = A3.a.x(parcel, D5);
            } else if (w5 == 4) {
                zArr = A3.a.e(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                zArr2 = A3.a.e(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new VideoCapabilities(z5, z6, z7, zArr, zArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new VideoCapabilities[i5];
    }
}
