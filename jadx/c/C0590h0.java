package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.garena.unity.webview.WebViewManager;

/* renamed from: c.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0590h0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9220a;

    public C0590h0(E0 e02) {
        this.f9220a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z5;
        P0.F("recv by UnityPlayerActivity", intent);
        this.f9220a.f9088a.f9136b.overridePendingTransition(0, 0);
        int intExtra = intent.getIntExtra("activity_pid", 0);
        if (intExtra > 0) {
            try {
                Process.killProcess(intExtra);
            } catch (Throwable th) {
                Log.e("UWVActivityProxy", "kill pid " + intExtra, th);
            }
        }
        synchronized (this) {
            try {
                if (this.f9220a.f9088a.f9140f == 0 || this.f9220a.f9088a.f9140f != intExtra) {
                    z5 = false;
                } else {
                    this.f9220a.f9088a.N();
                    z5 = true;
                    this.f9220a.f9088a.f9139e = 1;
                    if (P0.f9131p) {
                        Log.i("UWVActivityProxy", "close_all setting status to ".concat(K0.a(this.f9220a.f9088a.f9139e)));
                    }
                    this.f9220a.f9088a.f9140f = 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z5) {
            this.f9220a.f9088a.H(false);
            if (intent.getBooleanExtra("force", false)) {
                WebViewManager.a("ForceCloseAll", "");
            }
            this.f9220a.f9088a.M();
        }
    }
}
