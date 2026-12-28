package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.garena.unity.webview.IUnityMessenger;

/* renamed from: c.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0617v0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9251a;

    public C0617v0(E0 e02) {
        this.f9251a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        IUnityMessenger iUnityMessenger;
        a.e1 L5;
        P0.F("recv by UnityPlayerActivity", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        String stringExtra = intent.getStringExtra("unity_method");
        String stringExtra2 = intent.getStringExtra("unity_method_parameters");
        stringExtra.getClass();
        if (stringExtra.equals("OnFetchWebViewURLResult") && (L5 = this.f9251a.f9088a.L(intExtra)) != null) {
            L5.f3706h = stringExtra2;
            this.f9251a.f9088a.f9138d.put(Integer.valueOf(intExtra), L5);
        }
        P0 p02 = this.f9251a.f9088a;
        a.e1 L6 = p02.L(intExtra);
        if (L6 == null || (str = L6.f3699a) == null || str.length() <= 0 || (iUnityMessenger = p02.f9146l) == null) {
            return;
        }
        iUnityMessenger.Send(L6.f3699a, stringExtra, stringExtra2);
    }
}
