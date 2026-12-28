package com.google.android.gms.games.internal;

import com.google.android.gms.common.internal.DowngradeableSafeParcel;
import com.google.android.gms.common.util.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class GamesDowngradeableSafeParcel extends DowngradeableSafeParcel {
    protected static boolean L2(Integer num) {
        if (num == null) {
            return false;
        }
        return j.a(num.intValue());
    }
}
