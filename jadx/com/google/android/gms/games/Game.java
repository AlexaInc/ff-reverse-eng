package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface Game extends y3.e, Parcelable {
    Uri D2();

    String O();

    String Q0();

    boolean Z0();

    boolean a();

    boolean b();

    boolean c();

    String c0();

    boolean d();

    boolean e();

    boolean f();

    String getDescription();

    @NonNull
    @KeepName
    @Deprecated
    String getFeaturedImageUrl();

    @NonNull
    @KeepName
    @Deprecated
    String getHiResImageUrl();

    @NonNull
    @KeepName
    @Deprecated
    String getIconImageUrl();

    Uri j();

    String k();

    int m1();

    String n1();

    boolean n2();

    Uri s();

    String s0();

    int u0();

    String zza();

    boolean zzb();
}
