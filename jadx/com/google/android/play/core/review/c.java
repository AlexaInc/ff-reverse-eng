package com.google.android.play.core.review;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {
    public static b a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new e(new j(context));
    }
}
