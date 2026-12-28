package com.dts.freefireth;

import android.content.Context;
import com.ano.gshell.AnoApplication;
import x0.AbstractC2451a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFApplication extends AnoApplication {
    @Override // com.ano.gshell.AnoApplication, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        AbstractC2451a.l(this);
    }

    @Override // com.ano.gshell.AnoApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
