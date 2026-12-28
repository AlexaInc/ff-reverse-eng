package c;

/* renamed from: c.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0963v0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12243a;

    public C0963v0(c.E0 e02) {
        this.f12243a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        java.lang.String str;
        com.garena.unity.webview.IUnityMessenger iUnityMessenger;
        a.e1 L9;
        c.P0.F("recv by UnityPlayerActivity", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        java.lang.String stringExtra = intent.getStringExtra("unity_method");
        java.lang.String stringExtra2 = intent.getStringExtra("unity_method_parameters");
        stringExtra.getClass();
        if (stringExtra.equals("OnFetchWebViewURLResult") && (L9 = this.f12243a.f12080a.L(intExtra)) != null) {
            L9.f6505h = stringExtra2;
            this.f12243a.f12080a.f12130d.put(java.lang.Integer.valueOf(intExtra), L9);
        }
        c.P0 p02 = this.f12243a.f12080a;
        a.e1 L10 = p02.L(intExtra);
        if (L10 == null || (str = L10.f6498a) == null || str.length() <= 0 || (iUnityMessenger = p02.f12138l) == null) {
            return;
        }
        iUnityMessenger.Send(L10.f6498a, stringExtra, stringExtra2);
    }
}
