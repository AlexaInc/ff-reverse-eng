package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbf extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbf> CREATOR = new C();

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f16718a;

    zzbf(Bundle bundle) {
        this.f16718a = bundle;
    }

    public final Bundle J2() {
        return new Bundle(this.f16718a);
    }

    final Double K2(String str) {
        return Double.valueOf(this.f16718a.getDouble("value"));
    }

    final Long L2(String str) {
        return Long.valueOf(this.f16718a.getLong(str));
    }

    final Object M2(String str) {
        return this.f16718a.get(str);
    }

    final String N2(String str) {
        return this.f16718a.getString(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new B(this);
    }

    public final String toString() {
        return this.f16718a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.f(parcel, 2, J2(), false);
        A3.b.b(parcel, a5);
    }

    public final int zza() {
        return this.f16718a.size();
    }
}
