package com.beetalk.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.EmailAuthActivity;
import com.beetalk.sdk.helper.C0713k;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import p1.C2264a;
import p1.C2265b;
import p1.C2266c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EmailAuthActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private WebView f10044a;

    /* renamed from: b, reason: collision with root package name */
    private C0693d.c f10045b;

    /* renamed from: c, reason: collision with root package name */
    private String f10046c;

    class a extends WebViewClient {
        a() {
        }

        public static /* synthetic */ Object a(a aVar) {
            EmailAuthActivity.this.i(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue());
            return null;
        }

        public static /* synthetic */ Object b(a aVar, String str) {
            EmailAuthActivity.this.j(str);
            return null;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i5, String str, String str2) {
            super.onReceivedError(webView, i5, str, str2);
            EmailAuthActivity.this.k(C0693d.e.a(com.garena.pay.android.l.ACCESS_TOKEN_EXCHANGE_FAILED.b().intValue()));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.contains(EmailAuthActivity.this.f10046c)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            int indexOf = str.indexOf("code=");
            if (indexOf != -1) {
                final String substring = str.substring(indexOf + 5);
                C0713k.i("web code %s %s", str, substring);
                c1.i.f(new Callable() { // from class: com.beetalk.sdk.j
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return EmailAuthActivity.a.b(EmailAuthActivity.a.this, substring);
                    }
                });
            } else {
                int indexOf2 = str.indexOf("error=");
                if (indexOf2 == -1) {
                    c1.i.f(new Callable() { // from class: com.beetalk.sdk.k
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return EmailAuthActivity.a.a(EmailAuthActivity.a.this);
                        }
                    });
                } else if (str.substring(indexOf2 + 6).equals("access_denied")) {
                    EmailAuthActivity.this.h();
                }
            }
            return true;
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0693d.e f10048a;

        b(C0693d.e eVar) {
            this.f10048a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            EmailAuthActivity.this.k(this.f10048a);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0693d.e f10050a;

        c(C0693d.e eVar) {
            this.f10050a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            EmailAuthActivity.this.k(this.f10050a);
        }
    }

    public static /* synthetic */ Void a(EmailAuthActivity emailAuthActivity, Boolean bool) {
        emailAuthActivity.getClass();
        if (bool.booleanValue()) {
            return null;
        }
        emailAuthActivity.finish();
        return null;
    }

    public static Intent g(Context context, C0693d.c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, EmailAuthActivity.class);
        intent.putExtra("email_auth_request", cVar);
        intent.putExtra("gop_environment", A0.s().toString());
        intent.putExtra("gop_dev_sandbox", A0.B());
        intent.putExtra("gop_root_url", A0.K());
        intent.putExtra("gop_new_root_url", A0.J());
        intent.putExtra("datadome_sdk_key", A0.q());
        intent.putExtra("datadome_activate_logger", A0.p());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i5) {
        C0713k.i("onAuthFailed-failed", new Object[0]);
        this.f10044a.post(new c(C0693d.e.a(i5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) {
        C0713k.i("onAuthSuccess-user code %s", str);
        this.f10044a.post(new b(l(str, this.f10045b)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(C0693d.e eVar) {
        Intent intent = new Intent();
        intent.putExtra("email_auth_result", eVar);
        setResult(C0693d.e.h(eVar.f10202a) ? 0 : -1, intent);
        finish();
    }

    private C0693d.e l(String str, C0693d.c cVar) {
        return com.beetalk.sdk.networking.service.j.m(str, this.f10046c, cVar.a(), cVar.b(), cVar.e(), 13);
    }

    private void m(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("gop_environment");
            if (!TextUtils.isEmpty(stringExtra)) {
                X.B(A0.e.valueOf(stringExtra));
            }
        } catch (Exception e5) {
            C0713k.b(e5);
        }
        try {
            A0.e0(intent.getBooleanExtra("gop_dev_sandbox", A0.B()));
        } catch (Exception e6) {
            C0713k.b(e6);
        }
        if (intent.hasExtra("gop_root_url")) {
            A0.g0(intent.getStringExtra("gop_root_url"));
        }
        if (intent.hasExtra("gop_new_root_url")) {
            A0.f0(intent.getStringExtra("gop_new_root_url"));
        }
        if (intent.hasExtra("datadome_sdk_key")) {
            A0.c0(intent.getStringExtra("datadome_sdk_key"));
        }
        A0.b0(intent.getBooleanExtra("datadome_activate_logger", A0.p()));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        X.Z(getApplicationContext());
        m(getIntent());
        String r5 = A0.r();
        if (TextUtils.isEmpty(r5)) {
            C0713k.c("failed to get base url for email login", new Object[0]);
            finish();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            D2.a aVar = D2.a.f344a;
            if (!aVar.b()) {
                try {
                    WebView.setDataDirectorySuffix("email_login");
                    aVar.e(true);
                } catch (Exception unused) {
                }
            }
        }
        setContentView(Q2.e.f2128a);
        WebView webView = (WebView) findViewById(Q2.d.f2127u);
        this.f10044a = webView;
        webView.getSettings().setUseWideViewPort(true);
        this.f10044a.getSettings().setLoadWithOverviewMode(true);
        this.f10044a.getSettings().setJavaScriptEnabled(true);
        this.f10044a.getSettings().setBuiltInZoomControls(true);
        this.f10044a.getSettings().setDomStorageEnabled(true);
        this.f10044a.clearCache(true);
        CookieManager.getInstance().removeAllCookie();
        if (TextUtils.isEmpty(X.Q())) {
            setTitle(Q2.f.f2135a);
        } else {
            setTitle(X.Q());
        }
        this.f10044a.setWebViewClient(new a());
        try {
            C0693d.c cVar = (C0693d.c) getIntent().getSerializableExtra("email_auth_request");
            this.f10045b = cVar;
            String a5 = cVar.a();
            X.r0(a5);
            this.f10046c = C2265b.f22788a.a();
            C2266c d5 = this.f10045b.d();
            if (!(d5 instanceof C2264a)) {
                finish();
                return;
            }
            ArrayList arrayList = new ArrayList();
            Locale e5 = com.beetalk.sdk.helper.A.e(getApplicationContext());
            arrayList.add(new com.beetalk.sdk.networking.c("app_id", a5));
            arrayList.add(new com.beetalk.sdk.networking.c("redirect_uri", this.f10046c));
            arrayList.add(new com.beetalk.sdk.networking.c("locale", com.beetalk.sdk.helper.A.f(e5)));
            arrayList.add(new com.beetalk.sdk.networking.c("source", String.valueOf(X.N())));
            arrayList.add(new com.beetalk.sdk.networking.c("region", ((C2264a) d5).b()));
            if (C0755s.Y(this.f10045b)) {
                arrayList.add(new com.beetalk.sdk.networking.c("create_grant", "false"));
                arrayList.add(new com.beetalk.sdk.networking.c("grant", "true"));
            }
            arrayList.add(new com.beetalk.sdk.networking.c("login_scenario", this.f10045b.e()));
            try {
                com.beetalk.sdk.networking.w.c(this.f10044a, r5 + com.beetalk.sdk.helper.I.b(arrayList), new Function1() { // from class: com.beetalk.sdk.i
                    public final Object invoke(Object obj) {
                        return EmailAuthActivity.a(EmailAuthActivity.this, (Boolean) obj);
                    }
                });
            } catch (UnsupportedEncodingException e6) {
                C0713k.b(e6);
                finish();
            }
        } catch (NullPointerException e7) {
            C0713k.b(e7);
            finish();
        }
    }
}
