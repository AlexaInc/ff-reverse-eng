package com.garena.unity.webview;

import N0.a;
import N0.c;
import a.C0430c;
import a.C0431e;
import a.X0;
import a.e1;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import android.view.PixelCopy;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import c.C0578b0;
import c.C0582d0;
import c.C0588g0;
import c.C0589h;
import c.C0593j;
import c.D0;
import c.O;
import c.PixelCopyOnPixelCopyFinishedListenerC0597l;
import c.Q;
import c.RunnableC0567E;
import c.RunnableC0569G;
import c.RunnableC0571I;
import c.RunnableC0601n;
import c.U;
import c.ViewOnApplyWindowInsetsListenerC0622y;
import c.ViewOnSystemUiVisibilityChangeListenerC0565C;
import c.ViewOnTouchListenerC0573K;
import c.ViewTreeObserverOnGlobalLayoutListenerC0563A;
import c.Y;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UnityWebViewActivity extends Activity {

    /* renamed from: X, reason: collision with root package name */
    public static boolean f12367X;

    /* renamed from: Y, reason: collision with root package name */
    public static int f12368Y;

    /* renamed from: w, reason: collision with root package name */
    public static boolean f12369w;

    /* renamed from: x, reason: collision with root package name */
    public static boolean f12370x;

    /* renamed from: y, reason: collision with root package name */
    public static boolean f12371y;

    /* renamed from: a, reason: collision with root package name */
    public Q f12372a = new Q(null);

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12373b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f12374c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public volatile HashMap f12375d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f12376e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final Gson f12377f = new Gson();

    /* renamed from: g, reason: collision with root package name */
    public Insets f12378g = null;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f12379h = false;

    /* renamed from: i, reason: collision with root package name */
    public volatile LinkedList f12380i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public boolean f12381j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ViewOnTouchListenerC0573K f12382k = new ViewOnTouchListenerC0573K(this);

    /* renamed from: l, reason: collision with root package name */
    public final O f12383l = new O(this);

    /* renamed from: v, reason: collision with root package name */
    public final C0589h f12384v = new C0589h(this);

    public static void A(UnityWebViewActivity unityWebViewActivity, int i5) {
        WebView webView;
        e1 a5 = unityWebViewActivity.a(i5);
        if (a5 != null) {
            a5.f3703e = true;
            if (a5.f3702d || (webView = (WebView) unityWebViewActivity.f12373b.get(Integer.valueOf(i5))) == null) {
                return;
            }
            try {
                webView.onPause();
                webView.pauseTimers();
            } catch (Throwable th) {
                unityWebViewActivity.l(i5, "@_hide()", th);
            }
            webView.setVisibility(8);
        }
    }

    public static Intent e(UnityWebViewActivity unityWebViewActivity, int i5, String str, int i6) {
        WebView webView = (WebView) unityWebViewActivity.f12373b.get(Integer.valueOf(i5));
        if (webView == null) {
            return unityWebViewActivity.c(i5, "OnCaptureScreenshotFailure", "WebView is unavailable");
        }
        if (!unityWebViewActivity.f12376e.add(Integer.valueOf(i5))) {
            return unityWebViewActivity.c(i5, "OnCaptureScreenshotFailure", "Screenshot capture is already in progress");
        }
        if (i6 != 0) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    unityWebViewActivity.x(i5, str, webView);
                    return null;
                }
            } catch (Throwable th) {
                Intent c5 = unityWebViewActivity.c(i5, "OnCaptureScreenshotFailure", th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                if (unityWebViewActivity.f12376e.remove(Integer.valueOf(i5))) {
                    return c5;
                }
                return null;
            }
        }
        Intent b5 = unityWebViewActivity.b(i5, str, webView);
        if (unityWebViewActivity.f12376e.remove(Integer.valueOf(i5))) {
            return b5;
        }
        return null;
    }

    public static void p(UnityWebViewActivity unityWebViewActivity, int i5) {
        WebView webView;
        e1 a5 = unityWebViewActivity.a(i5);
        if (a5 != null) {
            a5.f3703e = false;
            if (a5.f3702d || (webView = (WebView) unityWebViewActivity.f12373b.get(Integer.valueOf(i5))) == null) {
                return;
            }
            try {
                webView.onResume();
                webView.resumeTimers();
            } catch (Throwable th) {
                unityWebViewActivity.l(i5, "@_show()", th);
            }
            webView.setVisibility(0);
            webView.requestFocus();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:3:0x000c, B:5:0x0012, B:8:0x0028, B:10:0x0030, B:12:0x0041, B:14:0x0054, B:19:0x0067, B:21:0x006b, B:23:0x0077, B:25:0x008a, B:27:0x009a, B:29:0x00a2, B:31:0x005c, B:34:0x0033, B:36:0x003b), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:3:0x000c, B:5:0x0012, B:8:0x0028, B:10:0x0030, B:12:0x0041, B:14:0x0054, B:19:0x0067, B:21:0x006b, B:23:0x0077, B:25:0x008a, B:27:0x009a, B:29:0x00a2, B:31:0x005c, B:34:0x0033, B:36:0x003b), top: B:2:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void q(com.garena.unity.webview.UnityWebViewActivity r8, int r9, java.lang.String r10, java.lang.String r11, int r12) {
        /*
            java.lang.String r0 = "UWVActivity"
            r8.getClass()
            java.lang.String r1 = "requestPermissionOnUiThread: pending requestCode="
            java.lang.String r2 = "requestPermissionOnUiThread: not allowed for webViewId="
            java.lang.String r3 = "requestPermissionOnUiThread: missing status for webViewId="
            r4 = 0
            a.e1 r5 = r8.a(r9)     // Catch: java.lang.Throwable -> L25
            if (r5 != 0) goto L28
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r11.<init>(r3)     // Catch: java.lang.Throwable -> L25
            r11.append(r9)     // Catch: java.lang.Throwable -> L25
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L25
            android.util.Log.w(r0, r11)     // Catch: java.lang.Throwable -> L25
            r8.m(r9, r10, r4)     // Catch: java.lang.Throwable -> L25
            return
        L25:
            r11 = move-exception
            goto Laf
        L28:
            java.lang.String r3 = "android.permission.READ_CALENDAR"
            boolean r3 = r3.equals(r11)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L33
            boolean r3 = r5.f3711v     // Catch: java.lang.Throwable -> L25
            goto L3f
        L33:
            java.lang.String r3 = "android.permission.WRITE_CALENDAR"
            boolean r3 = r3.equals(r11)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L3e
            boolean r3 = r5.f3712w     // Catch: java.lang.Throwable -> L25
            goto L3f
        L3e:
            r3 = 0
        L3f:
            if (r3 != 0) goto L54
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r11.<init>(r2)     // Catch: java.lang.Throwable -> L25
            r11.append(r9)     // Catch: java.lang.Throwable -> L25
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L25
            android.util.Log.w(r0, r11)     // Catch: java.lang.Throwable -> L25
            r8.m(r9, r10, r4)     // Catch: java.lang.Throwable -> L25
            return
        L54:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L25
            r3 = 23
            r5 = 1
            if (r2 >= r3) goto L5c
            goto L62
        L5c:
            int r6 = S2.a.a(r8, r11)     // Catch: java.lang.Throwable -> L25
            if (r6 != 0) goto L64
        L62:
            r6 = 1
            goto L65
        L64:
            r6 = 0
        L65:
            if (r6 == 0) goto L6b
            r8.m(r9, r10, r5)     // Catch: java.lang.Throwable -> L25
            return
        L6b:
            java.util.HashMap r6 = r8.f12374c     // Catch: java.lang.Throwable -> L25
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L25
            boolean r6 = r6.containsKey(r7)     // Catch: java.lang.Throwable -> L25
            if (r6 == 0) goto L8a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r11.<init>(r1)     // Catch: java.lang.Throwable -> L25
            r11.append(r12)     // Catch: java.lang.Throwable -> L25
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L25
            android.util.Log.w(r0, r11)     // Catch: java.lang.Throwable -> L25
            r8.m(r9, r10, r4)     // Catch: java.lang.Throwable -> L25
            return
        L8a:
            java.util.HashMap r1 = r8.f12374c     // Catch: java.lang.Throwable -> L25
            java.lang.Integer r6 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L25
            c.W r7 = new c.W     // Catch: java.lang.Throwable -> L25
            r7.<init>(r9, r10, r11)     // Catch: java.lang.Throwable -> L25
            r1.put(r6, r7)     // Catch: java.lang.Throwable -> L25
            if (r2 < r3) goto La2
            java.lang.String[] r11 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L25
            c.B0.a(r8, r11, r12)     // Catch: java.lang.Throwable -> L25
            return
        La2:
            java.util.HashMap r11 = r8.f12374c     // Catch: java.lang.Throwable -> L25
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L25
            r11.remove(r1)     // Catch: java.lang.Throwable -> L25
            r8.m(r9, r10, r5)     // Catch: java.lang.Throwable -> L25
            return
        Laf:
            java.lang.String r1 = "requestPermissionOnUiThread"
            android.util.Log.e(r0, r1, r11)
            java.util.HashMap r11 = r8.f12374c
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r11.remove(r12)
            r8.m(r9, r10, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.unity.webview.UnityWebViewActivity.q(com.garena.unity.webview.UnityWebViewActivity, int, java.lang.String, java.lang.String, int):void");
    }

    public static void r(UnityWebViewActivity unityWebViewActivity, X0 x02, Bundle bundle) {
        Q q5 = new Q(bundle);
        unityWebViewActivity.f12372a = q5;
        if (q5.f9151d) {
            unityWebViewActivity.B();
        }
        e1 e1Var = new e1();
        e1Var.f3706h = x02.f3681b;
        e1Var.f3714y = x02.f3682c;
        e1Var.f3696X = x02.f3683d;
        e1Var.f3697Y = x02.f3684e;
        e1Var.f3698Z = x02.f3685f;
        try {
            WebView.setWebContentsDebuggingEnabled(f12367X);
            e1Var.f3708j = x02.f3689j;
            e1Var.f3709k = x02.f3692v;
            e1Var.f3710l = x02.f3693w;
            e1Var.f3711v = x02.f3694x;
            e1Var.f3712w = x02.f3695y;
            e1Var.f3699a = x02.f3678X;
            WebView webView = new WebView(unityWebViewActivity);
            unityWebViewActivity.f12373b.put(Integer.valueOf(x02.f3680a), webView);
            if (!x02.f3691l) {
                webView.setLayerType(1, null);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 83;
            FrameLayout frameLayout = (FrameLayout) unityWebViewActivity.getWindow().getDecorView().getRootView();
            if (unityWebViewActivity.f12372a.f9151d) {
                a(frameLayout);
            }
            unityWebViewActivity.n(e1Var, layoutParams);
            frameLayout.addView(webView, layoutParams);
            if (x02.f3688i) {
                e1Var.f3701c = true;
                e1Var.f3702d = true;
                webView.setVisibility(8);
            } else {
                frameLayout.setVisibility(0);
                webView.setVisibility(0);
                webView.requestFocus();
            }
            CookieManager.getInstance().setAcceptCookie(x02.f3687h);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, x02.f3687h);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setSupportZoom(x02.f3686g);
            webView.getSettings().setBuiltInZoomControls(x02.f3686g);
            webView.getSettings().setTextZoom(100);
            webView.getSettings().setDisplayZoomControls(false);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setMediaPlaybackRequiresUserGesture(true ^ x02.f3690k);
            String str = x02.f3679Y;
            if (str != null && str.length() > 0) {
                webView.addJavascriptInterface(new C0588g0(unityWebViewActivity, x02.f3680a), x02.f3679Y);
            }
            webView.setBackgroundColor(0);
            webView.getSettings().setMixedContentMode(0);
            if (c.a("FORCE_DARK")) {
                a.b(webView.getSettings(), 0);
            }
            webView.setWebViewClient(new C0582d0(unityWebViewActivity, x02.f3680a));
            C0578b0 c0578b0 = new C0578b0(unityWebViewActivity, x02.f3680a);
            e1Var.f3713x = c0578b0;
            webView.setWebChromeClient(c0578b0);
            webView.loadUrl(x02.f3681b);
            webView.onResume();
            webView.resumeTimers();
        } catch (Throwable unused) {
        }
        unityWebViewActivity.i(x02.f3680a, e1Var);
    }

    public static void s(String str, Intent intent) {
        if (f12371y) {
            if (intent == null) {
                Log.i("UWVActivity", str.concat(": intent is null"));
                return;
            }
            Log.i("UWVActivity", str + ": action " + intent.getAction());
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str2 : extras.keySet()) {
                    Log.i("UWVActivity", String.format("%s: %s %s", str, str2, extras.get(str2)));
                }
            }
        }
    }

    public static boolean u(UnityWebViewActivity unityWebViewActivity, int i5, String str) {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("RequestPermission")) {
                    unityWebViewActivity.y(i5, jSONObject.optString("PromiseId", ""), jSONObject.optString("RequestPermission", ""));
                    return true;
                }
            } catch (Throwable th) {
                Log.w("UWVActivity", "tryHandlePermissionMessage", th);
            }
        }
        return false;
    }

    public static String v(String str) {
        if (str == null) {
            return "''";
        }
        return "'" + str.replace("\\", "\\\\").replace("'", "\\'").replace("\n", "\\n").replace("\r", "\\r") + "'";
    }

    public final void B() {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        try {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().clearFlags(2);
            getWindow().setDimAmount(0.0f);
            getWindow().setFormat(-3);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
                attributes.format = -3;
                getWindow().setAttributes(attributes);
            }
            a(getWindow().getDecorView());
            a(findViewById(R.id.content));
        } catch (Throwable unused) {
        }
    }

    public final void C() {
        for (Integer num : this.f12373b.keySet()) {
            e1 a5 = a(num.intValue());
            if (a5 != null) {
                WebView webView = (WebView) this.f12373b.get(num);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView.getLayoutParams();
                n(a5, layoutParams);
                webView.setLayoutParams(layoutParams);
            }
        }
    }

    public final synchronized e1 a(int i5) {
        e1 e1Var;
        synchronized (this.f12375d) {
            e1Var = (e1) this.f12375d.get(Integer.valueOf(i5));
        }
        return e1Var;
    }

    public final Intent b(int i5, String str, WebView webView) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            FrameLayout frameLayout = (FrameLayout) webView.getParent();
            bitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
            try {
                frameLayout.draw(new Canvas(bitmap));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView.getLayoutParams();
                int i6 = layoutParams.leftMargin;
                int height = frameLayout.getHeight();
                int i7 = layoutParams.height;
                bitmap2 = Bitmap.createBitmap(bitmap, i6, (height - i7) - layoutParams.bottomMargin, layoutParams.width, i7);
                Intent c5 = c(i5, "OnCaptureScreenshotSuccess", g(str, bitmap2));
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return c5;
            } catch (Throwable th) {
                th = th;
                try {
                    Intent c6 = c(i5, "OnCaptureScreenshotFailure", th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    return c6;
                } catch (Throwable th2) {
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = null;
        }
    }

    public final Intent c(int i5, String str, String str2) {
        Intent f5 = f("send_to_unity");
        f5.putExtra("web_view_id", i5);
        f5.putExtra("unity_method", str);
        f5.putExtra("unity_method_parameters", str2);
        return f5;
    }

    public final Intent d(C0430c c0430c) {
        WebView webView = (WebView) this.f12373b.get(Integer.valueOf(c0430c.webViewId));
        k(c0430c.webViewId, "@runJavaScript(): execute " + c0430c.callback + ": " + c0430c.webViewId);
        if (webView == null) {
            int i5 = c0430c.webViewId;
            String str = "WebView is null: " + c0430c.webViewId;
            String str2 = c0430c.callback;
            String str3 = c0430c.id;
            Gson gson = this.f12377f;
            C0431e c0431e = new C0431e();
            c0431e.error = str;
            c0431e.callback = str2;
            c0431e.id = str3;
            return c(i5, "OnJavaScriptResult", gson.toJson(c0431e));
        }
        try {
            k(c0430c.webViewId, "?evaluateJavascript()");
            webView.evaluateJavascript(c0430c.code, new C0593j(this, c0430c));
            k(c0430c.webViewId, "!evaluateJavascript()");
            return null;
        } catch (Throwable th) {
            int i6 = c0430c.webViewId;
            e1 a5 = a(i6);
            if (a5 != null && a5.f3708j) {
                l(i6, "@evaluateJavascript()", th);
            }
            int i7 = c0430c.webViewId;
            String message = th.getMessage();
            String str4 = c0430c.callback;
            String str5 = c0430c.id;
            Gson gson2 = this.f12377f;
            C0431e c0431e2 = new C0431e();
            c0431e2.error = message;
            c0431e2.callback = str4;
            c0431e2.id = str5;
            return c(i7, "OnJavaScriptResult", gson2.toJson(c0431e2));
        }
    }

    public final Intent f(String str) {
        Intent intent = new Intent();
        intent.setPackage(getPackageName());
        intent.setAction(str);
        return intent;
    }

    public final String g(String str, Bitmap bitmap) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        File externalFilesDir = getExternalFilesDir(null);
        if (externalFilesDir == null) {
            throw new IllegalStateException("External files directory is unavailable");
        }
        File file = new File(externalFilesDir, str + ".jpg");
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                throw new IllegalStateException("Failed to encode screenshot JPEG");
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return file.getAbsolutePath();
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 == null) {
                throw th;
            }
            fileOutputStream2.close();
            throw th;
        }
    }

    public final void h() {
        for (WebView webView : this.f12373b.values()) {
            if (webView != null) {
                try {
                    ((FrameLayout) webView.getParent()).removeView(webView);
                    webView.destroy();
                } catch (Throwable unused) {
                }
            }
        }
        this.f12373b.clear();
        this.f12375d.clear();
    }

    public final synchronized void i(int i5, e1 e1Var) {
        synchronized (this.f12375d) {
            this.f12375d.put(Integer.valueOf(i5), e1Var);
            Intent f5 = f("update_status");
            f5.putExtra("web_view_id", i5);
            f5.putExtra("web_view_status", e1Var);
            o(f5);
        }
    }

    public final void j(int i5, Intent intent) {
        if (!this.f12376e.remove(Integer.valueOf(i5)) || isFinishing() || isDestroyed()) {
            return;
        }
        o(intent);
    }

    public final void k(int i5, String str) {
        e1 a5 = a(i5);
        if (a5 != null && a5.f3708j) {
            o(c(i5, "OnWebViewMessage_Android", str));
        }
    }

    public final void l(int i5, String str, Throwable th) {
        o(c(i5, "OnWebViewMessage_Android", str + ": " + th.getClass().getName() + ": " + th.getMessage()));
    }

    public final void m(int i5, String str, boolean z5) {
        if (str == null || str.length() <= 0) {
            Log.w("UWVActivity", "returnPermissionToJavaScript: missing promiseId for webViewId=" + i5);
            return;
        }
        try {
            RunnableC0571I runnableC0571I = new RunnableC0571I(this, i5, str, z5);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnableC0571I.run();
            } else {
                runOnUiThread(runnableC0571I);
            }
        } catch (Throwable th) {
            Log.e("UWVActivity", "returnPermissionToJavaScript: schedule", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a5, code lost:
    
        if (r2 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(a.e1 r7, android.widget.FrameLayout.LayoutParams r8) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.unity.webview.UnityWebViewActivity.n(a.e1, android.widget.FrameLayout$LayoutParams):void");
    }

    public final void o(Intent intent) {
        if (intent != null) {
            intent.putExtra("activity_pid", Process.myPid());
            s("send to UnityPlayerActivity", intent);
            sendBroadcast(intent);
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        if (i5 != 8226) {
            return;
        }
        D0.a(i6, intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        WindowInsetsController insetsController;
        int systemBars;
        WindowInsetsController insetsController2;
        super.onAttachedToWindow();
        try {
            getWindow().setFlags(1024, 1024);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 < 30) {
                f12368Y = 5894;
                View decorView = getWindow().getDecorView();
                getWindow().getDecorView().setSystemUiVisibility(f12368Y);
                decorView.setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC0565C(this));
            } else if (i5 >= 30) {
                getWindow().setDecorFitsSystemWindows(false);
                insetsController = getWindow().getInsetsController();
                systemBars = WindowInsets.Type.systemBars();
                insetsController.hide(systemBars);
                insetsController2 = getWindow().getInsetsController();
                insetsController2.setSystemBarsBehavior(2);
            }
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().getDecorView().getRootView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0622y(this));
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        D0 d02;
        boolean z5 = false;
        if (this.f12375d != null && this.f12375d.size() > 0) {
            for (e1 e1Var : this.f12375d.values()) {
                if (e1Var != null && (d02 = e1Var.f3713x) != null) {
                    z5 |= d02.f9080b;
                }
            }
        }
        if (z5) {
            return;
        }
        o(f("back_pressed"));
        w();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (f12371y) {
            int i5 = configuration.orientation;
            String str = i5 == 1 ? "portrait" : "";
            if (i5 == 2) {
                str = "landscape";
            }
            Log.i("UWVActivity", "onConfigurationChanged: orientation: ".concat(str));
            Log.i("UWVActivity", "onConfigurationChanged: screen: " + configuration.screenWidthDp + " * " + configuration.screenHeightDp);
        }
        FrameLayout frameLayout = (FrameLayout) getWindow().getDecorView().getRootView();
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0563A(this, frameLayout));
        frameLayout.invalidate();
        Intent f5 = f("on_configuration_changed");
        f5.putExtra("configuration", configuration);
        o(f5);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String processName;
        Bundle bundleExtra;
        Bundle bundleExtra2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        boolean z5 = false;
        if ((intent == null || (bundleExtra2 = intent.getBundleExtra("web_view_flags")) == null) ? false : bundleExtra2.getBoolean("enforce_transparent_background_26", false)) {
            B();
        }
        ((FrameLayout) getWindow().getDecorView().getRootView()).setOnTouchListener(this.f12382k);
        f12369w = false;
        if (f12371y) {
            Log.i("UWVActivity", "onCreate");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                processName = Application.getProcessName();
                WebView.setDataDirectorySuffix(processName);
            } catch (IllegalStateException unused) {
            }
        }
        setContentView(getApplicationContext().getResources().getIdentifier("activity_unity_web_view", "layout", getApplicationContext().getPackageName()));
        Intent intent2 = getIntent();
        if (intent2 != null && (bundleExtra = intent2.getBundleExtra("web_view_flags")) != null) {
            z5 = bundleExtra.getBoolean("enforce_transparent_background_26", false);
        }
        if (z5) {
            B();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ping_resp");
        intentFilter.addAction("test");
        intentFilter.addAction("clear_all");
        intentFilter.addAction("open");
        intentFilter.addAction("close");
        intentFilter.addAction("close_all");
        intentFilter.addAction("reload");
        intentFilter.addAction("redirect_to");
        intentFilter.addAction("show");
        intentFilter.addAction("hide");
        intentFilter.addAction("run_javascript");
        intentFilter.addAction("can_go_backward");
        intentFilter.addAction("can_go_forward");
        intentFilter.addAction("go_backward");
        intentFilter.addAction("go_forward");
        intentFilter.addAction("capture_screenshot");
        intentFilter.addAction("get_ua");
        intentFilter.addAction("set_ua");
        intentFilter.addAction("fetch_webview_url");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.f12383l, intentFilter, 4);
        } else {
            registerReceiver(this.f12383l, intentFilter);
        }
        Intent intent3 = getIntent();
        z(intent3);
        s("onCreate", intent3);
        getWindow().getDecorView().getRootView().post(new RunnableC0601n(this));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f12376e.clear();
        if (f12371y) {
            Log.i("UWVActivity", "onDestroy");
        }
        unregisterReceiver(this.f12383l);
        h();
        if (f12370x) {
            return;
        }
        Intent f5 = f("close_all");
        f5.putExtra("force", !f12369w);
        o(f5);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        s("onNewIntent", intent);
        z(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (f12371y) {
            Log.i("UWVActivity", "onPause");
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        D0 d02;
        super.onRequestPermissionsResult(i5, strArr, iArr);
        Q q5 = this.f12372a;
        if (q5 == null || q5.f9152e) {
            try {
                if (t(i5, strArr, iArr)) {
                    Log.i("UWVActivity", "onRequestPermissionsResult: handled by permission request flow, requestCode=" + i5);
                }
            } catch (Throwable th) {
                Log.e("UWVActivity", "onRequestPermissionsResult: handlePermissionResult", th);
            }
        } else {
            Log.i("UWVActivity", "onRequestPermissionsResult: skip handlePermissionResult because permission request processing is disabled");
        }
        if (i5 != 8227) {
            return;
        }
        synchronized (this.f12375d) {
            try {
                for (e1 e1Var : this.f12375d.values()) {
                    if (e1Var != null && (d02 = e1Var.f3713x) != null) {
                        d02.d(strArr, iArr);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        overridePendingTransition(0, 0);
        if (f12371y) {
            Log.i("UWVActivity", "onResume");
        }
        C();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        overridePendingTransition(0, 0);
        if (f12371y) {
            Log.i("UWVActivity", "onStart");
        }
        C();
        for (Map.Entry entry : this.f12373b.entrySet()) {
            WebView webView = (WebView) entry.getValue();
            e1 a5 = a(((Integer) entry.getKey()).intValue());
            if (webView != null && a5 != null && !a5.f3703e) {
                try {
                    webView.onResume();
                    webView.resumeTimers();
                } catch (Throwable th) {
                    l(((Integer) entry.getKey()).intValue(), "@onUnityWebViewActivityStart(): " + entry.getKey(), th);
                }
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0567E(this), 1000L);
        this.f12381j = false;
        o(f("ping_req"));
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (f12371y) {
            Log.i("UWVActivity", "onStop");
        }
        for (Map.Entry entry : this.f12373b.entrySet()) {
            WebView webView = (WebView) entry.getValue();
            e1 a5 = a(((Integer) entry.getKey()).intValue());
            if (webView != null && a5 != null && !a5.f3703e) {
                try {
                    webView.onPause();
                    webView.pauseTimers();
                } catch (Throwable th) {
                    l(((Integer) entry.getKey()).intValue(), "@onUnityWebViewActivityStop(): " + entry.getKey(), th);
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z5) {
        WindowInsetsController insetsController;
        int systemBars;
        WindowInsetsController insetsController2;
        super.onWindowFocusChanged(z5);
        if (f12371y) {
            Log.i("UWVActivity", "onWindowFocusChanged: " + z5);
        }
        if (z5) {
            try {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 30) {
                    getWindow().getDecorView().setSystemUiVisibility(f12368Y);
                } else if (i5 >= 30) {
                    getWindow().setDecorFitsSystemWindows(false);
                    insetsController = getWindow().getInsetsController();
                    systemBars = WindowInsets.Type.systemBars();
                    insetsController.hide(systemBars);
                    insetsController2 = getWindow().getInsetsController();
                    insetsController2.setSystemBarsBehavior(2);
                }
            } catch (Throwable unused) {
            }
        }
        if (z5) {
            C();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0029, code lost:
    
        if (r8[r3] != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(int r6, java.lang.String[] r7, int[] r8) {
        /*
            r5 = this;
            java.util.HashMap r0 = r5.f12374c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r6 = r0.remove(r6)
            c.W r6 = (c.W) r6
            r0 = 0
            if (r6 != 0) goto L10
            return r0
        L10:
            r1 = 1
            java.lang.String r2 = r6.f9163c     // Catch: java.lang.Throwable -> L2d
            if (r7 == 0) goto L39
            if (r8 != 0) goto L18
            goto L39
        L18:
            r3 = 0
        L19:
            int r4 = r7.length     // Catch: java.lang.Throwable -> L2d
            if (r3 >= r4) goto L39
            int r4 = r8.length     // Catch: java.lang.Throwable -> L2d
            if (r3 >= r4) goto L39
            r4 = r7[r3]     // Catch: java.lang.Throwable -> L2d
            boolean r4 = r2.equals(r4)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2f
            r7 = r8[r3]     // Catch: java.lang.Throwable -> L2d
            if (r7 != 0) goto L39
            r0 = 1
            goto L39
        L2d:
            r7 = move-exception
            goto L32
        L2f:
            int r3 = r3 + 1
            goto L19
        L32:
            java.lang.String r8 = "UWVActivity"
            java.lang.String r2 = "handlePermissionResult"
            android.util.Log.e(r8, r2, r7)
        L39:
            int r7 = r6.f9161a
            java.lang.String r6 = r6.f9162b
            r5.m(r7, r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.unity.webview.UnityWebViewActivity.t(int, java.lang.String[], int[]):boolean");
    }

    public final void w() {
        if (f12371y) {
            Log.i("UWVActivity", "_finish()\n" + Log.getStackTraceString(new Throwable()));
        }
        f12369w = true;
        finish();
        overridePendingTransition(0, 0);
    }

    public final void x(int i5, String str, WebView webView) {
        int i6;
        String str2;
        WebView webView2;
        Throwable th;
        if (Build.VERSION.SDK_INT < 26) {
            j(i5, b(i5, str, webView));
            return;
        }
        if (webView.getWidth() <= 0 || webView.getHeight() <= 0) {
            k(i5, "@captureScreenshot(): PixelCopy has an invalid WebView size, falling back to View.draw");
            j(i5, b(i5, str, webView));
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
                i6 = i5;
                str2 = str;
                webView2 = webView;
                try {
                    PixelCopy.request(getWindow(), rect, createBitmap, new PixelCopyOnPixelCopyFinishedListenerC0597l(this, i6, str2, createBitmap, webView2), new Handler(Looper.getMainLooper()));
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    bitmap = createBitmap;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    e1 a5 = a(i6);
                    if (a5 != null && a5.f3708j) {
                        l(i6, "@captureScreenshot(): PixelCopy request failed, falling back to View.draw", th);
                    }
                    j(i6, b(i6, str2, webView2));
                }
            } catch (Throwable th3) {
                th = th3;
                i6 = i5;
                str2 = str;
                webView2 = webView;
            }
        } catch (Throwable th4) {
            i6 = i5;
            str2 = str;
            webView2 = webView;
            th = th4;
        }
    }

    public final void y(int i5, String str, String str2) {
        try {
            Y y5 = "ReadCalendar".equalsIgnoreCase(str2) ? new Y(8484, "android.permission.READ_CALENDAR") : "WriteCalendar".equalsIgnoreCase(str2) ? new Y(8485, "android.permission.WRITE_CALENDAR") : null;
            if (y5 != null) {
                runOnUiThread(new RunnableC0569G(this, i5, str, y5));
                return;
            }
            Log.w("UWVActivity", "requestPermissionFromJavaScript: unsupported permission=" + str2);
            m(i5, str, false);
        } catch (Throwable th) {
            Log.e("UWVActivity", "requestPermissionFromJavaScript", th);
            m(i5, str, false);
        }
    }

    public final synchronized void z(Intent intent) {
        U u5;
        if (intent != null) {
            try {
                if (intent.hasExtra("debug_log")) {
                    f12371y = intent.getBooleanExtra("debug_log", false);
                }
                if (intent.hasExtra("content_debugging")) {
                    f12367X = intent.getBooleanExtra("content_debugging", false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (intent != null) {
            synchronized (this.f12380i) {
                s("queued intent", intent);
                this.f12380i.addLast(intent);
            }
        }
        if (this.f12379h) {
            synchronized (this.f12380i) {
                while (!this.f12380i.isEmpty()) {
                    try {
                        Intent intent2 = (Intent) this.f12380i.pollFirst();
                        String action = intent2.getAction();
                        int intExtra = intent2.getIntExtra("activity_pid", 0);
                        if (intExtra != 0 && intExtra != Process.myPid()) {
                            f12370x = true;
                            if (f12371y) {
                                Log.i("UWVActivity", String.format("%d is suiciding, having peer %d", Integer.valueOf(Process.myPid()), Integer.valueOf(intExtra)));
                            }
                            finish();
                        }
                        if (action != null && (u5 = (U) this.f12384v.get(action)) != null) {
                            o(u5.a(intent2));
                        }
                    } finally {
                    }
                }
                if (this.f12373b.isEmpty()) {
                    w();
                }
            }
        }
    }

    public static void a(View view) {
        if (Build.VERSION.SDK_INT != 26 || view == null) {
            return;
        }
        try {
            view.setBackgroundColor(0);
            view.setBackground(new ColorDrawable(0));
        } catch (Throwable unused) {
        }
    }
}
