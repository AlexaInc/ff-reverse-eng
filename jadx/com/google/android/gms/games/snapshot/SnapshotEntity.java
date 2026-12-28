package com.google.android.gms.games.snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.appff.haptic.base.Utils;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SnapshotEntity extends zzh implements Snapshot {

    @NonNull
    public static final Parcelable.Creator<SnapshotEntity> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final SnapshotMetadataEntity f13651a;

    /* renamed from: b, reason: collision with root package name */
    private final SnapshotContentsEntity f13652b;

    public SnapshotEntity(SnapshotMetadata snapshotMetadata, SnapshotContentsEntity snapshotContentsEntity) {
        this.f13651a = new SnapshotMetadataEntity(snapshotMetadata);
        this.f13652b = snapshotContentsEntity;
    }

    @Override // com.google.android.gms.games.snapshot.Snapshot
    public SnapshotContents B2() {
        if (this.f13652b.isClosed()) {
            return null;
        }
        return this.f13652b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Snapshot)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        Snapshot snapshot = (Snapshot) obj;
        return AbstractC2544i.a(snapshot.x0(), x0()) && AbstractC2544i.a(snapshot.B2(), B2());
    }

    public int hashCode() {
        return AbstractC2544i.b(x0(), B2());
    }

    public String toString() {
        return AbstractC2544i.c(this).a(Utils.HE_META_DATA_KEY, x0()).a("HasContents", Boolean.valueOf(B2() != null)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, x0(), i5, false);
        A3.b.u(parcel, 3, B2(), i5, false);
        A3.b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.snapshot.Snapshot
    public SnapshotMetadata x0() {
        return this.f13651a;
    }
}
