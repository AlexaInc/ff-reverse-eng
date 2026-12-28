package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        float f5 = 0.0f;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 4:
                    str = A3.a.q(parcel, D5);
                    break;
                case 5:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    arrayList = A3.a.s(parcel, D5);
                    break;
                case 8:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 10:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 11:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 12:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 13:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 14:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 15:
                    f5 = A3.a.B(parcel, D5);
                    break;
                case 16:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 17:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 18:
                    z5 = A3.a.x(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new WakeLockEvent(i5, j5, i6, str, i7, arrayList, str2, j6, i8, str3, str4, f5, j7, str5, z5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new WakeLockEvent[i5];
    }
}
