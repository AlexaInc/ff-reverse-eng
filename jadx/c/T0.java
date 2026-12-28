package c;

import a.C0430c;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class T0 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final int f9156a;

    public T0(int i5) {
        this.f9156a = i5;
    }

    public abstract a.e1 a();

    public abstract void b(int i5, a.Z0 z02);

    public abstract void c(int i5, a.b1 b1Var);

    public abstract void d(C0430c c0430c);

    public abstract void e(a.e1 e1Var);

    public abstract void f(String str);

    public abstract void g(String str, Throwable th);

    public abstract Activity h();

    public abstract void i(String str);

    public abstract void j(String str, Throwable th);

    public abstract FrameLayout k();

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        i("@onLoadResource(): " + str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        i("@onPageFinished(): " + str);
        a.e1 a5 = a();
        if (a5 != null) {
            a5.f3704f = false;
            a5.f3706h = str;
            e(a5);
        }
        try {
            webView.setBackgroundColor(0);
            if (a5 != null && a5.f3701c) {
                a5.f3702d = false;
                if (!a5.f3703e) {
                    i("@onPageFinished(): showing " + str);
                    k().setVisibility(0);
                    webView.setVisibility(0);
                    webView.requestFocus();
                }
            }
            CookieManager.getInstance().flush();
        } catch (Throwable th) {
            g("@onPageFinished()", th);
        }
        if (a5 != null) {
            while (!a5.f3707i.isEmpty()) {
                d((C0430c) a5.f3707i.removeFirst());
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        i("@onPageStarted(): " + str);
        a.e1 a5 = a();
        if (a5 != null) {
            a5.f3704f = true;
            a5.f3706h = str;
            e(a5);
        }
        try {
            webView.setBackgroundColor(0);
        } catch (Throwable th) {
            g("@onPageStarted()", th);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i5, String str, String str2) {
        i("@onReceivedError(): " + str2 + ": " + i5 + ": " + str);
        a.e1 a5 = a();
        if (a5 != null) {
            a5.f3704f = false;
            a5.f3706h = str2;
            e(a5);
            if (str == null) {
                str = "";
            }
            b(this.f9156a, new a.Z0(this.f9156a, i5, str, str2, true));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        a.e1 a5;
        if (webResourceRequest != null) {
            f("@onReceivedHttpError(): " + webResourceRequest.getUrl().toString());
        }
        if (webResourceResponse != null) {
            f("@onReceivedHttpError(): " + webResourceResponse.getStatusCode() + ": " + webResourceResponse.getReasonPhrase());
        }
        if (webResourceRequest == null || webResourceResponse == null) {
            return;
        }
        String uri = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : "";
        int statusCode = webResourceResponse.getStatusCode();
        String reasonPhrase = webResourceResponse.getReasonPhrase() != null ? webResourceResponse.getReasonPhrase() : "";
        boolean isForMainFrame = webResourceRequest.isForMainFrame();
        if (isForMainFrame && (a5 = a()) != null) {
            a5.f3704f = false;
            a5.f3706h = uri;
            e(a5);
        }
        c(this.f9156a, new a.b1(this.f9156a, statusCode, reasonPhrase, uri, isForMainFrame));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return null;
        }
        i("@shouldInterceptRequest(request): " + webResourceRequest.getUrl().toString());
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            i("@shouldOverrideUrlLoading(request): request is null");
            return false;
        }
        i("@shouldOverrideUrlLoading(request): " + webResourceRequest.getUrl().toString());
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        i("@shouldInterceptRequest(url): " + str);
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        i("@shouldOverrideUrlLoading(url): " + str);
        if (str.startsWith("intent://")) {
            try {
                Intent parseUri = Intent.parseUri(str, 1);
                parseUri.addCategory("android.intent.category.BROWSABLE");
                parseUri.setComponent(null);
                parseUri.setSelector(null);
                List<ResolveInfo> queryIntentActivities = h().getPackageManager().queryIntentActivities(parseUri, 0);
                if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
                    h().startActivityIfNeeded(parseUri, 546);
                }
                return true;
            } catch (Throwable th) {
                j("@shouldOverrideUrlLoading(): ".concat(str), th);
            }
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(805306368);
                h().startActivity(intent);
            } catch (Throwable th2) {
                j("@shouldOverrideUrlLoading(): ".concat(str), th2);
            }
            return true;
        }
        try {
            webView.loadUrl(str);
        } catch (Throwable th3) {
            j("@shouldOverrideUrlLoading(): loadUrl: ".concat(str), th3);
        }
        a.e1 a5 = a();
        if (a5 != null) {
            a5.f3706h = str;
        }
        e(a5);
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int errorCode;
        CharSequence description;
        int i5;
        CharSequence description2;
        CharSequence description3;
        int errorCode2;
        a.e1 a5;
        int i6 = Build.VERSION.SDK_INT;
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            i("@onReceivedError(): " + webResourceRequest.getUrl().toString());
        }
        if (webResourceRequest != null) {
            String str = "";
            String uri = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : "";
            boolean isForMainFrame = webResourceRequest.isForMainFrame();
            if (isForMainFrame && (a5 = a()) != null) {
                a5.f3704f = false;
                a5.f3706h = uri;
                e(a5);
            }
            if (i6 < 23 || webResourceError == null) {
                i5 = -1;
            } else {
                errorCode2 = webResourceError.getErrorCode();
                i5 = errorCode2;
            }
            if (i6 >= 23 && webResourceError != null) {
                description2 = webResourceError.getDescription();
                if (description2 != null) {
                    description3 = webResourceError.getDescription();
                    str = description3.toString();
                }
            }
            b(this.f9156a, new a.Z0(this.f9156a, i5, str, uri, isForMainFrame));
        }
        if (i6 < 23 || webResourceError == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("@onReceivedError(): ");
        errorCode = webResourceError.getErrorCode();
        sb.append(errorCode);
        sb.append(": ");
        description = webResourceError.getDescription();
        sb.append((Object) description);
        i(sb.toString());
    }
}
