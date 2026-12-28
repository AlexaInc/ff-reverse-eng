package com.google.android.gms.games.snapshot;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SnapshotMetadataChangeEntity extends com.google.android.gms.games.internal.zzh {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity> CREATOR = new com.google.android.gms.games.snapshot.c();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16736a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Long f16737b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f16738c;

    /* renamed from: d, reason: collision with root package name */
    private com.google.android.gms.common.data.BitmapTeleporter f16739d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Long f16740e;

    SnapshotMetadataChangeEntity() {
        this(null, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f16736a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.s(parcel, 2, this.f16737b, false);
        A3.b.u(parcel, 4, this.f16738c, i9, false);
        A3.b.u(parcel, 5, this.f16739d, i9, false);
        A3.b.s(parcel, 6, this.f16740e, false);
        A3.b.b(parcel, a9);
    }

    SnapshotMetadataChangeEntity(java.lang.String str, java.lang.Long l9, com.google.android.gms.common.data.BitmapTeleporter bitmapTeleporter, android.net.Uri uri, java.lang.Long l10) {
        this.f16736a = str;
        this.f16737b = l9;
        this.f16739d = bitmapTeleporter;
        this.f16738c = uri;
        this.f16740e = l10;
        boolean z9 = true;
        if (bitmapTeleporter != null && uri != null) {
            z9 = false;
        }
        z3.AbstractC3519k.q(z9, "Cannot set both a URI and an image");
    }
}
