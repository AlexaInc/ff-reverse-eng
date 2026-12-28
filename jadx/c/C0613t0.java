package c;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;

/* renamed from: c.t0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0613t0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9249a;

    public C0613t0(E0 e02) {
        this.f9249a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        intent.setExtrasClassLoader(Configuration.class.getClassLoader());
        P0.F("recv by UnityPlayerActivity", intent);
        Configuration configuration = (Configuration) intent.getParcelableExtra("configuration");
        Activity activity = this.f9249a.f9088a.f9136b;
        if (activity != null) {
            activity.onConfigurationChanged(configuration);
        }
    }
}
