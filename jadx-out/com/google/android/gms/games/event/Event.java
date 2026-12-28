package com.google.android.gms.games.event;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface Event extends y3.e, android.os.Parcelable {
    com.google.android.gms.games.Player M();

    java.lang.String getDescription();

    @androidx.annotation.NonNull
    @com.google.android.gms.common.annotation.KeepName
    @java.lang.Deprecated
    java.lang.String getIconImageUrl();

    java.lang.String getName();

    long getValue();

    boolean isVisible();

    android.net.Uri j();

    java.lang.String t1();

    java.lang.String u2();
}
