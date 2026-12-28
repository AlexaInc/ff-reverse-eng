package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class T0 extends android.webkit.WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final int f12148a;

    public T0(int i9) {
        this.f12148a = i9;
    }

    public abstract a.e1 a();

    public abstract void b(int i9, a.Z0 z02);

    public abstract void c(int i9, a.b1 b1Var);

    public abstract void d(a.C0745c c0745c);

    public abstract void e(a.e1 e1Var);

    public abstract void f(java.lang.String str);

    public abstract void g(java.lang.String str, java.lang.Throwable th);

    public abstract android.app.Activity h();

    public abstract void i(java.lang.String str);

    public abstract void j(java.lang.String str, java.lang.Throwable th);

    public abstract android.widget.FrameLayout k();

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(android.webkit.WebView webView, java.lang.String str) {
        i("@onLoadResource(): " + str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView webView, java.lang.String str) {
        i("@onPageFinished(): " + str);
        a.e1 a9 = a();
        if (a9 != null) {
            a9.f6503f = false;
            a9.f6505h = str;
            e(a9);
        }
        try {
            webView.setBackgroundColor(0);
            if (a9 != null && a9.f6500c) {
                a9.f6501d = false;
                if (!a9.f6502e) {
                    i("@onPageFinished(): showing " + str);
                    k().setVisibility(0);
                    webView.setVisibility(0);
                    webView.requestFocus();
                }
            }
            android.webkit.CookieManager.getInstance().flush();
        } catch (java.lang.Throwable th) {
            g("@onPageFinished()", th);
        }
        if (a9 != null) {
            while (!a9.f6506i.isEmpty()) {
                d((a.C0745c) a9.f6506i.removeFirst());
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(android.webkit.WebView webView, java.lang.String str, android.graphics.Bitmap bitmap) {
        i("@onPageStarted(): " + str);
        a.e1 a9 = a();
        if (a9 != null) {
            a9.f6503f = true;
            a9.f6505h = str;
            e(a9);
        }
        try {
            webView.setBackgroundColor(0);
        } catch (java.lang.Throwable th) {
            g("@onPageStarted()", th);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, int i9, java.lang.String str, java.lang.String str2) {
        i("@onReceivedError(): " + str2 + ": " + i9 + ": " + str);
        a.e1 a9 = a();
        if (a9 != null) {
            a9.f6503f = false;
            a9.f6505h = str2;
            e(a9);
            if (str == null) {
                str = "";
            }
            b(this.f12148a, new a.Z0(this.f12148a, i9, str, str2, true));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse) {
        a.e1 a9;
        if (webResourceRequest != null) {
            f("@onReceivedHttpError(): " + webResourceRequest.getUrl().toString());
        }
        if (webResourceResponse != null) {
            f("@onReceivedHttpError(): " + webResourceResponse.getStatusCode() + ": " + webResourceResponse.getReasonPhrase());
        }
        if (webResourceRequest == null || webResourceResponse == null) {
            return;
        }
        java.lang.String uri = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : "";
        int statusCode = webResourceResponse.getStatusCode();
        java.lang.String reasonPhrase = webResourceResponse.getReasonPhrase() != null ? webResourceResponse.getReasonPhrase() : "";
        boolean isForMainFrame = webResourceRequest.isForMainFrame();
        if (isForMainFrame && (a9 = a()) != null) {
            a9.f6503f = false;
            a9.f6505h = uri;
            e(a9);
        }
        c(this.f12148a, new a.b1(this.f12148a, statusCode, reasonPhrase, uri, isForMainFrame));
    }

    @Override // android.webkit.WebViewClient
    public final android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return null;
        }
        i("@shouldInterceptRequest(request): " + webResourceRequest.getUrl().toString());
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            i("@shouldOverrideUrlLoading(request): request is null");
            return false;
        }
        i("@shouldOverrideUrlLoading(request): " + webResourceRequest.getUrl().toString());
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, java.lang.String str) {
        i("@shouldInterceptRequest(url): " + str);
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, java.lang.String str) {
        i("@shouldOverrideUrlLoading(url): " + str);
        if (str.startsWith("intent://")) {
            try {
                android.content.Intent parseUri = android.content.Intent.parseUri(str, 1);
                parseUri.addCategory("android.intent.category.BROWSABLE");
                parseUri.setComponent(null);
                parseUri.setSelector(null);
                java.util.List<android.content.pm.ResolveInfo> queryIntentActivities = h().getPackageManager().queryIntentActivities(parseUri, 0);
                if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
                    h().startActivityIfNeeded(parseUri, 546);
                }
                return true;
            } catch (java.lang.Throwable th) {
                j("@shouldOverrideUrlLoading(): ".concat(str), th);
            }
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            try {
                android.content.Intent intent = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(str));
                intent.setFlags(805306368);
                h().startActivity(intent);
            } catch (java.lang.Throwable th2) {
                j("@shouldOverrideUrlLoading(): ".concat(str), th2);
            }
            return true;
        }
        try {
            webView.loadUrl(str);
        } catch (java.lang.Throwable th3) {
            j("@shouldOverrideUrlLoading(): loadUrl: ".concat(str), th3);
        }
        a.e1 a9 = a();
        if (a9 != null) {
            a9.f6505h = str;
        }
        e(a9);
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceError webResourceError) {
        int errorCode;
        java.lang.CharSequence description;
        int i9;
        java.lang.CharSequence description2;
        java.lang.CharSequence description3;
        int errorCode2;
        a.e1 a9;
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            i("@onReceivedError(): " + webResourceRequest.getUrl().toString());
        }
        if (webResourceRequest != null) {
            java.lang.String str = "";
            java.lang.String uri = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : "";
            boolean isForMainFrame = webResourceRequest.isForMainFrame();
            if (isForMainFrame && (a9 = a()) != null) {
                a9.f6503f = false;
                a9.f6505h = uri;
                e(a9);
            }
            if (i10 < 23 || webResourceError == null) {
                i9 = -1;
            } else {
                errorCode2 = webResourceError.getErrorCode();
                i9 = errorCode2;
            }
            if (i10 >= 23 && webResourceError != null) {
                description2 = webResourceError.getDescription();
                if (description2 != null) {
                    description3 = webResourceError.getDescription();
                    str = description3.toString();
                }
            }
            b(this.f12148a, new a.Z0(this.f12148a, i9, str, uri, isForMainFrame));
        }
        if (i10 < 23 || webResourceError == null) {
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("@onReceivedError(): ");
        errorCode = webResourceError.getErrorCode();
        sb.append(errorCode);
        sb.append(": ");
        description = webResourceError.getDescription();
        sb.append((java.lang.Object) description);
        i(sb.toString());
    }
}
