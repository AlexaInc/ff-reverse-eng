package N0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {
    private static O0.k a(android.webkit.WebSettings webSettings) {
        try {
            return O0.n.c().a(webSettings);
        } catch (java.lang.ClassCastException e9) {
            if (android.os.Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e9;
            }
            android.util.Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e9);
            return new O0.l();
        }
    }

    public static void b(android.webkit.WebSettings webSettings, int i9) {
        O0.a.h hVar = O0.m.f2945T;
        if (hVar.b()) {
            O0.g.a(webSettings, i9);
        } else {
            if (!hVar.c()) {
                throw O0.m.a();
            }
            a(webSettings).a(i9);
        }
    }
}
