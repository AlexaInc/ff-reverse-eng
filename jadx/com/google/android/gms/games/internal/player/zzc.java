package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import y3.d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzc extends d implements zza {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f13575d;

    public zzc(DataHolder dataHolder, int i5, W3.a aVar) {
        super(dataHolder, i5);
        this.f13575d = aVar;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final Uri a() {
        return r(this.f13575d.f3315x);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final String b() {
        return o(this.f13575d.f3311t);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final Uri c() {
        return r(this.f13575d.f3314w);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return MostRecentGameInfoEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final String f() {
        return o(this.f13575d.f3312u);
    }

    @Override // y3.d
    public final int hashCode() {
        return MostRecentGameInfoEntity.I2(this);
    }

    public final String toString() {
        return MostRecentGameInfoEntity.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        a.a(new MostRecentGameInfoEntity(this), parcel, i5);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final long zza() {
        return n(this.f13575d.f3313v);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final Uri zzb() {
        return r(this.f13575d.f3316y);
    }
}
