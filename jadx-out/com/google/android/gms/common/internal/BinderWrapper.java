package com.google.android.gms.common.internal;

@com.google.android.gms.common.annotation.KeepName
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BinderWrapper implements android.os.Parcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.BinderWrapper> CREATOR = new com.google.android.gms.common.internal.x();

    /* renamed from: a, reason: collision with root package name */
    private final android.os.IBinder f15886a;

    public BinderWrapper(android.os.IBinder iBinder) {
        this.f15886a = iBinder;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeStrongBinder(this.f15886a);
    }
}
