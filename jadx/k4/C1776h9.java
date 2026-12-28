package k4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzj;

/* renamed from: k4.h9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1776h9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 3:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 4:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 5:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    i9 = A3.a.F(parcel, D5);
                    break;
                case 7:
                    i10 = A3.a.F(parcel, D5);
                    break;
                case 8:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 9:
                    str = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzj(i5, i6, i7, i8, i9, i10, z5, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzj[i5];
    }
}
