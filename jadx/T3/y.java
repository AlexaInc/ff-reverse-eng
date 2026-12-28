package T3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.PlayerLevel;
import com.google.android.gms.games.PlayerLevelInfo;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        PlayerLevel playerLevel = null;
        PlayerLevel playerLevel2 = null;
        long j5 = 0;
        long j6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 == 2) {
                j6 = A3.a.H(parcel, D5);
            } else if (w5 == 3) {
                playerLevel = (PlayerLevel) A3.a.p(parcel, D5, PlayerLevel.CREATOR);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                playerLevel2 = (PlayerLevel) A3.a.p(parcel, D5, PlayerLevel.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new PlayerLevelInfo(j5, j6, playerLevel, playerLevel2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new PlayerLevelInfo[i5];
    }
}
