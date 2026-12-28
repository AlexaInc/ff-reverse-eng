package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzfl extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final long f14082a;

    /* renamed from: b, reason: collision with root package name */
    final long f14083b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14084c;

    /* renamed from: d, reason: collision with root package name */
    private final List f14085d;

    /* renamed from: e, reason: collision with root package name */
    private static final List f14081e = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<zzfl> CREATOR = new C0870o();

    public zzfl(long j5, long j6, int i5, List list) {
        this.f14082a = j5;
        this.f14083b = j6;
        this.f14084c = i5;
        this.f14085d = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 2, this.f14082a);
        A3.b.r(parcel, 3, this.f14083b);
        A3.b.n(parcel, 4, this.f14084c);
        A3.b.A(parcel, 5, this.f14085d, false);
        A3.b.b(parcel, a5);
    }
}
