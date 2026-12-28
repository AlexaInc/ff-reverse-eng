package W3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.internal.player.ProfileSettingsEntity;
import com.google.android.gms.games.internal.player.StockProfileImageEntity;
import com.google.android.gms.games.internal.player.zzh;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Status status = null;
        String str = null;
        StockProfileImageEntity stockProfileImageEntity = null;
        zzh zzhVar = null;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        int i5 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i6 = 0;
        int i7 = 0;
        boolean z12 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    status = (Status) A3.a.p(parcel, D5, Status.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 4:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 5:
                    z7 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    stockProfileImageEntity = (StockProfileImageEntity) A3.a.p(parcel, D5, StockProfileImageEntity.CREATOR);
                    break;
                case 7:
                    z8 = A3.a.x(parcel, D5);
                    break;
                case 8:
                    z9 = A3.a.x(parcel, D5);
                    break;
                case 9:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 10:
                    z10 = A3.a.x(parcel, D5);
                    break;
                case 11:
                    z11 = A3.a.x(parcel, D5);
                    break;
                case 12:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 13:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 14:
                    z12 = A3.a.x(parcel, D5);
                    break;
                case 15:
                    zzhVar = (zzh) A3.a.p(parcel, D5, zzh.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new ProfileSettingsEntity(status, str, z5, z6, z7, stockProfileImageEntity, z8, z9, i5, z10, z11, i6, i7, z12, zzhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ProfileSettingsEntity[i5];
    }
}
