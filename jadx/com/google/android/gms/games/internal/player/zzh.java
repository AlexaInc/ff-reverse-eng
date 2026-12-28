package com.google.android.gms.games.internal.player;

import A3.b;
import W3.d;
import android.os.Parcel;
import android.os.Parcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzh extends com.google.android.gms.games.internal.zzh {
    public static final Parcelable.Creator<zzh> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final String f13586a;

    public zzh(String str) {
        this.f13586a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return AbstractC2544i.a(this.f13586a, ((zzh) obj).f13586a);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13586a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f13586a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.b(parcel, a5);
    }
}
