package J3;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        DriveId driveId = null;
        String str = null;
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) A3.a.p(parcel, D5, ParcelFileDescriptor.CREATOR);
            } else if (w5 == 3) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 4) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 == 5) {
                driveId = (DriveId) A3.a.p(parcel, D5, DriveId.CREATOR);
            } else if (w5 == 7) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 != 8) {
                A3.a.L(parcel, D5);
            } else {
                str = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new Contents(parcelFileDescriptor, i5, i6, driveId, z5, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new Contents[i5];
    }
}
