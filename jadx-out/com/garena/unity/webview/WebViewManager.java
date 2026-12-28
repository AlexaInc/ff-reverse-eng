package com.garena.unity.webview;

/* loaded from: /home/user/ff_apk/classes.dex */
public class WebViewManager {

    /* renamed from: a, reason: collision with root package name */
    public static c.InterfaceC0942k0 f15468a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f15469b;

    /* renamed from: c, reason: collision with root package name */
    public static android.app.Activity f15470c;

    /* renamed from: d, reason: collision with root package name */
    public static com.garena.unity.webview.IUnityMessenger f15471d;

    /* renamed from: e, reason: collision with root package name */
    public static java.lang.String f15472e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f15473f;

    /* renamed from: g, reason: collision with root package name */
    public static java.lang.String f15474g;

    public static void Log(java.lang.String str) {
        a("OnWebViewMessage_Android", str);
    }

    public static boolean RunOnUiThread(java.lang.Runnable runnable) {
        android.app.Activity activity = f15470c;
        if (activity == null) {
            return false;
        }
        activity.runOnUiThread(runnable);
        return true;
    }

    public static void a(java.lang.String str, java.lang.String str2) {
        com.garena.unity.webview.IUnityMessenger iUnityMessenger;
        java.lang.String str3 = f15472e;
        if (str3 == null || str3.length() <= 0 || (iUnityMessenger = f15471d) == null) {
            return;
        }
        iUnityMessenger.Send(f15472e, str, str2);
    }

