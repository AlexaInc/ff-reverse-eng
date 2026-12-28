package S;

import S.f;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class e {
    public static f.a a(Context context, Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new f.b(context, uri) : new f.c(context, uri);
    }
}
