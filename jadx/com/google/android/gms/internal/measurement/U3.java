package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U3 extends ContentObserver {
    U3(V3 v32, Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        AbstractC1000k4.c();
    }
}