    public static boolean canClearCache() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.l();
        }
        return false;
    }

    public static boolean canClearCookies() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.i();
        }
        return false;
    }

    public static boolean canDisableWebView() {
        return android.os.Build.VERSION.SDK_INT >= 28;
    }

    public static void canGoBackward(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.q(i9);
        }
    }

    public static void canGoForward(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.h(i9);
        }
    }

    public static boolean captureScreenshot(int i9, java.lang.String str) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.z(i9, str);
        }
        return false;
    }

    public static void clearCache() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.m();
        }
    }

    public static void clearCookies() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.b();
        }
    }

    public static void clearData() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.d();
        }
    }

    public static void close(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.v(i9);
        }
    }

    public static void closeAll() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.j();
        }
    }

    public static void configure(boolean z9) {
        c.InterfaceC0942k0 O9;
        if (f15469b != z9 || f15468a == null) {
            f15469b = z9;
            c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
            if (interfaceC0942k0 != null) {
                interfaceC0942k0.c();
                f15468a = null;
            }
            if (f15468a == null) {
                if (f15469b) {
                    synchronized (c.P0.class) {
                        try {
                            if (c.P0.f12125r == null) {
                                c.P0.f12125r = new c.P0();
                            }
                            O9 = c.P0.f12125r;
                        } catch (java.lang.Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    O9 = c.C0922a0.O();
                }
                f15468a = O9;
                O9.n(f15470c);
                f15468a.u(f15471d);
            }
        }
    }

    public static void fetchWebViewURL(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.x(i9);
        }
    }

    public static double getLoadingProgress(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.s(i9);
        }
        return 0.0d;
    }

    public static java.lang.String getNameInJavaScript() {
        return f15474g;
    }

    public static boolean getSendConsoleMessagesToUnity() {
        return f15473f;
    }

    public static java.lang.String getURL(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        return interfaceC0942k0 != null ? interfaceC0942k0.p(i9) : "";
    }

    public static void getUserAgentString(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.k(i9);
        }
    }

    public static void goBackward(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.a(i9);
        }
    }

    public static void goForward(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.l(i9);
        }
    }

    public static void hide(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.A(i9);
        }
    }

    public static boolean ignoreActivityWindowFocusChanged() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.y();
        }
        return false;
    }

    public static boolean isLoading(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.c(i9);
        }
        return false;
    }

    public static boolean isShowingCustomView() {
        c.D0 d02;
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        boolean z9 = false;
        if (interfaceC0942k0 == null) {
            return false;
        }
        if (interfaceC0942k0 instanceof c.C0922a0) {
            c.C0922a0 c0922a0 = (c.C0922a0) interfaceC0942k0;
            if (c0922a0.f12177e != null && c0922a0.f12177e.size() > 0) {
                for (a.e1 e1Var : c0922a0.f12177e.values()) {
                    if (e1Var != null && (d02 = e1Var.f6512x) != null) {
                        z9 |= d02.f12072b;
                    }
                }
            }
        }
        return z9;
    }

    public static void move(int i9, float f9, float f10, float f11, float f12) {
    }

    public static void onActivityCreate(android.app.Activity activity) {
        f15470c = activity;
    }

    public static void onActivityDestroy(android.app.Activity activity) {
        f15470c = null;
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.f();
        }
    }

    public static void onActivityPause(android.app.Activity activity) {
    }

    public static void onActivityResult(int i9, int i10, android.content.Intent intent) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null && (interfaceC0942k0 instanceof c.C0922a0) && i9 == 8226) {
            c.D0.a(i10, intent);
        }
    }

    public static void onActivityResume(android.app.Activity activity) {
    }

    public static void onActivityStart(android.app.Activity activity) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.e();
        }
    }

    public static void onActivityStop(android.app.Activity activity) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.t();
        }
    }

    public static boolean onBackPressed(android.app.Activity activity) {
        c.D0 d02;
        boolean z9;
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null && (interfaceC0942k0 instanceof c.C0922a0)) {
            c.C0922a0 c0922a0 = (c.C0922a0) interfaceC0942k0;
            if (c0922a0.f12177e != null && c0922a0.f12177e.size() > 0) {
                boolean z10 = false;
                for (a.e1 e1Var : c0922a0.f12177e.values()) {
                    if (e1Var != null && (d02 = e1Var.f6512x) != null) {
                        if (d02.f12072b) {
                            d02.onHideCustomView();
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 |= z9;
                    }
                }
                return z10;
            }
        }
        return false;
    }

    public static void onRequestPermissionsResult(int i9, java.lang.String[] strArr, int[] iArr) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.C(i9, strArr, iArr);
        }
    }

    public static int open(java.lang.String str, float f9, float f10, float f11, float f12, java.lang.String str2) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.B(str, f9, f10, f11, f12, str2);
        }
        return -1;
    }

    public static void redirectTo(int i9, java.lang.String str) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.d(i9, str);
        }
    }

    public static void reload(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.D(i9);
        }
    }

    public static void runJavaScript(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.w(i9, str, str2, str3);
        }
    }

    public static boolean setBoolFlag(java.lang.String str, boolean z9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.r(str, z9);
        }
        return false;
    }

    public static void setCaptureScreenshotImpl(int i9) {
        int i10 = i9 == 0 ? 0 : 1;
        c.C0922a0.f12172l = i10;
        c.P0.f12122o = i10;
    }

    public static void setNameInJavaScript(java.lang.String str) {
        f15474g = str;
    }

    public static void setSendConsoleMessagesToUnity(boolean z9) {
        f15473f = z9;
    }

    public static void setUnityMessenger(com.garena.unity.webview.IUnityMessenger iUnityMessenger) {
        f15471d = iUnityMessenger;
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.u(iUnityMessenger);
        }
    }

    public static void setUnitySendMessageGameObjectName(java.lang.String str) {
        f15472e = str;
    }

    public static void setUserAgentString(int i9, java.lang.String str) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.i(i9, str);
        }
    }

    public static void setWebContentDebuggingEnabled(boolean z9) {
        c.C0922a0.f12171k = z9;
        c.P0.f12121n = z9;
    }

    public static void setWebViewActivityDebugLog(boolean z9) {
        c.P0.f12123p = z9;
    }

    public static void show(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.o(i9);
        }
    }

    public static boolean showing(int i9) {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            return interfaceC0942k0.m(i9);
        }
        return false;
    }

    public static void test() {
        f15468a.a();
    }

    public static boolean thisProcessCanUseWebView() {
        try {
            android.webkit.CookieManager.getInstance();
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    public static boolean tryDisableWebView() {
        if (canDisableWebView()) {
            try {
                android.webkit.WebView.disableWebView();
                return true;
            } catch (java.lang.IllegalStateException e9) {
                android.util.Log.w("WebView", "WebView already loaded!", e9);
            }
        }
        return false;
    }

    public static void webStorage_DeleteAllData() {
        c.InterfaceC0942k0 interfaceC0942k0 = f15468a;
        if (interfaceC0942k0 != null) {
            interfaceC0942k0.g();
        }
    }

    public static void Log(java.lang.String str, java.lang.Throwable th) {
        a("OnWebViewMessage_Android", str + ": " + th.getClass().getName() + ": " + th.getMessage());
    }
}
