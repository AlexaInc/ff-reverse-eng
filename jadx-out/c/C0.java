package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12067a;

    public C0(c.E0 e02) {
        this.f12067a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        c.P0.F("recv by UnityPlayerActivity", intent);
        android.app.Activity activity = this.f12067a.f12080a.f12128b;
        if (activity != null) {
            activity.runOnUiThread(new c.RunnableC0971z0(this));
        }
    }
}
