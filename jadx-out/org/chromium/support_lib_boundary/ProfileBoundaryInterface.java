package org.chromium.support_lib_boundary;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface ProfileBoundaryInterface {
    void clearPrefetch(java.lang.String str, java.util.concurrent.Executor executor, java.lang.reflect.InvocationHandler invocationHandler);

    android.webkit.CookieManager getCookieManager();

    android.webkit.GeolocationPermissions getGeoLocationPermissions();

    java.lang.String getName();

    android.webkit.ServiceWorkerController getServiceWorkerController();

    android.webkit.WebStorage getWebStorage();

    void prefetchUrl(java.lang.String str, android.os.CancellationSignal cancellationSignal, java.util.concurrent.Executor executor, java.lang.reflect.InvocationHandler invocationHandler);

    void prefetchUrl(java.lang.String str, android.os.CancellationSignal cancellationSignal, java.util.concurrent.Executor executor, java.lang.reflect.InvocationHandler invocationHandler, java.lang.reflect.InvocationHandler invocationHandler2);

    void setSpeculativeLoadingConfig(java.lang.reflect.InvocationHandler invocationHandler);
}
