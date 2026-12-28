package c;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9075a;

    public C0(E0 e02) {
        this.f9075a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        P0.F("recv by UnityPlayerActivity", intent);
        Activity activity = this.f9075a.f9088a.f9136b;
        if (activity != null) {
            activity.runOnUiThread(new RunnableC0625z0(this));
        }
    }
}
