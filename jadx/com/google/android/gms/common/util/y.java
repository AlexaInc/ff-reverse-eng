package com.google.android.gms.common.util;

import android.os.Looper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class y {
    public static boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
