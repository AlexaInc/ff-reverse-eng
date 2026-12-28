package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f31141a;

    /* renamed from: b, reason: collision with root package name */
    private int f31142b;

    /* renamed from: c, reason: collision with root package name */
    private int f31143c = 0;

    public x(android.content.Context context) {
        this.f31141a = context;
    }

    public final synchronized int a() {
        android.content.pm.PackageInfo packageInfo;
        if (this.f31142b == 0) {
            try {
                packageInfo = I3.e.a(this.f31141a).e("com.google.android.gms", 0);
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                android.util.Log.w(com.appff.haptic.base.Utils.HE_META_DATA_KEY, "Failed to find package ".concat(e9.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f31142b = packageInfo.versionCode;
            }
        }
        return this.f31142b;
    }

    public final synchronized int b() {
        int i9 = this.f31143c;
        if (i9 != 0) {
            return i9;
        }
        android.content.Context context = this.f31141a;
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        if (I3.e.a(context).b("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            android.util.Log.e(com.appff.haptic.base.Utils.HE_META_DATA_KEY, "Google Play services missing or without correct permission.");
            return 0;
        }
        int i10 = 1;
        if (!com.google.android.gms.common.util.o.g()) {
            android.content.Intent intent = new android.content.Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            java.util.List<android.content.pm.ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                this.f31143c = i10;
                return i10;
            }
        }
        android.content.Intent intent2 = new android.content.Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        java.util.List<android.content.pm.ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            i10 = 2;
            this.f31143c = i10;
            return i10;
        }
        android.util.Log.w(com.appff.haptic.base.Utils.HE_META_DATA_KEY, "Failed to resolve IID implementation package, falling back");
        if (true == com.google.android.gms.common.util.o.g()) {
            i10 = 2;
        }
        this.f31143c = i10;
        return i10;
    }
}
