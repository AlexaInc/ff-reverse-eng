package c;

import android.os.Bundle;
import android.util.Log;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9148a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9149b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9150c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9151d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9152e;

    public Q(Bundle bundle) {
        this.f9148a = false;
        this.f9149b = false;
        this.f9150c = false;
        this.f9151d = false;
        this.f9152e = true;
        if (UnityWebViewActivity.f12371y) {
            if (bundle == null) {
                Log.v("UWVActivity", "_open: flags is null");
            } else {
                for (String str : bundle.keySet()) {
                    Log.v("UWVActivity", "_open: flag " + str + ": " + bundle.get(str));
                }
            }
        }
        this.f9148a = a(bundle, "ignore_insets_on_touch", false);
        this.f9149b = a(bundle, "normalize_coords_on_touch", false);
        this.f9150c = a(bundle, "ignore_insets_during_layout_if_windowed", false);
        this.f9151d = a(bundle, "enforce_transparent_background_26", false);
        this.f9152e = a(bundle, "process_permission_requests", true);
    }

    public static boolean a(Bundle bundle, String str, boolean z5) {
        if (bundle == null) {
            return z5;
        }
        try {
            boolean z6 = bundle.getBoolean(str, z5);
            if (!UnityWebViewActivity.f12371y) {
                return z6;
            }
            Log.v("UWVActivity", "_getBooleanFlag: " + str + " = " + z6);
            return z6;
        } catch (Throwable th) {
            Log.w("UWVActivity", "_getBooleanFlag: ".concat(str), th);
            return z5;
        }
    }
}
