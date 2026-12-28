package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.n;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbq> CREATOR = new h();

    /* renamed from: a, reason: collision with root package name */
    private final List f15682a;

    /* renamed from: b, reason: collision with root package name */
    private final PendingIntent f15683b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15684c;

    zzbq(List list, PendingIntent pendingIntent, String str) {
        this.f15682a = list == null ? n.j() : n.k(list);
        this.f15683b = pendingIntent;
        this.f15684c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.y(parcel, 1, this.f15682a, false);
        A3.b.u(parcel, 2, this.f15683b, i5, false);
        A3.b.w(parcel, 3, this.f15684c, false);
        A3.b.b(parcel, a5);
    }
}
