package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class x implements android.os.Parcelable.Creator {
    x() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return new com.google.android.gms.common.internal.BinderWrapper(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.internal.BinderWrapper[i9];
    }
}
