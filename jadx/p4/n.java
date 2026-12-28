package p4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzbx;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                arrayList = A3.a.u(parcel, D5, zzbx.CREATOR);
            } else if (w5 != 2) {
                A3.a.L(parcel, D5);
            } else {
                i5 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new SleepSegmentRequest(arrayList, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new SleepSegmentRequest[i5];
    }
}
