package com.squareup.wire;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AndroidMessage<M extends com.squareup.wire.b, B> extends com.squareup.wire.b implements android.os.Parcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeByteArray(i());
    }
}
