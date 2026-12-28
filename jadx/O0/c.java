package O0;

import android.content.pm.PackageInfo;
import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {
    public static PackageInfo a() {
        PackageInfo currentWebViewPackage;
        currentWebViewPackage = WebView.getCurrentWebViewPackage();
        return currentWebViewPackage;
    }
}
