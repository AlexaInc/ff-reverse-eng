package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.garena.unity.webview.WebViewManager;

/* renamed from: c.n0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0602n0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9246a;

    public C0602n0(E0 e02) {
        this.f9246a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f9246a.f9088a.f9142h = false;
        P0.F("recv by UnityPlayerActivity", intent);
        WebViewManager.a("testResult", intent.getBooleanExtra("return_value", false) + "");
    }
}
