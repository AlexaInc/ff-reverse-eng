package com.google.android.gms.games;

import T3.v;
import android.annotation.SuppressLint;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;

@SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzw extends v implements PlayerRelationshipInfo {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f13702d;

    public zzw(DataHolder dataHolder, int i5, W3.a aVar) {
        super(dataHolder, i5);
        this.f13702d = aVar;
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final String a() {
        return w(this.f13702d.f3289K, null);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final int b0() {
        return y(this.f13702d.f3286H, -1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return zzu.K2(this, obj);
    }

    @Override // y3.d
    public final int hashCode() {
        return zzu.I2(this);
    }

    @Override // y3.e
    public final /* synthetic */ Object k2() {
        return new zzu(this);
    }

    public final String toString() {
        return zzu.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        f.a(new zzu(this), parcel, i5);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final String zza() {
        return w(this.f13702d.f3288J, null);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final String zzb() {
        return w(this.f13702d.f3287I, null);
    }
}
