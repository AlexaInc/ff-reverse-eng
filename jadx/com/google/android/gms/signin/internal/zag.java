package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import t4.C2401d;
import w3.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zag extends AbstractSafeParcelable implements i {
    public static final Parcelable.Creator<zag> CREATOR = new C2401d();

    /* renamed from: a, reason: collision with root package name */
    private final List f16783a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16784b;

    public zag(List list, String str) {
        this.f16783a = list;
        this.f16784b = str;
    }

    @Override // w3.i
    public final Status getStatus() {
        return this.f16784b != null ? Status.f12719f : Status.f12723j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        List list = this.f16783a;
        int a5 = A3.b.a(parcel);
        A3.b.y(parcel, 1, list, false);
        A3.b.w(parcel, 2, this.f16784b, false);
        A3.b.b(parcel, a5);
    }
}
