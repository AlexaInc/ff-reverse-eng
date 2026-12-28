package c;

import a.C0430c;
import a.C0431e;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.garena.unity.webview.IUnityMessenger;
import com.garena.unity.webview.WebViewManager;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* renamed from: c.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0576a0 implements InterfaceC0596k0 {

    /* renamed from: j, reason: collision with root package name */
    public static volatile C0576a0 f9178j;

    /* renamed from: k, reason: collision with root package name */
    public static volatile boolean f9179k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile int f9180l;

    /* renamed from: a, reason: collision with root package name */
    public Activity f9181a;

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f9182b;

    /* renamed from: g, reason: collision with root package name */
    public View f9187g;

    /* renamed from: i, reason: collision with root package name */
    public IUnityMessenger f9189i;

    /* renamed from: c, reason: collision with root package name */
    public final Gson f9183c = new Gson();

    /* renamed from: d, reason: collision with root package name */
    public volatile HashMap f9184d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public volatile HashMap f9185e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f9186f = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    public volatile int f9188h = 0;

    public static void F(C0576a0 c0576a0) {
        View view;
        FrameLayout frameLayout;
        boolean z5 = true;
        boolean z6 = true;
        for (Map.Entry entry : c0576a0.f9184d.entrySet()) {
            boolean z7 = false;
            z5 &= entry.getValue() == null;
            if (entry.getValue() == null || ((WebView) entry.getValue()).getVisibility() != 0) {
                z7 = true;
            }
            z6 &= z7;
        }
        if (z5 && (frameLayout = c0576a0.f9182b) != null) {
            frameLayout.setVisibility(4);
        }
        if (!z6 || (view = c0576a0.f9187g) == null) {
            return;
        }
        view.requestFocus();
    }

    public static void G(C0576a0 c0576a0, int i5, String str, WebView webView) {
        C0576a0 c0576a02;
        int i6;
        String str2;
        WebView webView2;
        Throwable th;
        c0576a0.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            c0576a0.e(i5, str, webView);
            return;
        }
        if (webView.getWidth() <= 0 || webView.getHeight() <= 0) {
            c0576a0.M(i5, "@captureScreenshot(): PixelCopy has an invalid WebView size, falling back to View.draw");
            c0576a0.e(i5, str, webView);
            return;
        }
        Bitmap bitmap = null;
        try {
            int[] iArr = new int[2];
            webView.getLocationInWindow(iArr);
            int i7 = iArr[0];
            Rect rect = new Rect(i7, iArr[1], webView.getWidth() + i7, iArr[1] + webView.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap(webView.getWidth(), webView.getHeight(), Bitmap.Config.ARGB_8888);
            try {
                c0576a02 = c0576a0;
                i6 = i5;
                str2 = str;
                webView2 = webView;
                try {
                    PixelCopy.request(c0576a0.f9181a.getWindow(), rect, createBitmap, new PixelCopyOnPixelCopyFinishedListenerC0587g(c0576a02, i6, str2, createBitmap, webView2), new Handler(Looper.getMainLooper()));
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    bitmap = createBitmap;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    c0576a02.J(i6, "@captureScreenshot(): PixelCopy request failed, falling back to View.draw", th);
                    c0576a02.e(i6, str2, webView2);
                }
            } catch (Throwable th3) {
                th = th3;
                c0576a02 = c0576a0;
                i6 = i5;
                str2 = str;
                webView2 = webView;
            }
        } catch (Throwable th4) {
            c0576a02 = c0576a0;
            i6 = i5;
            str2 = str;
            webView2 = webView;
            th = th4;
        }
    }

    public static void H(C0576a0 c0576a0, int i5, String str, String str2, String str3) {
        WebView webView;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        c0576a0.M(i5, "@runJavaScript(): execute " + str2 + ": " + str3);
        if (webView == null) {
            c0576a0.I(i5, "WebView is null: " + i5, str2, str3);
            return;
        }
        try {
            c0576a0.M(i5, "?evaluateJavascript()");
            webView.evaluateJavascript(str, new C0575a(c0576a0, str2, i5, str3));
            c0576a0.M(i5, "!evaluateJavascript()");
        } catch (Throwable th) {
            c0576a0.J(i5, "@evaluateJavascript()", th);
            c0576a0.I(i5, th.getMessage(), str2, str3);
        }
    }

    public static void K(C0576a0 c0576a0) {
        c0576a0.getClass();
        CookieManager cookieManager = CookieManager.getInstance();
        try {
            cookieManager.removeSessionCookies(null);
            cookieManager.removeAllCookies(null);
            cookieManager.flush();
        } catch (Throwable unused) {
        }
    }

    public static String L(C0576a0 c0576a0) {
        c0576a0.getClass();
        try {
            WebView webView = new WebView(c0576a0.f9181a);
            webView.clearFormData();
            webView.clearHistory();
            webView.clearMatches();
            webView.clearCache(true);
            webView.destroy();
            return "";
        } catch (Throwable th) {
            WebViewManager.Log("@clearCache()", th);
            return th.getMessage();
        }
    }

    public static void N(C0576a0 c0576a0) {
        c0576a0.getClass();
        try {
            WebStorage.getInstance().deleteAllData();
        } catch (Throwable unused) {
        }
    }

    public static synchronized C0576a0 O() {
        C0576a0 c0576a0;
        synchronized (C0576a0.class) {
            try {
                if (f9178j == null) {
                    f9178j = new C0576a0();
                }
                c0576a0 = f9178j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0576a0;
    }

    @Override // c.InterfaceC0596k0
    public final void A(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new h1(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final int B(String str, float f5, float f6, float f7, float f8, String str2) {
        int i5;
        if (this.f9181a == null) {
            return -1;
        }
        synchronized (this) {
            this.f9188h++;
            i5 = this.f9188h;
        }
        a.e1 e1Var = new a.e1();
        e1Var.f3706h = str;
        e1Var.f3700b = true;
        this.f9185e.put(Integer.valueOf(i5), e1Var);
        this.f9181a.runOnUiThread(new RunnableC0570H(this, i5, str2, f5, f6, f7, f8, str));
        return i5;
    }

    @Override // c.InterfaceC0596k0
    public final void C(int i5, String[] strArr, int[] iArr) {
        D0 d02;
        if (i5 != 8227) {
            return;
        }
        synchronized (this.f9185e) {
            try {
                for (a.e1 e1Var : this.f9185e.values()) {
                    if (e1Var != null && (d02 = e1Var.f3713x) != null) {
                        d02.d(strArr, iArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // c.InterfaceC0596k0
    public final void D(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new N(this, i5));
    }

    public final void E(int i5, String str, Throwable th) {
        f(i5, "OnWebViewMessage_Android", str + ": " + th.getClass().getName() + ": " + th.getMessage());
    }

    public final void I(int i5, String str, String str2, String str3) {
        M(i5, "@sendJavaScriptErrorToUnity: " + str);
        Gson gson = this.f9183c;
        C0431e c0431e = new C0431e();
        c0431e.error = str;
        c0431e.callback = str2;
        c0431e.id = str3;
        f(i5, "OnJavaScriptResult", gson.toJson(c0431e));
    }

    public final void J(int i5, String str, Throwable th) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null && e1Var.f3708j) {
            E(i5, str, th);
        }
    }

    public final void M(int i5, String str) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null && e1Var.f3708j) {
            f(i5, "OnWebViewMessage_Android", str);
        }
    }

    public final synchronized a.e1 P(int i5) {
        return (a.e1) this.f9185e.get(Integer.valueOf(i5));
    }

    public final synchronized WebView Q(int i5) {
        return (WebView) this.f9184d.get(Integer.valueOf(i5));
    }

    @Override // c.InterfaceC0596k0
    public final void a() {
        boolean z5;
        try {
            CookieManager.getInstance();
            z5 = true;
        } catch (Throwable unused) {
            z5 = false;
        }
        WebViewManager.a("testResult", z5 + "");
    }

    @Override // c.InterfaceC0596k0
    public final void b() {
        Activity activity;
        if (i() && (activity = this.f9181a) != null) {
            activity.runOnUiThread(new RunnableC0599m(this));
        }
    }

    @Override // c.InterfaceC0596k0
    public final boolean c(int i5) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null) {
            return e1Var.f3704f;
        }
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final void d() {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new RunnableC0595k(this));
    }

    @Override // c.InterfaceC0596k0
    public final void e() {
        Activity activity = this.f9181a;
        if (activity != null) {
            activity.runOnUiThread(new RunnableC0566D(this));
        }
    }

    @Override // c.InterfaceC0596k0
    public final void f() {
        c();
    }

    @Override // c.InterfaceC0596k0
    public final void g() {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new RunnableC0624z(this));
    }

    @Override // c.InterfaceC0596k0
    public final void h(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new X0(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final boolean i() {
        return this.f9181a != null;
    }

    @Override // c.InterfaceC0596k0
    public final void j() {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new RunnableC0574L(this));
    }

    @Override // c.InterfaceC0596k0
    public final void k(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new j1(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final void l(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new b1(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final boolean m(int i5) {
        a.e1 e1Var;
        if (this.f9181a == null) {
            return false;
        }
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null) {
            return !e1Var.f3703e;
        }
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final void n(Activity activity) {
        this.f9181a = activity;
        if (activity != null) {
            activity.runOnUiThread(new RunnableC0579c(this));
        }
    }

    @Override // c.InterfaceC0596k0
    public final void o(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new f1(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final String p(int i5) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        return e1Var != null ? e1Var.f3706h : "";
    }

    @Override // c.InterfaceC0596k0
    public final void q(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new V0(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final boolean r(String str, boolean z5) {
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final double s(int i5) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null) {
            return e1Var.f3705g;
        }
        return -1.0d;
    }

    @Override // c.InterfaceC0596k0
    public final void t() {
        Activity activity = this.f9181a;
        if (activity != null) {
            activity.runOnUiThread(new RunnableC0568F(this));
        }
    }

    @Override // c.InterfaceC0596k0
    public final void u(IUnityMessenger iUnityMessenger) {
        this.f9189i = iUnityMessenger;
    }

    @Override // c.InterfaceC0596k0
    public final void v(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new RunnableC0572J(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final void w(int i5, String str, String str2, String str3) {
        WebView webView;
        if (this.f9181a == null) {
            return;
        }
        M(i5, "@runJavaScript(): " + str3 + ": " + str2 + "\n" + str);
        synchronized (this) {
            webView = (WebView) this.f9184d.get(Integer.valueOf(i5));
        }
        a.e1 P5 = P(i5);
        if (webView == null) {
            if (P5 != null && P5.f3700b) {
                M(i5, "@runJavaScript(): queued " + str2 + ": " + str3);
                C0430c c0430c = new C0430c();
                c0430c.webViewId = i5;
                c0430c.code = str;
                c0430c.callback = str2;
                c0430c.id = str3;
                P5.f3707i.addLast(c0430c);
                return;
            }
            I(i5, "WebView is null: " + i5, str2, str3);
        }
        this.f9181a.runOnUiThread(new RunnableC0583e(this, i5, str, str2, str3));
    }

    @Override // c.InterfaceC0596k0
    public final void x(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new d1(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final boolean y() {
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final boolean z(int i5, String str) {
        if (this.f9181a == null || this.f9182b == null || str == null || str.length() <= 0) {
            return false;
        }
        this.f9181a.runOnUiThread(new RunnableC0591i(this, i5, str));
        return true;
    }

    public final void f(int i5, String str, String str2) {
        a.e1 e1Var;
        String str3;
        IUnityMessenger iUnityMessenger;
        synchronized (this) {
            e1Var = (a.e1) this.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var == null || (str3 = e1Var.f3699a) == null || str3.length() <= 0 || (iUnityMessenger = this.f9189i) == null) {
            return;
        }
        iUnityMessenger.Send(e1Var.f3699a, str, str2);
    }

    @Override // c.InterfaceC0596k0
    public final void i(int i5, String str) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new l1(this, i5, str));
    }

    @Override // c.InterfaceC0596k0
    public final void a(int i5) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Z0(this, i5));
    }

    @Override // c.InterfaceC0596k0
    public final void d(int i5, String str) {
        Activity activity = this.f9181a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new P(this, i5, str));
    }

    public final void e(int i5, String str, WebView webView) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(this.f9182b.getWidth(), this.f9182b.getHeight(), Bitmap.Config.ARGB_8888);
            try {
                this.f9182b.draw(new Canvas(createBitmap));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView.getLayoutParams();
                int i6 = layoutParams.leftMargin;
                int height = this.f9182b.getHeight();
                int i7 = layoutParams.height;
                bitmap2 = Bitmap.createBitmap(createBitmap, i6, (height - i7) - layoutParams.bottomMargin, layoutParams.width, i7);
                String a5 = a(str, bitmap2);
                if (this.f9186f.remove(Integer.valueOf(i5))) {
                    f(i5, "OnCaptureScreenshotSuccess", a5);
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                if (createBitmap == null || createBitmap.isRecycled()) {
                    return;
                }
                createBitmap.recycle();
            } catch (Throwable th) {
                th = th;
                bitmap = bitmap2;
                bitmap2 = createBitmap;
                try {
                    String simpleName = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    if (this.f9186f.remove(Integer.valueOf(i5))) {
                        f(i5, "OnCaptureScreenshotFailure", simpleName);
                    }
                } finally {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
    }

    @Override // c.InterfaceC0596k0
    public final boolean l() {
        return this.f9181a != null;
    }

    public final String a(String str, Bitmap bitmap) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        File externalFilesDir = this.f9181a.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            File file = new File(externalFilesDir, str + ".jpg");
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return file.getAbsolutePath();
                }
                throw new IllegalStateException("Failed to encode screenshot JPEG");
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    throw th;
                }
                throw th;
            }
        }
        throw new IllegalStateException("External files directory is unavailable");
    }

    @Override // c.InterfaceC0596k0
    public final void c() {
        Activity activity = this.f9181a;
        if (activity != null) {
            activity.runOnUiThread(new RunnableC0564B(this));
        }
    }

    @Override // c.InterfaceC0596k0
    public final void m() {
        Activity activity;
        if (l() && (activity = this.f9181a) != null) {
            activity.runOnUiThread(new RunnableC0620x(this));
        }
    }
}
