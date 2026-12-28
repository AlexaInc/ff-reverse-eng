package com.google.android.gms.games.snapshot;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SnapshotContentsEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.snapshot.SnapshotContents {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.drive.Contents f16733a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f16732b = new java.lang.Object();

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.snapshot.SnapshotContentsEntity> CREATOR = new com.google.android.gms.games.snapshot.a();

    public SnapshotContentsEntity(com.google.android.gms.drive.Contents contents) {
        this.f16733a = contents;
    }

    public final boolean isClosed() {
        return this.f16733a == null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16733a, i9, false);
        A3.b.b(parcel, a9);
    }
}
