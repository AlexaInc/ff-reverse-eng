package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.play_billing.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class AbstractC1202p0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, Object obj, long j5, Object obj2, Object obj3) {
        while (!AbstractC1197o0.a(unsafe, obj, j5, obj2, obj3)) {
            if (unsafe.getObject(obj, j5) != obj2) {
                return false;
            }
        }
        return true;
    }
}
