package com.google.android.gms.games;

import T3.v;
import android.annotation.SuppressLint;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;

@SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzc extends v implements CurrentPlayerInfo {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f13697d;

    public zzc(DataHolder dataHolder, int i5, W3.a aVar) {
        super(dataHolder, i5);
        this.f13697d = aVar;
    }

    public final boolean B() {
        return p(this.f13697d.f3290L) && !q(this.f13697d.f3290L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return zza.K2(this, obj);
    }

    @Override // y3.d
    public final int hashCode() {
        return zza.I2(this);
    }

    @Override // y3.e
    public final /* synthetic */ Object k2() {
        return new zza(this);
    }

    public final String toString() {
        return zza.J2(this);
    }

    @Override // com.google.android.gms.games.CurrentPlayerInfo
    public final int w2() {
        return y(this.f13697d.f3290L, 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        a.a(new zza(this), parcel, i5);
    }
}
