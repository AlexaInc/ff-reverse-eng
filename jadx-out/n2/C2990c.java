package n2;

/* renamed from: n2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2990c extends android.content.BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    private static n2.C2990c f29517c;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f29519a;

    /* renamed from: b, reason: collision with root package name */
    public static final n2.C2990c.a f29516b = new n2.C2990c.a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f29518d = "com.parse.bolts.measurement_event";

    /* renamed from: n2.c$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n2.C2990c a(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            if (n2.C2990c.f29517c != null) {
                return n2.C2990c.f29517c;
            }
            n2.C2990c c2990c = new n2.C2990c(context, null);
            c2990c.e();
            n2.C2990c.f29517c = c2990c;
            return n2.C2990c.f29517c;
        }

        private a() {
        }
    }

    public /* synthetic */ C2990c(android.content.Context context, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final void d() {
        w0.C3355a b9 = w0.C3355a.b(this.f29519a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(b9, "getInstance(...)");
        b9.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        w0.C3355a b9 = w0.C3355a.b(this.f29519a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(b9, "getInstance(...)");
        b9.c(this, new android.content.IntentFilter(f29518d));
    }

    public final void finalize() {
        d();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        S1.F f9 = new S1.F(context);
        java.lang.String str = "bf_" + (intent != null ? intent.getStringExtra("event_name") : null);
        android.os.Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
        android.os.Bundle bundle = new android.os.Bundle();
        java.util.Set<java.lang.String> keySet = bundleExtra != null ? bundleExtra.keySet() : null;
        if (keySet != null) {
            for (java.lang.String str2 : keySet) {
                kotlin.jvm.internal.Intrinsics.c(str2);
                bundle.putString(new kotlin.text.Regex("[ -]*$").replace(new kotlin.text.Regex("^[ -]*").replace(new kotlin.text.Regex("[^0-9a-zA-Z _-]").replace(str2, "-"), ""), ""), (java.lang.String) bundleExtra.get(str2));
            }
        }
        f9.d(str, bundle);
    }

    private C2990c(android.content.Context context) {
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f29519a = applicationContext;
    }
}
