package c;

/* renamed from: c.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0922a0 implements c.InterfaceC0942k0 {

    /* renamed from: j, reason: collision with root package name */
    public static volatile c.C0922a0 f12170j;

    /* renamed from: k, reason: collision with root package name */
    public static volatile boolean f12171k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile int f12172l;

    /* renamed from: a, reason: collision with root package name */
    public android.app.Activity f12173a;

    /* renamed from: b, reason: collision with root package name */
    public android.widget.FrameLayout f12174b;

    /* renamed from: g, reason: collision with root package name */
    public android.view.View f12179g;

    /* renamed from: i, reason: collision with root package name */
    public com.garena.unity.webview.IUnityMessenger f12181i;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.gson.Gson f12175c = new com.google.gson.Gson();

    /* renamed from: d, reason: collision with root package name */
    public volatile java.util.HashMap f12176d = new java.util.HashMap();

    /* renamed from: e, reason: collision with root package name */
    public volatile java.util.HashMap f12177e = new java.util.HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final java.util.HashSet f12178f = new java.util.HashSet();

    /* renamed from: h, reason: collision with root package name */
    public volatile int f12180h = 0;

    public static void F(c.C0922a0 c0922a0) {
        android.view.View view;
        android.widget.FrameLayout frameLayout;
        boolean z9 = true;
        boolean z10 = true;
        for (java.util.Map.Entry entry : c0922a0.f12176d.entrySet()) {
            boolean z11 = false;
            z9 &= entry.getValue() == null;
            if (entry.getValue() == null || ((android.webkit.WebView) entry.getValue()).getVisibility() != 0) {
                z11 = true;
            }
            z10 &= z11;
        }
        if (z9 && (frameLayout = c0922a0.f12174b) != null) {
            frameLayout.setVisibility(4);
        }
        if (!z10 || (view = c0922a0.f12179g) == null) {
            return;
        }
        view.requestFocus();
    }

    public static void G(c.C0922a0 c0922a0, int i9, java.lang.String str, android.webkit.WebView webView) {
        c.C0922a0 c0922a02;
        int i10;
        java.lang.String str2;
        android.webkit.WebView webView2;
        java.lang.Throwable th;
        c0922a0.getClass();
        if (android.os.Build.VERSION.SDK_INT < 26) {
            c0922a0.e(i9, str, webView);
            return;
        }
        if (webView.getWidth() <= 0 || webView.getHeight() <= 0) {
            c0922a0.M(i9, "@captureScreenshot(): PixelCopy has an invalid WebView size, falling back to View.draw");
            c0922a0.e(i9, str, webView);
            return;
        }
        android.graphics.Bitmap bitmap = null;
        try {
            int[] iArr = new int[2];
            webView.getLocationInWindow(iArr);
            int i11 = iArr[0];
            android.graphics.Rect rect = new android.graphics.Rect(i11, iArr[1], webView.getWidth() + i11, iArr[1] + webView.getHeight());
            android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(webView.getWidth(), webView.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
            try {
                c0922a02 = c0922a0;
                i10 = i9;
                str2 = str;
                webView2 = webView;
                try {
                    android.view.PixelCopy.request(c0922a0.f12173a.getWindow(), rect, createBitmap, new c.PixelCopyOnPixelCopyFinishedListenerC0933g(c0922a02, i10, str2, createBitmap, webView2), new android.os.Handler(android.os.Looper.getMainLooper()));
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    th = th;
                    bitmap = createBitmap;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    c0922a02.J(i10, "@captureScreenshot(): PixelCopy request failed, falling back to View.draw", th);
                    c0922a02.e(i10, str2, webView2);
                }
            } catch (java.lang.Throwable th3) {
                th = th3;
                c0922a02 = c0922a0;
                i10 = i9;
                str2 = str;
                webView2 = webView;
            }
        } catch (java.lang.Throwable th4) {
            c0922a02 = c0922a0;
            i10 = i9;
            str2 = str;
            webView2 = webView;
            th = th4;
        }
    }

    public static void H(c.C0922a0 c0922a0, int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        android.webkit.WebView webView;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        c0922a0.M(i9, "@runJavaScript(): execute " + str2 + ": " + str3);
        if (webView == null) {
            c0922a0.I(i9, "WebView is null: " + i9, str2, str3);
            return;
        }
        try {
            c0922a0.M(i9, "?evaluateJavascript()");
            webView.evaluateJavascript(str, new c.C0921a(c0922a0, str2, i9, str3));
            c0922a0.M(i9, "!evaluateJavascript()");
        } catch (java.lang.Throwable th) {
            c0922a0.J(i9, "@evaluateJavascript()", th);
            c0922a0.I(i9, th.getMessage(), str2, str3);
        }
    }

    public static void K(c.C0922a0 c0922a0) {
        c0922a0.getClass();
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        try {
            cookieManager.removeSessionCookies(null);
            cookieManager.removeAllCookies(null);
            cookieManager.flush();
        } catch (java.lang.Throwable unused) {
        }
    }

    public static java.lang.String L(c.C0922a0 c0922a0) {
        c0922a0.getClass();
        try {
            android.webkit.WebView webView = new android.webkit.WebView(c0922a0.f12173a);
            webView.clearFormData();
            webView.clearHistory();
            webView.clearMatches();
            webView.clearCache(true);
            webView.destroy();
            return "";
        } catch (java.lang.Throwable th) {
            com.garena.unity.webview.WebViewManager.Log("@clearCache()", th);
            return th.getMessage();
        }
    }

    public static void N(c.C0922a0 c0922a0) {
        c0922a0.getClass();
        try {
            android.webkit.WebStorage.getInstance().deleteAllData();
        } catch (java.lang.Throwable unused) {
        }
    }

    public static synchronized c.C0922a0 O() {
        c.C0922a0 c0922a0;
        synchronized (c.C0922a0.class) {
            try {
                if (f12170j == null) {
                    f12170j = new c.C0922a0();
                }
                c0922a0 = f12170j;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c0922a0;
    }

    @Override // c.InterfaceC0942k0
    public final void A(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.h1(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final int B(java.lang.String str, float f9, float f10, float f11, float f12, java.lang.String str2) {
        int i9;
        if (this.f12173a == null) {
            return -1;
        }
        synchronized (this) {
            this.f12180h++;
            i9 = this.f12180h;
        }
        a.e1 e1Var = new a.e1();
        e1Var.f6505h = str;
        e1Var.f6499b = true;
        this.f12177e.put(java.lang.Integer.valueOf(i9), e1Var);
        this.f12173a.runOnUiThread(new c.RunnableC0916H(this, i9, str2, f9, f10, f11, f12, str));
        return i9;
    }

    @Override // c.InterfaceC0942k0
    public final void C(int i9, java.lang.String[] strArr, int[] iArr) {
        c.D0 d02;
        if (i9 != 8227) {
            return;
        }
        synchronized (this.f12177e) {
            try {
                for (a.e1 e1Var : this.f12177e.values()) {
                    if (e1Var != null && (d02 = e1Var.f6512x) != null) {
                        d02.d(strArr, iArr);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // c.InterfaceC0942k0
    public final void D(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.N(this, i9));
    }

    public final void E(int i9, java.lang.String str, java.lang.Throwable th) {
        f(i9, "OnWebViewMessage_Android", str + ": " + th.getClass().getName() + ": " + th.getMessage());
    }

    public final void I(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        M(i9, "@sendJavaScriptErrorToUnity: " + str);
        com.google.gson.Gson gson = this.f12175c;
        a.C0746e c0746e = new a.C0746e();
        c0746e.error = str;
        c0746e.callback = str2;
        c0746e.id = str3;
        f(i9, "OnJavaScriptResult", gson.toJson(c0746e));
    }

    public final void J(int i9, java.lang.String str, java.lang.Throwable th) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null && e1Var.f6507j) {
            E(i9, str, th);
        }
    }

    public final void M(int i9, java.lang.String str) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null && e1Var.f6507j) {
            f(i9, "OnWebViewMessage_Android", str);
        }
    }

    public final synchronized a.e1 P(int i9) {
        return (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
    }

    public final synchronized android.webkit.WebView Q(int i9) {
        return (android.webkit.WebView) this.f12176d.get(java.lang.Integer.valueOf(i9));
    }

    @Override // c.InterfaceC0942k0
    public final void a() {
        boolean z9;
        try {
            android.webkit.CookieManager.getInstance();
            z9 = true;
        } catch (java.lang.Throwable unused) {
            z9 = false;
        }
        com.garena.unity.webview.WebViewManager.a("testResult", z9 + "");
    }

    @Override // c.InterfaceC0942k0
    public final void b() {
        android.app.Activity activity;
        if (i() && (activity = this.f12173a) != null) {
            activity.runOnUiThread(new c.RunnableC0945m(this));
        }
    }

    @Override // c.InterfaceC0942k0
    public final boolean c(int i9) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null) {
            return e1Var.f6503f;
        }
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final void d() {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.RunnableC0941k(this));
    }

    @Override // c.InterfaceC0942k0
    public final void e() {
        android.app.Activity activity = this.f12173a;
        if (activity != null) {
            activity.runOnUiThread(new c.RunnableC0912D(this));
        }
    }

    @Override // c.InterfaceC0942k0
    public final void f() {
        c();
    }

    @Override // c.InterfaceC0942k0
    public final void g() {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.RunnableC0970z(this));
    }

    @Override // c.InterfaceC0942k0
    public final void h(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.X0(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final boolean i() {
        return this.f12173a != null;
    }

    @Override // c.InterfaceC0942k0
    public final void j() {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.RunnableC0920L(this));
    }

    @Override // c.InterfaceC0942k0
    public final void k(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.j1(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final void l(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.b1(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final boolean m(int i9) {
        a.e1 e1Var;
        if (this.f12173a == null) {
            return false;
        }
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null) {
            return !e1Var.f6502e;
        }
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final void n(android.app.Activity activity) {
        this.f12173a = activity;
        if (activity != null) {
            activity.runOnUiThread(new c.RunnableC0925c(this));
        }
    }

    @Override // c.InterfaceC0942k0
    public final void o(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.f1(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final java.lang.String p(int i9) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        return e1Var != null ? e1Var.f6505h : "";
    }

    @Override // c.InterfaceC0942k0
    public final void q(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.V0(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final boolean r(java.lang.String str, boolean z9) {
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final double s(int i9) {
        a.e1 e1Var;
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null) {
            return e1Var.f6504g;
        }
        return -1.0d;
    }

    @Override // c.InterfaceC0942k0
    public final void t() {
        android.app.Activity activity = this.f12173a;
        if (activity != null) {
            activity.runOnUiThread(new c.RunnableC0914F(this));
        }
    }

    @Override // c.InterfaceC0942k0
    public final void u(com.garena.unity.webview.IUnityMessenger iUnityMessenger) {
        this.f12181i = iUnityMessenger;
    }

    @Override // c.InterfaceC0942k0
    public final void v(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.RunnableC0918J(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final void w(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        android.webkit.WebView webView;
        if (this.f12173a == null) {
            return;
        }
        M(i9, "@runJavaScript(): " + str3 + ": " + str2 + "\n" + str);
        synchronized (this) {
            webView = (android.webkit.WebView) this.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        a.e1 P8 = P(i9);
        if (webView == null) {
            if (P8 != null && P8.f6499b) {
                M(i9, "@runJavaScript(): queued " + str2 + ": " + str3);
                a.C0745c c0745c = new a.C0745c();
                c0745c.webViewId = i9;
                c0745c.code = str;
                c0745c.callback = str2;
                c0745c.id = str3;
                P8.f6506i.addLast(c0745c);
                return;
            }
            I(i9, "WebView is null: " + i9, str2, str3);
        }
        this.f12173a.runOnUiThread(new c.RunnableC0929e(this, i9, str, str2, str3));
    }

    @Override // c.InterfaceC0942k0
    public final void x(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.d1(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final boolean y() {
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final boolean z(int i9, java.lang.String str) {
        if (this.f12173a == null || this.f12174b == null || str == null || str.length() <= 0) {
            return false;
        }
        this.f12173a.runOnUiThread(new c.RunnableC0937i(this, i9, str));
        return true;
    }

    public final void f(int i9, java.lang.String str, java.lang.String str2) {
        a.e1 e1Var;
        java.lang.String str3;
        com.garena.unity.webview.IUnityMessenger iUnityMessenger;
        synchronized (this) {
            e1Var = (a.e1) this.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var == null || (str3 = e1Var.f6498a) == null || str3.length() <= 0 || (iUnityMessenger = this.f12181i) == null) {
            return;
        }
        iUnityMessenger.Send(e1Var.f6498a, str, str2);
    }

    @Override // c.InterfaceC0942k0
    public final void i(int i9, java.lang.String str) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.l1(this, i9, str));
    }

    @Override // c.InterfaceC0942k0
    public final void a(int i9) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.Z0(this, i9));
    }

    @Override // c.InterfaceC0942k0
    public final void d(int i9, java.lang.String str) {
        android.app.Activity activity = this.f12173a;
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new c.P(this, i9, str));
    }

    public final void e(int i9, java.lang.String str, android.webkit.WebView webView) {
        android.graphics.Bitmap bitmap;
        android.graphics.Bitmap bitmap2 = null;
        try {
            android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(this.f12174b.getWidth(), this.f12174b.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
            try {
                this.f12174b.draw(new android.graphics.Canvas(createBitmap));
                android.widget.FrameLayout.LayoutParams layoutParams = (android.widget.FrameLayout.LayoutParams) webView.getLayoutParams();
                int i10 = layoutParams.leftMargin;
                int height = this.f12174b.getHeight();
                int i11 = layoutParams.height;
                bitmap2 = android.graphics.Bitmap.createBitmap(createBitmap, i10, (height - i11) - layoutParams.bottomMargin, layoutParams.width, i11);
                java.lang.String a9 = a(str, bitmap2);
                if (this.f12178f.remove(java.lang.Integer.valueOf(i9))) {
                    f(i9, "OnCaptureScreenshotSuccess", a9);
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                if (createBitmap == null || createBitmap.isRecycled()) {
                    return;
                }
                createBitmap.recycle();
            } catch (java.lang.Throwable th) {
                th = th;
                bitmap = bitmap2;
                bitmap2 = createBitmap;
                try {
                    java.lang.String simpleName = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    if (this.f12178f.remove(java.lang.Integer.valueOf(i9))) {
                        f(i9, "OnCaptureScreenshotFailure", simpleName);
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
        } catch (java.lang.Throwable th2) {
            th = th2;
            bitmap = null;
        }
    }

    @Override // c.InterfaceC0942k0
    public final boolean l() {
        return this.f12173a != null;
    }

    public final java.lang.String a(java.lang.String str, android.graphics.Bitmap bitmap) {
        java.lang.Throwable th;
        java.io.FileOutputStream fileOutputStream;
        java.io.FileOutputStream fileOutputStream2 = null;
        java.io.File externalFilesDir = this.f12173a.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            java.io.File file = new java.io.File(externalFilesDir, str + ".jpg");
            try {
                fileOutputStream = new java.io.FileOutputStream(file);
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
            try {
                if (bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return file.getAbsolutePath();
                }
                throw new java.lang.IllegalStateException("Failed to encode screenshot JPEG");
            } catch (java.lang.Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    throw th;
                }
                throw th;
            }
        }
        throw new java.lang.IllegalStateException("External files directory is unavailable");
    }

    @Override // c.InterfaceC0942k0
    public final void c() {
        android.app.Activity activity = this.f12173a;
        if (activity != null) {
            activity.runOnUiThread(new c.RunnableC0910B(this));
        }
    }

    @Override // c.InterfaceC0942k0
    public final void m() {
        android.app.Activity activity;
        if (l() && (activity = this.f12173a) != null) {
            activity.runOnUiThread(new c.RunnableC0966x(this));
        }
    }
}
