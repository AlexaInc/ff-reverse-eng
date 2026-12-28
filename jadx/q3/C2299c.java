package q3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;

/* renamed from: q3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2299c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 1) {
                A3.a.L(parcel, D5);
            } else {
                pendingIntent = (PendingIntent) A3.a.p(parcel, D5, PendingIntent.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new SaveAccountLinkingTokenResult(pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SaveAccountLinkingTokenResult[i5];
    }
}
