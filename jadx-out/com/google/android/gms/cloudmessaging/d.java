package com.google.android.gms.cloudmessaging;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d implements android.os.Parcelable.Creator {
    d() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return new com.google.android.gms.cloudmessaging.zzd(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.cloudmessaging.zzd[i9];
    }
}
