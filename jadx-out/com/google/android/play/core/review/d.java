package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d implements android.os.Parcelable.Creator {
    d() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return new com.google.android.play.core.review.zza((android.app.PendingIntent) parcel.readParcelable(com.google.android.play.core.review.ReviewInfo.class.getClassLoader()), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.play.core.review.ReviewInfo[i9];
    }
}
