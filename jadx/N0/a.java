package N0;

import O0.a;
import O0.g;
import O0.k;
import O0.l;
import O0.m;
import O0.n;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {
    private static k a(WebSettings webSettings) {
        try {
            return n.c().a(webSettings);
        } catch (ClassCastException e5) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e5;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e5);
            return new l();
        }
    }

    public static void b(WebSettings webSettings, int i5) {
        a.h hVar = m.f1720T;
        if (hVar.b()) {
            g.a(webSettings, i5);
        } else {
            if (!hVar.c()) {
                throw m.a();
            }
            a(webSettings).a(i5);
        }
    }
}
