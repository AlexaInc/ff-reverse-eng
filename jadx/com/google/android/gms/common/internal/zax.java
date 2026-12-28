package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    final int f12935a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12936b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12937c;

    /* renamed from: d, reason: collision with root package name */
    private final Scope[] f12938d;

    zax(int i5, int i6, int i7, Scope[] scopeArr) {
        this.f12935a = i5;
        this.f12936b = i6;
        this.f12937c = i7;
        this.f12938d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12935a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.n(parcel, 2, this.f12936b);
        A3.b.n(parcel, 3, this.f12937c);
        A3.b.z(parcel, 4, this.f12938d, i5, false);
        A3.b.b(parcel, a5);
    }
}
