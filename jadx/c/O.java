package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9125a;

    public O(UnityWebViewActivity unityWebViewActivity) {
        this.f9125a = unityWebViewActivity;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        UnityWebViewActivity.s("recv by WebViewActivity", intent);
        if (intent == null || intent.getAction() == null) {
            return;
        }
        this.f9125a.runOnUiThread(new M(this, intent));
    }
}
