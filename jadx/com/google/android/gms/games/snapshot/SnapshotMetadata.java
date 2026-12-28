package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.games.Game;
import com.google.android.gms.games.Player;
import y3.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface SnapshotMetadata extends e, Parcelable {
    String A2();

    String E2();

    Game H2();

    boolean K1();

    long N0();

    long V();

    String d1();

    @KeepName
    @Deprecated
    String getCoverImageUrl();

    String getDescription();

    long k0();

    Uri o1();

    float s2();

    Player x1();

    String zza();
}
