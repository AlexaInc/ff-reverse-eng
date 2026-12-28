package com.google.android.gms.games.snapshot;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class SnapshotMetadataRef extends y3.d implements com.google.android.gms.games.snapshot.SnapshotMetadata {

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.games.Game f16755d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.games.Player f16756e;

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final java.lang.String A2() {
        return o("unique_name");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final java.lang.String E2() {
        return o("external_snapshot_id");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final com.google.android.gms.games.Game H2() {
        return this.f16755d;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final boolean K1() {
        return m("pending_change_count") > 0;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final long N0() {
        return n("progress_value");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final long V() {
        return n("duration");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final java.lang.String d1() {
        return o("device_name");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.snapshot.SnapshotMetadataEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public java.lang.String getCoverImageUrl() {
        return o("cover_icon_image_url");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final java.lang.String getDescription() {
        return o("description");
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.snapshot.SnapshotMetadataEntity.I2(this);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final long k0() {
        return n("last_modified_timestamp");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final android.net.Uri o1() {
        return r("cover_icon_image_uri");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final float s2() {
        float l9 = l("cover_icon_image_height");
        float l10 = l("cover_icon_image_width");
        if (l9 == 0.0f) {
            return 0.0f;
        }
        return l10 / l9;
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.snapshot.SnapshotMetadataEntity.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        new com.google.android.gms.games.snapshot.SnapshotMetadataEntity(this).writeToParcel(parcel, i9);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final com.google.android.gms.games.Player x1() {
        return this.f16756e;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final java.lang.String zza() {
        return o("title");
    }
}
