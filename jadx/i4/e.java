package i4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzbe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        double d5 = 0.0d;
        double d6 = 0.0d;
        long j5 = 0;
        int i5 = 0;
        short s5 = 0;
        float f5 = 0.0f;
        int i6 = 0;
        int i7 = -1;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 3:
                    s5 = A3.a.J(parcel, D5);
                    break;
                case 4:
                    d5 = A3.a.z(parcel, D5);
                    break;
                case 5:
                    d6 = A3.a.z(parcel, D5);
                    break;
                case 6:
                    f5 = A3.a.B(parcel, D5);
                    break;
                case 7:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 8:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 9:
                    i7 = A3.a.F(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzbe(str, i5, s5, d5, d6, f5, j5, i6, i7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new zzbe[i5];
    }
}
