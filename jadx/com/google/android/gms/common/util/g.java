package com.google.android.gms.common.util;

import android.content.Context;
import android.util.Log;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f13039a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    public static boolean a(Context context, Throwable th) {
        try {
            AbstractC2546k.l(context);
            AbstractC2546k.l(th);
            return false;
        } catch (Exception e5) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e5);
            return false;
        }
    }
}
