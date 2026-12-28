package com.garena.unity.webview;

import a.e1;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebView;
import c.C0576a0;
import c.D0;
import c.InterfaceC0596k0;
import c.P0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class WebViewManager {

    /* renamed from: a, reason: collision with root package name */
    public static InterfaceC0596k0 f12385a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f12386b;

    /* renamed from: c, reason: collision with root package name */
    public static Activity f12387c;

    /* renamed from: d, reason: collision with root package name */
    public static IUnityMessenger f12388d;

    /* renamed from: e, reason: collision with root package name */
    public static String f12389e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f12390f;

    /* renamed from: g, reason: collision with root package name */
    public static String f12391g;

    public static void Log(String str) {
        a("OnWebViewMessage_Android", str);
    }

    public static boolean RunOnUiThread(Runnable runnable) {
        Activity activity = f12387c;
        if (activity == null) {
            return false;
        }
        activity.runOnUiThread(runnable);
        return true;
    }

    public static void a(String str, String str2) {
        IUnityMessenger iUnityMessenger;
        String str3 = f12389e;
        if (str3 == null || str3.length() <= 0 || (iUnityMessenger = f12388d) == null) {
            return;
        }
        iUnityMessenger.Send(f12389e, str, str2);
    }

    public static boolean canClearCache() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.l();
        }
        return false;
    }

    public static boolean canClearCookies() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.i();
        }
        return false;
    }

    public static boolean canDisableWebView() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static void canGoBackward(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.q(i5);
        }
    }

    public static void canGoForward(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.h(i5);
        }
    }

    public static boolean captureScreenshot(int i5, String str) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.z(i5, str);
        }
        return false;
    }

    public static void clearCache() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.m();
        }
    }

    public static void clearCookies() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.b();
        }
    }

    public static void clearData() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.d();
        }
    }

    public static void close(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.v(i5);
        }
    }

    public static void closeAll() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.j();
        }
    }

    public static void configure(boolean z5) {
        InterfaceC0596k0 O5;
        if (f12386b != z5 || f12385a == null) {
            f12386b = z5;
            InterfaceC0596k0 interfaceC0596k0 = f12385a;
            if (interfaceC0596k0 != null) {
                interfaceC0596k0.c();
                f12385a = null;
            }
            if (f12385a == null) {
                if (f12386b) {
                    synchronized (P0.class) {
                        try {
                            if (P0.f9133r == null) {
                                P0.f9133r = new P0();
                            }
                            O5 = P0.f9133r;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    O5 = C0576a0.O();
                }
                f12385a = O5;
                O5.n(f12387c);
                f12385a.u(f12388d);
            }
        }
    }

    public static void fetchWebViewURL(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.x(i5);
        }
    }

    public static double getLoadingProgress(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.s(i5);
        }
        return 0.0d;
    }

    public static String getNameInJavaScript() {
        return f12391g;
    }

    public static boolean getSendConsoleMessagesToUnity() {
        return f12390f;
    }

    public static String getURL(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        return interfaceC0596k0 != null ? interfaceC0596k0.p(i5) : "";
    }

    public static void getUserAgentString(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.k(i5);
        }
    }

    public static void goBackward(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.a(i5);
        }
    }

    public static void goForward(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.l(i5);
        }
    }

    public static void hide(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.A(i5);
        }
    }

    public static boolean ignoreActivityWindowFocusChanged() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.y();
        }
        return false;
    }

    public static boolean isLoading(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.c(i5);
        }
        return false;
    }

    public static boolean isShowingCustomView() {
        D0 d02;
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        boolean z5 = false;
        if (interfaceC0596k0 == null) {
            return false;
        }
        if (interfaceC0596k0 instanceof C0576a0) {
            C0576a0 c0576a0 = (C0576a0) interfaceC0596k0;
            if (c0576a0.f9185e != null && c0576a0.f9185e.size() > 0) {
                for (e1 e1Var : c0576a0.f9185e.values()) {
                    if (e1Var != null && (d02 = e1Var.f3713x) != null) {
                        z5 |= d02.f9080b;
                    }
                }
            }
        }
        return z5;
    }

    public static void move(int i5, float f5, float f6, float f7, float f8) {
    }

    public static void onActivityCreate(Activity activity) {
        f12387c = activity;
    }

    public static void onActivityDestroy(Activity activity) {
        f12387c = null;
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.f();
        }
    }

    public static void onActivityPause(Activity activity) {
    }

    public static void onActivityResult(int i5, int i6, Intent intent) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null && (interfaceC0596k0 instanceof C0576a0) && i5 == 8226) {
            D0.a(i6, intent);
        }
    }

    public static void onActivityResume(Activity activity) {
    }

    public static void onActivityStart(Activity activity) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.e();
        }
    }

    public static void onActivityStop(Activity activity) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.t();
        }
    }

    public static boolean onBackPressed(Activity activity) {
        D0 d02;
        boolean z5;
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null && (interfaceC0596k0 instanceof C0576a0)) {
            C0576a0 c0576a0 = (C0576a0) interfaceC0596k0;
            if (c0576a0.f9185e != null && c0576a0.f9185e.size() > 0) {
                boolean z6 = false;
                for (e1 e1Var : c0576a0.f9185e.values()) {
                    if (e1Var != null && (d02 = e1Var.f3713x) != null) {
                        if (d02.f9080b) {
                            d02.onHideCustomView();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 |= z5;
                    }
                }
                return z6;
            }
        }
        return false;
    }

    public static void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.C(i5, strArr, iArr);
        }
    }

    public static int open(String str, float f5, float f6, float f7, float f8, String str2) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.B(str, f5, f6, f7, f8, str2);
        }
        return -1;
    }

    public static void redirectTo(int i5, String str) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.d(i5, str);
        }
    }

    public static void reload(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.D(i5);
        }
    }

    public static void runJavaScript(int i5, String str, String str2, String str3) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.w(i5, str, str2, str3);
        }
    }

    public static boolean setBoolFlag(String str, boolean z5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.r(str, z5);
        }
        return false;
    }

    public static void setCaptureScreenshotImpl(int i5) {
        int i6 = i5 == 0 ? 0 : 1;
        C0576a0.f9180l = i6;
        P0.f9130o = i6;
    }

    public static void setNameInJavaScript(String str) {
        f12391g = str;
    }

    public static void setSendConsoleMessagesToUnity(boolean z5) {
        f12390f = z5;
    }

    public static void setUnityMessenger(IUnityMessenger iUnityMessenger) {
        f12388d = iUnityMessenger;
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.u(iUnityMessenger);
        }
    }

    public static void setUnitySendMessageGameObjectName(String str) {
        f12389e = str;
    }

    public static void setUserAgentString(int i5, String str) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.i(i5, str);
        }
    }

    public static void setWebContentDebuggingEnabled(boolean z5) {
        C0576a0.f9179k = z5;
        P0.f9129n = z5;
    }

    public static void setWebViewActivityDebugLog(boolean z5) {
        P0.f9131p = z5;
    }

    public static void show(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.o(i5);
        }
    }

    public static boolean showing(int i5) {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            return interfaceC0596k0.m(i5);
        }
        return false;
    }

    public static void test() {
        f12385a.a();
    }

    public static boolean thisProcessCanUseWebView() {
        try {
            CookieManager.getInstance();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean tryDisableWebView() {
        if (canDisableWebView()) {
            try {
                WebView.disableWebView();
                return true;
            } catch (IllegalStateException e5) {
                Log.w("WebView", "WebView already loaded!", e5);
            }
        }
        return false;
    }

    public static void webStorage_DeleteAllData() {
        InterfaceC0596k0 interfaceC0596k0 = f12385a;
        if (interfaceC0596k0 != null) {
            interfaceC0596k0.g();
        }
    }

    public static void Log(String str, Throwable th) {
        a("OnWebViewMessage_Android", str + ": " + th.getClass().getName() + ": " + th.getMessage());
    }
}
