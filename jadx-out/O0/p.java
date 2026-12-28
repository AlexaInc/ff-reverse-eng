package O0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class p implements O0.o {

    /* renamed from: a, reason: collision with root package name */
    final org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface f3002a;

    public p(org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f3002a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // O0.o
    public java.lang.String[] a() {
        return this.f3002a.getSupportedFeatures();
    }

    @Override // O0.o
    public org.chromium.support_lib_boundary.StaticsBoundaryInterface getStatics() {
        return (org.chromium.support_lib_boundary.StaticsBoundaryInterface) r8.a.a(org.chromium.support_lib_boundary.StaticsBoundaryInterface.class, this.f3002a.getStatics());
    }

    @Override // O0.o
    public org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface) r8.a.a(org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface.class, this.f3002a.getWebkitToCompatConverter());
    }
}
