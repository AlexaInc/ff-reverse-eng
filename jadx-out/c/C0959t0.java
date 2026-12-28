package c;

/* renamed from: c.t0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0959t0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12241a;

    public C0959t0(c.E0 e02) {
        this.f12241a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        intent.setExtrasClassLoader(android.content.res.Configuration.class.getClassLoader());
        c.P0.F("recv by UnityPlayerActivity", intent);
        android.content.res.Configuration configuration = (android.content.res.Configuration) intent.getParcelableExtra("configuration");
        android.app.Activity activity = this.f12241a.f12080a.f12128b;
        if (activity != null) {
            activity.onConfigurationChanged(configuration);
        }
    }
}
