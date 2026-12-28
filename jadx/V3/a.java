package V3;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.game.ScreenshotEntity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        Uri uri = null;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
            } else if (w5 == 2) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                i6 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new ScreenshotEntity(uri, i5, i6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ScreenshotEntity[i5];
    }
}
