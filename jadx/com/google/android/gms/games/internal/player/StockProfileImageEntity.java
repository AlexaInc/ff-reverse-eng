package com.google.android.gms.games.internal.player;

import A3.b;
import W3.e;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class StockProfileImageEntity extends com.google.android.gms.games.internal.zzh implements StockProfileImage {

    @NonNull
    public static final Parcelable.Creator<StockProfileImageEntity> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final String f13573a;

    /* renamed from: b, reason: collision with root package name */
    private final Uri f13574b;

    public StockProfileImageEntity(String str, Uri uri) {
        this.f13573a = str;
        this.f13574b = uri;
    }

    @Override // com.google.android.gms.games.internal.player.StockProfileImage
    public String S0() {
        return this.f13573a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof StockProfileImage)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        StockProfileImage stockProfileImage = (StockProfileImage) obj;
        return AbstractC2544i.a(this.f13573a, stockProfileImage.S0()) && AbstractC2544i.a(this.f13574b, stockProfileImage.zza());
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13573a, this.f13574b);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("ImageId", this.f13573a).a("ImageUri", this.f13574b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 1, S0(), false);
        b.u(parcel, 2, this.f13574b, i5, false);
        b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.internal.player.StockProfileImage
    public final Uri zza() {
        return this.f13574b;
    }
}
