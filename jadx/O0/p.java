package O0;

import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class p implements o {

    /* renamed from: a, reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f1777a;

    public p(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f1777a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // O0.o
    public String[] a() {
        return this.f1777a.getSupportedFeatures();
    }

    @Override // O0.o
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) r8.a.a(StaticsBoundaryInterface.class, this.f1777a.getStatics());
    }

    @Override // O0.o
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) r8.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f1777a.getWebkitToCompatConverter());
    }
}
