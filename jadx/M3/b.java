package M3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import com.google.android.gms.drive.metadata.internal.zzc;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        CustomPropertyKey customPropertyKey = null;
        String str = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                customPropertyKey = (CustomPropertyKey) A3.a.p(parcel, D5, CustomPropertyKey.CREATOR);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                str = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzc(customPropertyKey, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzc[i5];
    }
}
