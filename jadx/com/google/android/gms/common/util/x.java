package com.google.android.gms.common.util;

import android.os.StrictMode;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class x {
    public static StrictMode.VmPolicy a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (o.k()) {
            StrictMode.setVmPolicy(w.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
