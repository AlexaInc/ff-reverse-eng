package androidx.work.impl.diagnostics;

import P0.AbstractC0299u;
import P0.M;
import P0.x;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8814a = AbstractC0299u.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC0299u.e().a(f8814a, "Requesting diagnostics");
        try {
            M.e(context).a(x.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e5) {
            AbstractC0299u.e().d(f8814a, "WorkManager is not initialized", e5);
        }
    }
}
