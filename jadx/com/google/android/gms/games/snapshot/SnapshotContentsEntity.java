package com.google.android.gms.games.snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.games.internal.zzh;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SnapshotContentsEntity extends zzh implements SnapshotContents {

    /* renamed from: a, reason: collision with root package name */
    private Contents f13650a;

    /* renamed from: b, reason: collision with root package name */
    private static final Object f13649b = new Object();

    @NonNull
    public static final Parcelable.Creator<SnapshotContentsEntity> CREATOR = new a();

    public SnapshotContentsEntity(Contents contents) {
        this.f13650a = contents;
    }

    public final boolean isClosed() {
        return this.f13650a == null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13650a, i5, false);
        A3.b.b(parcel, a5);
    }
}
