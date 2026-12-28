package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class Q3 {
    public static Object a(R3 r32) {
        try {
            return r32.zza();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return r32.zza();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }
}
