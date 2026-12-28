package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import Q0.S;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8757a = AbstractC0299u.i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC0299u.e().a(f8757a, "Received intent " + intent);
        if (Build.VERSION.SDK_INT < 23) {
            context.startService(b.e(context));
            return;
        }
        try {
            S.l(context).u(goAsync());
        } catch (IllegalStateException e5) {
            AbstractC0299u.e().d(f8757a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e5);
        }
    }
}
