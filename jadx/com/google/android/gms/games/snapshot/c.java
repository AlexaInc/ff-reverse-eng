package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        Long l5 = null;
        BitmapTeleporter bitmapTeleporter = null;
        Uri uri = null;
        Long l6 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 2) {
                l5 = A3.a.I(parcel, D5);
            } else if (w5 == 4) {
                uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
            } else if (w5 == 5) {
                bitmapTeleporter = (BitmapTeleporter) A3.a.p(parcel, D5, BitmapTeleporter.CREATOR);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                l6 = A3.a.I(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new SnapshotMetadataChangeEntity(str, l5, bitmapTeleporter, uri, l6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SnapshotMetadataChangeEntity[i5];
    }
}
