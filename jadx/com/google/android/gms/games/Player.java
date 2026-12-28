package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface Player extends y3.e, Parcelable {
    Uri A();

    PlayerRelationshipInfo C1();

    long G0();

    PlayerLevelInfo M0();

    com.google.android.gms.games.internal.player.zza a();

    String b();

    String c();

    boolean d();

    boolean e();

    long e0();

    String f();

    boolean g();

    @KeepName
    @Deprecated
    String getBannerImageLandscapeUrl();

    @KeepName
    @Deprecated
    String getBannerImagePortraitUrl();

    @KeepName
    @Deprecated
    String getHiResImageUrl();

    @KeepName
    @Deprecated
    String getIconImageUrl();

    String getTitle();

    Uri i0();

    Uri j();

    String k();

    Uri s();

    CurrentPlayerInfo t0();

    String z2();

    int zza();

    long zzb();
}
