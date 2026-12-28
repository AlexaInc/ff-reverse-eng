package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.zzh;
import y3.e;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ScreenshotEntity extends zzh implements Parcelable, e {

    @NonNull
    public static final Parcelable.Creator<ScreenshotEntity> CREATOR = new V3.a();

    /* renamed from: a, reason: collision with root package name */
    private final Uri f13549a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13550b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13551c;

    public ScreenshotEntity(Uri uri, int i5, int i6) {
        this.f13549a = uri;
        this.f13550b = i5;
        this.f13551c = i6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScreenshotEntity)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ScreenshotEntity screenshotEntity = (ScreenshotEntity) obj;
        return AbstractC2544i.a(screenshotEntity.f13549a, this.f13549a) && AbstractC2544i.a(Integer.valueOf(screenshotEntity.f13550b), Integer.valueOf(this.f13550b)) && AbstractC2544i.a(Integer.valueOf(screenshotEntity.f13551c), Integer.valueOf(this.f13551c));
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13549a, Integer.valueOf(this.f13550b), Integer.valueOf(this.f13551c));
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("Uri", this.f13549a).a("Width", Integer.valueOf(this.f13550b)).a("Height", Integer.valueOf(this.f13551c)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        Uri uri = this.f13549a;
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, uri, i5, false);
        A3.b.n(parcel, 2, this.f13550b);
        A3.b.n(parcel, 3, this.f13551c);
        A3.b.b(parcel, a5);
    }
}
