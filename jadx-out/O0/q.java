package O0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface f3003a;

    public q(org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f3003a = webkitToCompatConverterBoundaryInterface;
    }

    public O0.k a(android.webkit.WebSettings webSettings) {
        return new O0.k((org.chromium.support_lib_boundary.WebSettingsBoundaryInterface) r8.a.a(org.chromium.support_lib_boundary.WebSettingsBoundaryInterface.class, this.f3003a.convertSettings(webSettings)));
    }
}
