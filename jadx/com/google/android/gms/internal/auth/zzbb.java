package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbb> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    final int f13713a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final String f13714b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f13715c;

    zzbb(int i5, String str, PendingIntent pendingIntent) {
        this.f13714b = (String) AbstractC2546k.l(str);
        this.f13715c = (PendingIntent) AbstractC2546k.l(pendingIntent);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f13713a);
        A3.b.w(parcel, 2, this.f13714b, false);
        A3.b.u(parcel, 3, this.f13715c, i5, false);
        A3.b.b(parcel, a5);
    }
}
