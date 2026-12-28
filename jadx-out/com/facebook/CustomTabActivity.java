package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class CustomTabActivity extends android.app.Activity {

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.CustomTabActivity.a f14083b = new com.facebook.CustomTabActivity.a(null);

    /* renamed from: c, reason: collision with root package name */
    public static final java.lang.String f14084c = com.facebook.CustomTabActivity.class.getSimpleName() + ".action_customTabRedirect";

    /* renamed from: d, reason: collision with root package name */
    public static final java.lang.String f14085d = com.facebook.CustomTabActivity.class.getSimpleName() + ".action_destroy";

    /* renamed from: a, reason: collision with root package name */
    private android.content.BroadcastReceiver f14086a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends android.content.BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
            com.facebook.CustomTabActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i9, int i10, android.content.Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i10 == 0) {
            android.content.Intent intent2 = new android.content.Intent(f14084c);
            intent2.putExtra(com.facebook.CustomTabMainActivity.f14092g, getIntent().getDataString());
            w0.C3355a.b(this).d(intent2);
            com.facebook.CustomTabActivity.b bVar = new com.facebook.CustomTabActivity.b();
            w0.C3355a.b(this).c(bVar, new android.content.IntentFilter(f14085d));
            this.f14086a = bVar;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.content.Intent intent = new android.content.Intent(this, (java.lang.Class<?>) com.facebook.CustomTabMainActivity.class);
        intent.setAction(f14084c);
        intent.putExtra(com.facebook.CustomTabMainActivity.f14092g, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        android.content.BroadcastReceiver broadcastReceiver = this.f14086a;
        if (broadcastReceiver != null) {
            w0.C3355a.b(this).e(broadcastReceiver);
        }
        super.onDestroy();
    }
}
