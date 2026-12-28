package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Context;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {
    /* synthetic */ e(X3.q qVar) {
    }

    public static e b(Context context) {
        return Build.VERSION.SDK_INT < 25 ? new a() : new d(context);
    }

    public void a() {
    }
}
