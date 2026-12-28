package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d implements Parcelable.Creator {

    /* renamed from: b, reason: collision with root package name */
    private static final d f12736b = new d(new e());

    /* renamed from: a, reason: collision with root package name */
    private final Parcelable.Creator f12737a;

    private d(Parcelable.Creator creator) {
        this.f12737a = creator;
    }

    public static d a() {
        return f12736b;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return e.a(parcel);
        }
        parcel.setDataPosition(dataPosition - 4);
        return ApiMetadata.I2();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new ApiMetadata[i5];
    }
}
