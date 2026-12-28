package c;

/* renamed from: c.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0967x0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12248a;

    public C0967x0(c.E0 e02) {
        this.f12248a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        intent.setExtrasClassLoader(a.e1.class.getClassLoader());
        c.P0.F("recv by UnityPlayerActivity", intent);
        this.f12248a.f12080a.e(intent.getIntExtra("web_view_id", -1), (a.e1) intent.getParcelableExtra("web_view_status"));
    }
}
