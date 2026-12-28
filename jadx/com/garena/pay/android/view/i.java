package com.garena.pay.android.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.FF.voiceengine.FFVoiceConst;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.t;
import com.garena.pay.android.l;
import j$.util.Objects;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private e f12200a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12201b;

    /* renamed from: c, reason: collision with root package name */
    protected WebView f12202c;

    /* renamed from: d, reason: collision with root package name */
    private Dialog f12203d;

    /* renamed from: e, reason: collision with root package name */
    protected ViewGroup f12204e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12205f;

    /* renamed from: g, reason: collision with root package name */
    private String f12206g;

    /* renamed from: h, reason: collision with root package name */
    private Context f12207h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12208i;

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            i.this.o();
        }
    }

    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            i.this.o();
            i.this.dismiss();
        }
    }

    class c implements DownloadListener {
        c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j5) {
            if (i.this.f12207h != null) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(268435456);
                intent.setData(Uri.parse(str));
                i.this.f12207h.startActivity(intent);
            }
        }
    }

    protected class d extends WebViewClient {
        protected d() {
        }

        private void a(String str) {
            Map g5 = com.garena.pay.android.helper.d.g(str);
            if (!g5.containsKey("result") || !Objects.equals(g5.get("result"), "0")) {
                i iVar = i.this;
                iVar.p(iVar.n((String) g5.get("error")));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("txn_id", (String) g5.get("txn_id"));
            bundle.putString("app_point_amount", (String) g5.get("app_point_amount"));
            bundle.putString("item_name", (String) g5.get("item_name"));
            bundle.putString("item_icon", (String) g5.get("item_icon"));
            bundle.putString("rebate_card_id", (String) g5.get("rebate_card_id"));
            bundle.putString("remaining_days", (String) g5.get("remaining_days"));
            i.this.q(bundle);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!i.this.f12205f) {
                i.this.f12203d.dismiss();
            }
            if (str.contains("pay/result?") && !str.contains("#")) {
                a(str);
            }
            i.this.f12204e.setBackgroundColor(0);
            i.this.f12202c.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C0713k.a("Webview loading URL: %s", str);
            super.onPageStarted(webView, str, bitmap);
            if (i.this.f12205f) {
                return;
            }
            i.this.f12203d.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i5, String str, String str2) {
            super.onReceivedError(webView, i5, str, str2);
            int intValue = l.UNKNOWN_ERROR.b().intValue();
            switch (i5) {
                case -15:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_TOKEN_ERROR /* -11 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_TOO_MANY_CHANNELS /* -10 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_WRONG_CHANNEL_MODE /* -9 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_ALLOWED_MOBILE_NETWROK /* -8 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_WRONG_STATE /* -7 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_CHANNEL_NOT_EXIST /* -6 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_CHANNEL_EXIST /* -5 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_INIT /* -4 */:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_ALREADY_INIT /* -3 */:
                case -2:
                    intValue = l.PAYMENT_NETWORK_CONNECTION_EXCEPTION.b().intValue();
                    break;
                case -14:
                case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_IN_CHANNEL /* -12 */:
                    intValue = l.PAYMENT_ERROR_IN_PARAMS.b().intValue();
                    break;
            }
            i.this.p(new W2.a(str, intValue));
            i.this.dismiss();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C0713k.a("Redirect URL: %s", str);
            if (str.endsWith("pay/result?")) {
                a(str);
                i.this.dismiss();
                return true;
            }
            if (str.endsWith("pay/channel/cancel")) {
                i.this.o();
                i.this.dismiss();
                return true;
            }
            if (str.startsWith("tel:") || str.startsWith("sms:") || str.startsWith("mailto:") || str.startsWith("geo:0,0?q=") || str.startsWith("maps:")) {
                i.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            }
            if (i.this.l(str)) {
                return false;
            }
            i.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        }
    }

    public interface e {
        void a(Bundle bundle, W2.a aVar);
    }

    public i(Context context) {
        super(context);
        this.f12208i = true;
        j(context);
    }

    private int i(int i5, float f5, int i6, int i7) {
        int i8 = (int) (i5 / f5);
        return (int) (i5 * (i8 <= i6 ? 1.0d : i8 >= i7 ? 0.5d : (((i7 - i8) / (i7 - i6)) * 0.5d) + 0.5d));
    }

    private void j(Context context) {
        this.f12207h = context;
        this.f12202c = new WebView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        l lVar = l.PAYMENT_USER_CANCELLED;
        p(new W2.a(lVar.d(), lVar.b().intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Bundle bundle) {
        e eVar = this.f12200a;
        if (eVar == null || this.f12201b) {
            return;
        }
        this.f12201b = true;
        eVar.a(bundle, null);
    }

    private void r(int i5) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        linearLayout.setLayoutParams(layoutParams);
        m(this.f12202c);
        this.f12202c.loadUrl(this.f12206g);
        this.f12202c.setLayoutParams(layoutParams);
        this.f12202c.setVisibility(4);
        this.f12202c.setDownloadListener(new c());
        linearLayout.setPadding(i5, i5, i5, i5);
        linearLayout.addView(this.f12202c);
        this.f12204e.setBackgroundColor(-872415232);
        this.f12204e.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            WebView webView = this.f12202c;
            if (webView != null) {
                webView.destroy();
                this.f12204e.removeAllViews();
            }
        } catch (Exception e5) {
            C0713k.b(e5);
        }
        if (this.f12205f) {
            return;
        }
        if (this.f12203d.isShowing()) {
            this.f12203d.dismiss();
        }
        super.dismiss();
    }

    protected void g() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int min = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int max = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        getWindow().setLayout(Math.min(i(min, displayMetrics.density, 480, 1080), displayMetrics.widthPixels), Math.min(i(max, displayMetrics.density, 800, 1920), displayMetrics.heightPixels));
    }

    protected WebViewClient h() {
        return new d();
    }

    protected void k() {
        this.f12204e = new FrameLayout(getContext());
    }

    protected void m(WebView webView) {
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setWebViewClient(h());
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (!A0.f10007a) {
            WebView.setWebContentsDebuggingEnabled(true);
            webView.clearCache(true);
        }
        settings.setSavePassword(false);
        settings.setUserAgentString(settings.getUserAgentString() + ";" + t.b().c());
    }

    protected W2.a n(String str) {
        l lVar = l.UNKNOWN_ERROR;
        if (str != null) {
            switch (str) {
                case "server_error":
                    lVar = l.PAYMENT_INVALID_SERVER_RESPONSE;
                    break;
                case "error_scope":
                    lVar = l.GOP_ERROR_SCOPE;
                    break;
                case "error_token":
                    lVar = l.GOP_ERROR_TOKEN;
                    break;
                case "error_params":
                    lVar = l.ERROR_IN_PARAMS;
                    break;
            }
        }
        return new W2.a(lVar.d(), lVar.b().intValue());
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f12205f = false;
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setOnCancelListener(new a());
        Dialog dialog = new Dialog(getContext(), Q2.g.f2145a);
        this.f12203d = dialog;
        dialog.setContentView(Q2.e.f2132e);
        this.f12203d.setCanceledOnTouchOutside(false);
        this.f12203d.setOnCancelListener(new b());
        k();
        g();
        getWindow().setGravity(17);
        getWindow().setSoftInputMode(16);
        r(this.f12208i ? 20 : 0);
        setContentView(this.f12204e);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f12205f = true;
        super.onDetachedFromWindow();
    }

    protected void p(W2.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("extra_error_code", aVar.a());
        bundle.putString("error", aVar.getMessage());
        e eVar = this.f12200a;
        if (eVar == null || this.f12201b) {
            return;
        }
        this.f12201b = true;
        eVar.a(bundle, aVar);
    }

    public i(Context context, int i5) {
        super(context, i5);
        this.f12208i = true;
        j(context);
    }

    public i(Context context, String str, int i5) {
        super(context, i5);
        this.f12208i = true;
        this.f12206g = str;
        j(context);
    }

    protected i(Context context, boolean z5, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z5, onCancelListener);
        this.f12208i = true;
        j(context);
    }
}
