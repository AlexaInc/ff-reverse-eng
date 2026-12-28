package c;

/* renamed from: c.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0938i0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12218a;

    public C0938i0(c.E0 e02) {
        this.f12218a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        c.P0.F("recv by UnityPlayerActivity", intent);
        this.f12218a.f12080a.J(-1, "ping_resp");
    }
}
