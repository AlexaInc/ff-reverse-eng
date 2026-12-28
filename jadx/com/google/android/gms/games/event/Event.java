package com.google.android.gms.games.event;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.games.Player;
import y3.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface Event extends e, Parcelable {
    Player M();

    String getDescription();

    @NonNull
    @KeepName
    @Deprecated
    String getIconImageUrl();

    String getName();

    long getValue();

    boolean isVisible();

    Uri j();

    String t1();

    String u2();
}
