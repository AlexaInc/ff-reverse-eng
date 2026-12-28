package com.google.android.gms.games.internal.experience;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.games.Game;
import y3.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface ExperienceEvent extends e, Parcelable {
    long a();

    long b();

    long c();

    String d();

    Game e();

    Uri f();

    String g();

    @NonNull
    @KeepName
    @Deprecated
    String getIconImageUrl();

    String h();

    int zza();

    int zzb();
}
