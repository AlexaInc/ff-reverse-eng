package com.google.android.gms.games.snapshot;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SnapshotEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.snapshot.Snapshot {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.snapshot.SnapshotEntity> CREATOR = new com.google.android.gms.games.snapshot.b();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.games.snapshot.SnapshotMetadataEntity f16734a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.games.snapshot.SnapshotContentsEntity f16735b;

    public SnapshotEntity(com.google.android.gms.games.snapshot.SnapshotMetadata snapshotMetadata, com.google.android.gms.games.snapshot.SnapshotContentsEntity snapshotContentsEntity) {
        this.f16734a = new com.google.android.gms.games.snapshot.SnapshotMetadataEntity(snapshotMetadata);
        this.f16735b = snapshotContentsEntity;
    }

    @Override // com.google.android.gms.games.snapshot.Snapshot
    public com.google.android.gms.games.snapshot.SnapshotContents B2() {
        if (this.f16735b.isClosed()) {
            return null;
        }
        return this.f16735b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.snapshot.Snapshot)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        com.google.android.gms.games.snapshot.Snapshot snapshot = (com.google.android.gms.games.snapshot.Snapshot) obj;
        return z3.AbstractC3517i.a(snapshot.x0(), x0()) && z3.AbstractC3517i.a(snapshot.B2(), B2());
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(x0(), B2());
    }

    public java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a(com.appff.haptic.base.Utils.HE_META_DATA_KEY, x0()).a("HasContents", java.lang.Boolean.valueOf(B2() != null)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, x0(), i9, false);
        A3.b.u(parcel, 3, B2(), i9, false);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.snapshot.Snapshot
    public com.google.android.gms.games.snapshot.SnapshotMetadata x0() {
        return this.f16734a;
    }
}
