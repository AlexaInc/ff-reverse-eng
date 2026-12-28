package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d implements android.os.Parcelable.Creator {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.api.d f15819b = new com.google.android.gms.common.api.d(new com.google.android.gms.common.api.e());

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Parcelable.Creator f15820a;

    private d(android.os.Parcelable.Creator creator) {
        this.f15820a = creator;
    }

    public static com.google.android.gms.common.api.d a() {
        return f15819b;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return com.google.android.gms.common.api.e.a(parcel);
        }
        parcel.setDataPosition(dataPosition - 4);
        return com.google.android.gms.common.api.ApiMetadata.I2();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.api.ApiMetadata[i9];
    }
}
