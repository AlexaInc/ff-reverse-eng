package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class CustomTabMainActivity extends android.app.Activity {

    /* renamed from: c, reason: collision with root package name */
    public static final com.facebook.CustomTabMainActivity.a f14088c = new com.facebook.CustomTabMainActivity.a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final java.lang.String f14089d = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".extra_action";

    /* renamed from: e, reason: collision with root package name */
    public static final java.lang.String f14090e = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".extra_params";

    /* renamed from: f, reason: collision with root package name */
    public static final java.lang.String f14091f = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";

    /* renamed from: g, reason: collision with root package name */
    public static final java.lang.String f14092g = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".extra_url";

    /* renamed from: h, reason: collision with root package name */
    public static final java.lang.String f14093h = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".extra_targetApp";

    /* renamed from: i, reason: collision with root package name */
    public static final java.lang.String f14094i = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* renamed from: j, reason: collision with root package name */
    public static final java.lang.String f14095j = com.facebook.CustomTabMainActivity.class.getSimpleName() + ".no_activity_exception";

    /* renamed from: a, reason: collision with root package name */
    private boolean f14096a = true;

    /* renamed from: b, reason: collision with root package name */
    private android.content.BroadcastReceiver f14097b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final android.os.Bundle b(java.lang.String str) {
            android.net.Uri parse = android.net.Uri.parse(str);
            android.os.Bundle p02 = n2.W.p0(parse.getQuery());
            p02.putAll(n2.W.p0(parse.getFragment()));
            return p02;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14098a;

        static {
            int[] iArr = new int[com.facebook.login.z.values().length];
            try {
                iArr[com.facebook.login.z.f14498d.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            f14098a = iArr;
        }
    }

    public static final class c extends android.content.BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
            android.content.Intent intent2 = new android.content.Intent(com.facebook.CustomTabMainActivity.this, (java.lang.Class<?>) com.facebook.CustomTabMainActivity.class);
            intent2.setAction(com.facebook.CustomTabMainActivity.f14094i);
            java.lang.String str = com.facebook.CustomTabMainActivity.f14092g;
            intent2.putExtra(str, intent.getStringExtra(str));
            intent2.addFlags(603979776);
            com.facebook.CustomTabMainActivity.this.startActivity(intent2);
        }
    }

    private final void a(int i9, android.content.Intent intent) {
        android.content.BroadcastReceiver broadcastReceiver = this.f14097b;
        if (broadcastReceiver != null) {
            w0.C3355a.b(this).e(broadcastReceiver);
        }
        if (intent != null) {
            java.lang.String stringExtra = intent.getStringExtra(f14092g);
            android.os.Bundle b9 = stringExtra != null ? f14088c.b(stringExtra) : new android.os.Bundle();
            android.content.Intent intent2 = getIntent();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            android.content.Intent n9 = n2.C2984K.n(intent2, b9, null);
            if (n9 != null) {
                intent = n9;
            }
            setResult(i9, intent);
        } else {
            android.content.Intent intent3 = getIntent();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
            setResult(i9, n2.C2984K.n(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        java.lang.String stringExtra;
        super.onCreate(bundle);
        java.lang.String str = com.facebook.CustomTabActivity.f14084c;
        if (kotlin.jvm.internal.Intrinsics.a(str, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(f14089d)) == null) {
            return;
        }
        android.os.Bundle bundleExtra = getIntent().getBundleExtra(f14090e);
        boolean a9 = (com.facebook.CustomTabMainActivity.b.f14098a[com.facebook.login.z.f14496b.a(getIntent().getStringExtra(f14093h)).ordinal()] == 1 ? new n2.C2976C(stringExtra, bundleExtra) : new n2.C2993f(stringExtra, bundleExtra)).a(this, getIntent().getStringExtra(f14091f));
        this.f14096a = false;
        if (!a9) {
            setResult(0, getIntent().putExtra(f14095j, true));
            finish();
        } else {
            com.facebook.CustomTabMainActivity.c cVar = new com.facebook.CustomTabMainActivity.c();
            this.f14097b = cVar;
            w0.C3355a.b(this).c(cVar, new android.content.IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (kotlin.jvm.internal.Intrinsics.a(f14094i, intent.getAction())) {
            w0.C3355a.b(this).d(new android.content.Intent(com.facebook.CustomTabActivity.f14085d));
            a(-1, intent);
        } else if (kotlin.jvm.internal.Intrinsics.a(com.facebook.CustomTabActivity.f14084c, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f14096a) {
            a(0, null);
        }
        this.f14096a = true;
    }
}
