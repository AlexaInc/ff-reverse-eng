package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"RestrictedApi"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator<ReviewInfo> CREATOR = new d();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    abstract PendingIntent i();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable(i(), 0);
        parcel.writeInt(zzb() ? 1 : 0);
    }

    abstract boolean zzb();
}
