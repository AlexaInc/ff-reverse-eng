package V4;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {
    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }
}
