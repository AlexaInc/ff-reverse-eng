package z3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        long j5 = 0;
        long j6 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = -1;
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
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 5:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 6:
                    str = A3.a.q(parcel, D5);
                    break;
                case 7:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 9:
                    i9 = A3.a.F(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new MethodInvocation(i5, i6, i7, j5, j6, str, str2, i8, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new MethodInvocation[i5];
    }
}
