package W3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.player.zzh;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 1) {
                A3.a.L(parcel, D5);
            } else {
                str = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzh(str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzh[i5];
    }
}
