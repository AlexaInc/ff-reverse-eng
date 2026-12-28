package com.google.android.gms.games.internal.v2.appshortcuts;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    private final List f13603a;

    /* renamed from: b, reason: collision with root package name */
    private final List f13604b;

    /* renamed from: c, reason: collision with root package name */
    private final List f13605c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13606d;

    zzh(List list, List list2, List list3, List list4) {
        this.f13603a = list;
        this.f13604b = list2;
        this.f13605c = list3;
        this.f13606d = list4;
    }

    public final List I2() {
        return this.f13604b;
    }

    public final List J2() {
        return this.f13605c;
    }

    public final List K2() {
        return this.f13606d;
    }

    public final List L2() {
        return this.f13603a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        List list = this.f13603a;
        int a5 = A3.b.a(parcel);
        A3.b.y(parcel, 1, list, false);
        A3.b.A(parcel, 2, this.f13604b, false);
        A3.b.y(parcel, 3, this.f13605c, false);
        A3.b.y(parcel, 4, this.f13606d, false);
        A3.b.b(parcel, a5);
    }
}
