package p4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionRequest;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        String str = null;
        ArrayList arrayList2 = null;
        String str2 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                arrayList = A3.a.u(parcel, D5, ActivityTransition.CREATOR);
            } else if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                arrayList2 = A3.a.u(parcel, D5, ClientIdentity.CREATOR);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                str2 = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new ActivityTransitionRequest(arrayList, str, arrayList2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new ActivityTransitionRequest[i5];
    }
}
