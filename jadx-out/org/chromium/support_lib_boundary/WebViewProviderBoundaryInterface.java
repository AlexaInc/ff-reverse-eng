package org.chromium.support_lib_boundary;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface WebViewProviderBoundaryInterface {
    java.lang.reflect.InvocationHandler addDocumentStartJavaScript(java.lang.String str, java.lang.String[] strArr);

    void addWebMessageListener(java.lang.String str, java.lang.String[] strArr, java.lang.reflect.InvocationHandler invocationHandler);

    java.lang.reflect.InvocationHandler[] createWebMessageChannel();

    java.lang.reflect.InvocationHandler getProfile();

    android.webkit.WebChromeClient getWebChromeClient();

    android.webkit.WebViewClient getWebViewClient();

    java.lang.reflect.InvocationHandler getWebViewNavigationClient();

    java.lang.reflect.InvocationHandler getWebViewRenderer();

    java.lang.reflect.InvocationHandler getWebViewRendererClient();

    void insertVisualStateCallback(long j9, java.lang.reflect.InvocationHandler invocationHandler);

    boolean isAudioMuted();

    void postMessageToMainFrame(java.lang.reflect.InvocationHandler invocationHandler, android.net.Uri uri);

    void prerenderUrl(java.lang.String str, android.os.CancellationSignal cancellationSignal, java.util.concurrent.Executor executor, android.webkit.ValueCallback<java.lang.Void> valueCallback, android.webkit.ValueCallback<java.lang.Throwable> valueCallback2);

    void prerenderUrl(java.lang.String str, android.os.CancellationSignal cancellationSignal, java.util.concurrent.Executor executor, java.lang.reflect.InvocationHandler invocationHandler, android.webkit.ValueCallback<java.lang.Void> valueCallback, android.webkit.ValueCallback<java.lang.Throwable> valueCallback2);

    void removeWebMessageListener(java.lang.String str);

    void saveState(android.os.Bundle bundle, int i9, boolean z9);

    void setAudioMuted(boolean z9);

    void setProfile(java.lang.String str);

    void setWebViewNavigationClient(java.lang.reflect.InvocationHandler invocationHandler);

    void setWebViewRendererClient(java.lang.reflect.InvocationHandler invocationHandler);
}
