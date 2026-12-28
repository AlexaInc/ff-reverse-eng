package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface Player extends y3.e, android.os.Parcelable {
    android.net.Uri A();

    com.google.android.gms.games.PlayerRelationshipInfo C1();

    long G0();

    com.google.android.gms.games.PlayerLevelInfo M0();

    com.google.android.gms.games.internal.player.zza a();

    java.lang.String b();

    java.lang.String c();

    boolean d();

    boolean e();

    long e0();

    java.lang.String f();

    boolean g();

    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getBannerImageLandscapeUrl();

    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getBannerImagePortraitUrl();

    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getHiResImageUrl();

    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getIconImageUrl();

    java.lang.String getTitle();

    android.net.Uri i0();

    android.net.Uri j();

    java.lang.String k();

    android.net.Uri s();

    com.google.android.gms.games.CurrentPlayerInfo t0();

    java.lang.String z2();

    int zza();

    long zzb();
}
