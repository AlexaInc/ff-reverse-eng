package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import Q0.S;
import Z0.z;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    static final String f8752a = AbstractC0299u.i("ConstrntProxyUpdtRecvr");

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f8753a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f8754b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f8755c;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f8753a = intent;
            this.f8754b = context;
            this.f8755c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f8753a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f8753a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f8753a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f8753a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                AbstractC0299u.e().a(ConstraintProxyUpdateReceiver.f8752a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                z.c(this.f8754b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                z.c(this.f8754b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                z.c(this.f8754b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                z.c(this.f8754b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f8755c.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z5, boolean z6, boolean z7, boolean z8) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z5).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z6).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z7).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z8);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            S.l(context).r().d(new a(intent, context, goAsync()));
            return;
        }
        AbstractC0299u.e().a(f8752a, "Ignoring unknown action " + action);
    }
}
