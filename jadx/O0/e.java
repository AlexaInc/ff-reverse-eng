package O0;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {
    public static ClassLoader a() {
        ClassLoader webViewClassLoader;
        webViewClassLoader = WebView.getWebViewClassLoader();
        return webViewClassLoader;
    }
}
