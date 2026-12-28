package com.google.android.gms.games.achievement;

import android.net.Uri;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.games.Player;
import y3.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface Achievement extends e, Parcelable {
    long E0();

    String G();

    long P1();

    String X();

    String a();

    String c1();

    int e2();

    String getDescription();

    String getName();

    @KeepName
    @Deprecated
    String getRevealedImageUrl();

    int getState();

    int getType();

    @KeepName
    @Deprecated
    String getUnlockedImageUrl();

    Uri h1();

    int r1();

    Uri x();

    float zza();

    Player zzb();
}
