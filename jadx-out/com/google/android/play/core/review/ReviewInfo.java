package com.google.android.play.core.review;

@android.annotation.SuppressLint({"RestrictedApi"})
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class ReviewInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.play.core.review.ReviewInfo> CREATOR = new com.google.android.play.core.review.d();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    abstract android.app.PendingIntent i();

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable(i(), 0);
        parcel.writeInt(zzb() ? 1 : 0);
    }

    abstract boolean zzb();
}
