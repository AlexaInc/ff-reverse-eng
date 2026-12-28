package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2546k;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SnapshotMetadataChangeEntity extends zzh {

    @NonNull
    public static final Parcelable.Creator<SnapshotMetadataChangeEntity> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final String f13653a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f13654b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f13655c;

    /* renamed from: d, reason: collision with root package name */
    private BitmapTeleporter f13656d;

    /* renamed from: e, reason: collision with root package name */
    private final Long f13657e;

    SnapshotMetadataChangeEntity() {
        this(null, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f13653a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.s(parcel, 2, this.f13654b, false);
        A3.b.u(parcel, 4, this.f13655c, i5, false);
        A3.b.u(parcel, 5, this.f13656d, i5, false);
        A3.b.s(parcel, 6, this.f13657e, false);
        A3.b.b(parcel, a5);
    }

    SnapshotMetadataChangeEntity(String str, Long l5, BitmapTeleporter bitmapTeleporter, Uri uri, Long l6) {
        this.f13653a = str;
        this.f13654b = l5;
        this.f13656d = bitmapTeleporter;
        this.f13655c = uri;
        this.f13657e = l6;
        boolean z5 = true;
        if (bitmapTeleporter != null && uri != null) {
            z5 = false;
        }
        AbstractC2546k.q(z5, "Cannot set both a URI and an image");
    }
}
