package p4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.SleepClassifyEvent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z5 = false;
        int i12 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 3:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 4:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 5:
                    i9 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    i10 = A3.a.F(parcel, D5);
                    break;
                case 7:
                    i11 = A3.a.F(parcel, D5);
                    break;
                case 8:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 9:
                    i12 = A3.a.F(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new SleepClassifyEvent(i5, i6, i7, i8, i9, i10, i11, z5, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new SleepClassifyEvent[i5];
    }
}
