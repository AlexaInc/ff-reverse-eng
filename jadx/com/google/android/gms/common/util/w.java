package com.google.android.gms.common.util;

import android.os.StrictMode;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class w {
    static StrictMode.VmPolicy.Builder a(StrictMode.VmPolicy.Builder builder) {
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        permitUnsafeIntentLaunch = builder.permitUnsafeIntentLaunch();
        return permitUnsafeIntentLaunch;
    }
}
