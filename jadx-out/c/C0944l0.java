package c;

/* renamed from: c.l0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0944l0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12231a;

    public C0944l0(c.E0 e02) {
        this.f12231a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        c.P0.F("recv by UnityPlayerActivity", intent);
        c.P0.E(this.f12231a.f12080a, intent.getIntExtra("activity_pid", 0));
    }
}
