package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final int f13118a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13119b;

    /* renamed from: c, reason: collision with root package name */
    private final List f13120c;

    zze(int i5, boolean z5, List list) {
        this.f13118a = i5;
        this.f13119b = z5;
        this.f13120c = list;
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zze.class) {
            if (obj == this) {
                return true;
            }
            zze zzeVar = (zze) obj;
            if (AbstractC2544i.a(this.f13120c, zzeVar.f13120c) && this.f13118a == zzeVar.f13118a && this.f13119b == zzeVar.f13119b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13120c, Integer.valueOf(this.f13118a), Boolean.valueOf(this.f13119b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f13118a);
        A3.b.c(parcel, 3, this.f13119b);
        A3.b.A(parcel, 4, this.f13120c, false);
        A3.b.b(parcel, a5);
    }
}
