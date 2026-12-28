package Z3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.video.VideoConfiguration;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 == 7) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 == 8) {
                z6 = A3.a.x(parcel, D5);
            } else if (w5 != 9) {
                A3.a.L(parcel, D5);
            } else {
                z7 = A3.a.x(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new VideoConfiguration(i5, i6, z5, z6, z7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new VideoConfiguration[i5];
    }
}
