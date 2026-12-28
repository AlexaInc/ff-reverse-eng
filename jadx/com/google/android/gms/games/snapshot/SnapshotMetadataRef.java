package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.games.Game;
import com.google.android.gms.games.Player;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SnapshotMetadataRef extends y3.d implements SnapshotMetadata {

    /* renamed from: d, reason: collision with root package name */
    private final Game f13672d;

    /* renamed from: e, reason: collision with root package name */
    private final Player f13673e;

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final String A2() {
        return o("unique_name");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final String E2() {
        return o("external_snapshot_id");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final Game H2() {
        return this.f13672d;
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
    public final String d1() {
        return o("device_name");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return SnapshotMetadataEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public String getCoverImageUrl() {
        return o("cover_icon_image_url");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final String getDescription() {
        return o("description");
    }

    @Override // y3.d
    public final int hashCode() {
        return SnapshotMetadataEntity.I2(this);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final long k0() {
        return n("last_modified_timestamp");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final Uri o1() {
        return r("cover_icon_image_uri");
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final float s2() {
        float l5 = l("cover_icon_image_height");
        float l6 = l("cover_icon_image_width");
        if (l5 == 0.0f) {
            return 0.0f;
        }
        return l6 / l5;
    }

    public final String toString() {
        return SnapshotMetadataEntity.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new SnapshotMetadataEntity(this).writeToParcel(parcel, i5);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final Player x1() {
        return this.f13673e;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final String zza() {
        return o("title");
    }
}
