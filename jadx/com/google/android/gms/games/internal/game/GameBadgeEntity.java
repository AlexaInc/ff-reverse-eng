package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.appff.haptic.base.Utils;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GameBadgeEntity extends GamesDowngradeableSafeParcel implements zza {

    @NonNull
    public static final Parcelable.Creator<GameBadgeEntity> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    private final int f13545c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13546d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13547e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f13548f;

    GameBadgeEntity(int i5, String str, String str2, Uri uri) {
        this.f13545c = i5;
        this.f13546d = str;
        this.f13547e = str2;
        this.f13548f = uri;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zza)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        zza zzaVar = (zza) obj;
        return AbstractC2544i.a(Integer.valueOf(zzaVar.zza()), this.f13546d) && AbstractC2544i.a(zzaVar.zzb(), this.f13548f);
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f13545c), this.f13546d, this.f13547e, this.f13548f);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a(Utils.EVENT_KEY_HE_TYPE, Integer.valueOf(this.f13545c)).a("Title", this.f13546d).a("Description", this.f13547e).a("IconImageUri", this.f13548f).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        if (K2()) {
            parcel.writeInt(this.f13545c);
            parcel.writeString(this.f13546d);
            parcel.writeString(this.f13547e);
            Uri uri = this.f13548f;
            parcel.writeString(uri == null ? null : uri.toString());
            return;
        }
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f13545c);
        A3.b.w(parcel, 2, this.f13546d, false);
        A3.b.w(parcel, 3, this.f13547e, false);
        A3.b.u(parcel, 4, this.f13548f, i5, false);
        A3.b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.internal.game.zza
    public final int zza() {
        return this.f13545c;
    }

    @Override // com.google.android.gms.games.internal.game.zza
    public final String zzb() {
        return this.f13547e;
    }
}
