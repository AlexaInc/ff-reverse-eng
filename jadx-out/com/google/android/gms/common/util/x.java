package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class x {
    public static android.os.StrictMode.VmPolicy a() {
        android.os.StrictMode.VmPolicy vmPolicy = android.os.StrictMode.getVmPolicy();
        if (com.google.android.gms.common.util.o.k()) {
            android.os.StrictMode.setVmPolicy(com.google.android.gms.common.util.w.a(new android.os.StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
