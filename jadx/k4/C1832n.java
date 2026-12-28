package k4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;

/* renamed from: k4.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1832n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 3) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 == 4) {
                i7 = A3.a.F(parcel, D5);
            } else if (w5 == 5) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                i8 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzan(i5, i6, i7, j5, i8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzan[i5];
    }
}
