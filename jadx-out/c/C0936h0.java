package c;

/* renamed from: c.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0936h0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12212a;

    public C0936h0(c.E0 e02) {
        this.f12212a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        boolean z9;
        c.P0.F("recv by UnityPlayerActivity", intent);
        this.f12212a.f12080a.f12128b.overridePendingTransition(0, 0);
        int intExtra = intent.getIntExtra("activity_pid", 0);
        if (intExtra > 0) {
            try {
                android.os.Process.killProcess(intExtra);
            } catch (java.lang.Throwable th) {
                android.util.Log.e("UWVActivityProxy", "kill pid " + intExtra, th);
            }
        }
        synchronized (this) {
            try {
                if (this.f12212a.f12080a.f12132f == 0 || this.f12212a.f12080a.f12132f != intExtra) {
                    z9 = false;
                } else {
                    this.f12212a.f12080a.N();
                    z9 = true;
                    this.f12212a.f12080a.f12131e = 1;
                    if (c.P0.f12123p) {
                        android.util.Log.i("UWVActivityProxy", "close_all setting status to ".concat(c.K0.a(this.f12212a.f12080a.f12131e)));
                    }
                    this.f12212a.f12080a.f12132f = 0;
                }
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
        if (z9) {
            this.f12212a.f12080a.H(false);
            if (intent.getBooleanExtra("force", false)) {
                com.garena.unity.webview.WebViewManager.a("ForceCloseAll", "");
            }
            this.f12212a.f12080a.M();
        }
    }
}
