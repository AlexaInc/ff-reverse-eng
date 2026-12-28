package O0;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f1778a;

    public q(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f1778a = webkitToCompatConverterBoundaryInterface;
    }

    public k a(WebSettings webSettings) {
        return new k((WebSettingsBoundaryInterface) r8.a.a(WebSettingsBoundaryInterface.class, this.f1778a.convertSettings(webSettings)));
    }
}
