package c;

import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.garena.unity.webview.WebViewManager;

/* renamed from: c.H, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0570H implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9097b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f9098c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f9099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f9100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f9101f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f9102g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9103h;

    public RunnableC0570H(C0576a0 c0576a0, int i5, String str, float f5, float f6, float f7, float f8, String str2) {
        this.f9103h = c0576a0;
        this.f9096a = i5;
        this.f9097b = str;
        this.f9098c = f5;
        this.f9099d = f6;
        this.f9100e = f7;
        this.f9101f = f8;
        this.f9102g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        C0576a0 c0576a0 = this.f9103h;
        int i5 = this.f9096a;
        synchronized (c0576a0) {
            e1Var = (a.e1) c0576a0.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var == null) {
            e1Var = new a.e1();
            this.f9103h.f9185e.put(Integer.valueOf(this.f9096a), e1Var);
        }
        try {
            WebView.setWebContentsDebuggingEnabled(C0576a0.f9179k);
            if (this.f9103h.f9184d.isEmpty()) {
                C0576a0 c0576a02 = this.f9103h;
                c0576a02.f9187g = c0576a02.f9181a.getCurrentFocus();
            }
            String str = this.f9097b;
            C0604o0 c0604o0 = (str == null || str.length() <= 0) ? new C0604o0() : (C0604o0) this.f9103h.f9183c.fromJson(this.f9097b, C0604o0.class);
            e1Var.f3708j = c0604o0.ExtraLog;
            e1Var.f3709k = c0604o0.AllowAudioCapture;
            e1Var.f3710l = c0604o0.AllowVideoCapture;
            e1Var.f3699a = c0604o0.UnitySendMessageGameObjectName;
            WebView webView = new WebView(this.f9103h.f9181a);
            this.f9103h.f9184d.put(Integer.valueOf(this.f9096a), webView);
            if (!c0604o0.HardwareAcceleration) {
                webView.setLayerType(1, null);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 83;
            float width = this.f9103h.f9182b.getWidth();
            float height = this.f9103h.f9182b.getHeight();
            layoutParams.leftMargin = (int) (this.f9098c * width);
            layoutParams.bottomMargin = (int) (this.f9099d * height);
            layoutParams.width = (int) (this.f9100e * width);
            layoutParams.height = (int) (this.f9101f * height);
            this.f9103h.f9182b.addView(webView, layoutParams);
            this.f9103h.M(this.f9096a, "@open(): DeferredDisplay: " + c0604o0.DeferredDisplay);
            if (c0604o0.DeferredDisplay) {
                e1Var.f3701c = true;
                e1Var.f3702d = true;
                webView.setVisibility(8);
            } else {
                this.f9103h.f9182b.setVisibility(0);
                webView.setVisibility(0);
                webView.requestFocus();
            }
            CookieManager.getInstance().setAcceptCookie(c0604o0.UseCookie);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, c0604o0.UseCookie);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setSupportZoom(c0604o0.Scaling);
            webView.getSettings().setBuiltInZoomControls(c0604o0.Scaling);
            webView.getSettings().setTextZoom(100);
            webView.getSettings().setDisplayZoomControls(false);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setMediaPlaybackRequiresUserGesture(!c0604o0.AutoPlayMedia);
            String nameInJavaScript = WebViewManager.getNameInJavaScript();
            if (nameInJavaScript != null && nameInJavaScript.length() > 0) {
                webView.addJavascriptInterface(new X(this.f9103h, this.f9096a), nameInJavaScript);
            }
            webView.setBackgroundColor(0);
            webView.getSettings().setMixedContentMode(0);
            if (N0.c.a("FORCE_DARK")) {
                N0.a.b(webView.getSettings(), 0);
            }
            webView.setWebViewClient(new T(this.f9103h, this.f9096a));
            S s5 = new S(this.f9103h, this.f9096a);
            e1Var.f3713x = s5;
            webView.setWebChromeClient(s5);
            webView.loadUrl(this.f9102g);
            webView.onResume();
            webView.resumeTimers();
        } catch (Throwable th) {
            this.f9103h.E(this.f9096a, "@_open()", th);
        }
        e1Var.f3700b = false;
    }
}
