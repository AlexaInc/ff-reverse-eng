package com.beetalk.sdk;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.GarenaAuthActivity;
import com.beetalk.sdk.helper.C0713k;
import h2.AbstractC1529a;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GarenaAuthActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private WebView f10062a;

    /* renamed from: b, reason: collision with root package name */
    private C0693d.c f10063b;

    /* renamed from: c, reason: collision with root package name */
    private String f10064c;

    class a extends WebViewClient {
        a() {
        }

        public static /* synthetic */ Object a(a aVar, String str) {
            GarenaAuthActivity.this.i(str);
            return null;
        }

        public static /* synthetic */ Object b(a aVar) {
            GarenaAuthActivity.this.h(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue());
            return null;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i5, String str, String str2) {
            super.onReceivedError(webView, i5, str, str2);
            GarenaAuthActivity.this.j(C0693d.e.a(com.garena.pay.android.l.ACCESS_TOKEN_EXCHANGE_FAILED.b().intValue()));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.contains(A0.x()) && !str.contains(GarenaAuthActivity.this.f10064c)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            int indexOf = str.indexOf("code=");
            if (indexOf != -1) {
                final String substring = str.substring(indexOf + 5);
                C0713k.i("web code 1%s %s", str, substring);
                c1.i.f(new Callable() { // from class: com.beetalk.sdk.c0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return GarenaAuthActivity.a.a(GarenaAuthActivity.a.this, substring);
                    }
                });
            } else {
                int indexOf2 = str.indexOf("error=");
                if (indexOf2 == -1) {
                    c1.i.f(new Callable() { // from class: com.beetalk.sdk.d0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return GarenaAuthActivity.a.b(GarenaAuthActivity.a.this);
                        }
                    });
                } else if (str.substring(indexOf2 + 6).equals("access_denied")) {
                    GarenaAuthActivity.this.g();
                }
            }
            return true;
        }
    }

    class b implements DownloadListener {
        b() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j5) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.setData(Uri.parse(str));
            GarenaAuthActivity.this.startActivity(intent);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0693d.e f10067a;

        c(C0693d.e eVar) {
            this.f10067a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            GarenaAuthActivity.this.j(this.f10067a);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0693d.e f10069a;

        d(C0693d.e eVar) {
            this.f10069a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            GarenaAuthActivity.this.j(this.f10069a);
        }
    }

    public static /* synthetic */ Void a(GarenaAuthActivity garenaAuthActivity, Boolean bool) {
        garenaAuthActivity.getClass();
        if (bool.booleanValue()) {
            return null;
        }
        garenaAuthActivity.finish();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i5) {
        C0713k.i("onAuthFailed-failed", new Object[0]);
        this.f10062a.post(new d(C0693d.e.a(i5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str) {
        C0713k.i("onAuthSuccess-user code %s", str);
        this.f10062a.post(new c(k(str, this.f10063b)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(C0693d.e eVar) {
        if (eVar != null && eVar.f10203b != null) {
            C0755s Z4 = C0755s.Z(this.f10063b.f(), C0755s.w());
            if (Z4 != null) {
                Z4.t().l(eVar.f10203b);
            }
        }
        Intent intent = new Intent();
        intent.putExtra("garena_auth_result", eVar);
        setResult(C0693d.e.h(eVar.f10202a) ? 0 : -1, intent);
        finish();
    }

    private C0693d.e k(String str, C0693d.c cVar) {
        return com.beetalk.sdk.networking.service.j.l(str, this.f10064c, cVar.a(), cVar.b(), cVar.e());
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f10062a = webView;
        webView.getSettings().setUseWideViewPort(true);
        this.f10062a.getSettings().setLoadWithOverviewMode(true);
        this.f10062a.getSettings().setJavaScriptEnabled(true);
        this.f10062a.getSettings().setBuiltInZoomControls(true);
        this.f10062a.getSettings().setDomStorageEnabled(true);
        this.f10062a.clearCache(true);
        CookieManager.getInstance().removeAllCookie();
        if (TextUtils.isEmpty(X.Q())) {
            setTitle(Q2.f.f2136b);
        } else {
            setTitle(X.Q());
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(getResources().getColor(AbstractC1529a.f19051a));
        setContentView(linearLayout);
        linearLayout.addView(this.f10062a, new LinearLayout.LayoutParams(-1, -1));
        this.f10062a.setWebViewClient(new a());
        this.f10062a.setDownloadListener(new b());
        try {
            C0693d.c cVar = (C0693d.c) getIntent().getSerializableExtra("garena_request_info");
            this.f10063b = cVar;
            String a5 = cVar.a();
            this.f10064c = "gop" + this.f10063b.a() + "://auth/";
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.beetalk.sdk.networking.c("redirect_uri", this.f10064c));
            arrayList.add(new com.beetalk.sdk.networking.c("response_type", "code"));
            arrayList.add(new com.beetalk.sdk.networking.c("client_id", a5));
            if (C0755s.Y(this.f10063b)) {
                arrayList.add(new com.beetalk.sdk.networking.c("create_grant", "false"));
                arrayList.add(new com.beetalk.sdk.networking.c("grant", "true"));
            }
            arrayList.add(new com.beetalk.sdk.networking.c("login_scenario", this.f10063b.e()));
            arrayList.add(new com.beetalk.sdk.networking.c("locale", com.beetalk.sdk.helper.A.f(com.beetalk.sdk.helper.A.e(getApplicationContext()))));
            try {
                com.beetalk.sdk.networking.w.c(this.f10062a, A0.y() + com.beetalk.sdk.helper.I.b(arrayList), new Function1() { // from class: com.beetalk.sdk.b0
                    public final Object invoke(Object obj) {
                        return GarenaAuthActivity.a(GarenaAuthActivity.this, (Boolean) obj);
                    }
                });
            } catch (UnsupportedEncodingException e5) {
                C0713k.b(e5);
                finish();
            }
        } catch (NullPointerException e6) {
            C0713k.b(e6);
            finish();
        }
    }
}
