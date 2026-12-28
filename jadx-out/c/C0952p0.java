package c;

/* renamed from: c.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0952p0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12239a;

    public C0952p0(c.E0 e02) {
        this.f12239a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        this.f12239a.f12080a.f12139m = false;
        c.P0.F("recv by UnityPlayerActivity", intent);
    }
}
