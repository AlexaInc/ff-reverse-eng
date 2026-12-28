package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12140a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12141b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12142c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12143d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12144e;

    public Q(android.os.Bundle bundle) {
        this.f12140a = false;
        this.f12141b = false;
        this.f12142c = false;
        this.f12143d = false;
        this.f12144e = true;
        if (com.garena.unity.webview.UnityWebViewActivity.f15454y) {
            if (bundle == null) {
                android.util.Log.v("UWVActivity", "_open: flags is null");
            } else {
                for (java.lang.String str : bundle.keySet()) {
                    android.util.Log.v("UWVActivity", "_open: flag " + str + ": " + bundle.get(str));
                }
            }
        }
        this.f12140a = a(bundle, "ignore_insets_on_touch", false);
        this.f12141b = a(bundle, "normalize_coords_on_touch", false);
        this.f12142c = a(bundle, "ignore_insets_during_layout_if_windowed", false);
        this.f12143d = a(bundle, "enforce_transparent_background_26", false);
        this.f12144e = a(bundle, "process_permission_requests", true);
    }

    public static boolean a(android.os.Bundle bundle, java.lang.String str, boolean z9) {
        if (bundle == null) {
            return z9;
        }
        try {
            boolean z10 = bundle.getBoolean(str, z9);
            if (!com.garena.unity.webview.UnityWebViewActivity.f15454y) {
                return z10;
            }
            android.util.Log.v("UWVActivity", "_getBooleanFlag: " + str + " = " + z10);
            return z10;
        } catch (java.lang.Throwable th) {
            android.util.Log.w("UWVActivity", "_getBooleanFlag: ".concat(str), th);
            return z9;
        }
    }
}
