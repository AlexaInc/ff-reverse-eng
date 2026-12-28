package androidx.core.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class x {
    static int a(boolean z5, int i5) {
        int i6;
        if (z5) {
            if (Build.VERSION.SDK_INT >= 31) {
                i6 = 33554432;
                return i6 | i5;
            }
            return i5;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            i6 = 67108864;
            return i6 | i5;
        }
        return i5;
    }

    public static PendingIntent b(Context context, int i5, Intent intent, int i6, boolean z5) {
        return PendingIntent.getActivity(context, i5, intent, a(z5, i6));
    }
}
