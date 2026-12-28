package K1;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a extends Activity implements L1.a {

    /* renamed from: d, reason: collision with root package name */
    protected WebView f1140d;

    /* renamed from: e, reason: collision with root package name */
    protected J1.a f1141e;

    /* renamed from: f, reason: collision with root package name */
    protected AlertDialog f1142f;

    /* renamed from: g, reason: collision with root package name */
    protected RelativeLayout f1143g;

    /* renamed from: h, reason: collision with root package name */
    protected RelativeLayout f1144h;

    /* renamed from: i, reason: collision with root package name */
    protected FrameLayout f1145i;

    /* renamed from: j, reason: collision with root package name */
    private int f1146j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f1147k;

    /* renamed from: w, reason: collision with root package name */
    private Context f1150w;

    /* renamed from: x, reason: collision with root package name */
    protected TextView f1151x;

    /* renamed from: a, reason: collision with root package name */
    int f1137a = -12;

    /* renamed from: b, reason: collision with root package name */
    int f1138b = -13;

    /* renamed from: c, reason: collision with root package name */
    int f1139c = -15;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f1148l = false;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f1149v = false;

    /* renamed from: K1.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0029a implements View.OnClickListener {
        ViewOnClickListenerC0029a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.t(-2);
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SslErrorHandler f1153a;

        b(SslErrorHandler sslErrorHandler) {
            this.f1153a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i5) {
            a.this.g(this.f1153a);
        }
    }

    class c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SslErrorHandler f1155a;

        c(SslErrorHandler sslErrorHandler) {
            this.f1155a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i5) {
            a.this.g(this.f1155a);
        }
    }

    class d implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1157a;

        d(int i5) {
            this.f1157a = i5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.t(this.f1157a);
        }
    }

    public class e extends WebViewClient {
        public e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            a aVar = a.this;
            aVar.f1147k = false;
            WebView webView2 = aVar.f1140d;
            if (webView2 == null || webView2.getProgress() != 100) {
                return;
            }
            a.this.E();
            if (a.this.f1146j == 0) {
                a aVar2 = a.this;
                if (aVar2.f1149v) {
                    return;
                }
                Q1.c.a(aVar2.f1140d, 0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            a aVar = a.this;
            if (aVar.f1147k) {
                return;
            }
            aVar.f1146j = 0;
            a aVar2 = a.this;
            aVar2.f1147k = true;
            aVar2.D();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i5, String str, String str2) {
            a.this.f1146j = i5;
            a aVar = a.this;
            aVar.B(aVar.f1139c);
            a.this.f1149v = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            a.this.C(sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!a.this.s()) {
                a aVar = a.this;
                aVar.B(aVar.f1137a);
            } else {
                if (a.this.n(str)) {
                    return true;
                }
                a.this.f1140d.loadUrl(str);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        J1.a aVar = this.f1141e;
        if (aVar == null || (str2 = aVar.f1065f) == null || !str.startsWith(str2)) {
            return false;
        }
        String queryParameter = parse.getQueryParameter("code");
        String queryParameter2 = parse.getQueryParameter("state");
        String queryParameter3 = parse.getQueryParameter("scopes");
        if (TextUtils.isEmpty(queryParameter)) {
            u(parse);
            return false;
        }
        x(queryParameter, queryParameter2, queryParameter3, 0);
        return true;
    }

    private void q() {
        this.f1144h = (RelativeLayout) findViewById(F1.a.f511d);
        this.f1143g = (RelativeLayout) findViewById(F1.a.f509b);
        TextView textView = (TextView) findViewById(F1.a.f508a);
        this.f1151x = textView;
        textView.setOnClickListener(new ViewOnClickListenerC0029a());
        A();
        FrameLayout frameLayout = (FrameLayout) findViewById(F1.a.f510c);
        this.f1145i = frameLayout;
        View l5 = l(frameLayout);
        if (l5 != null) {
            this.f1145i.removeAllViews();
            this.f1145i.addView(l5);
        }
        r(this);
        if (this.f1140d.getParent() != null) {
            ((ViewGroup) this.f1140d.getParent()).removeView(this.f1140d);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f1140d.getLayoutParams();
        layoutParams.addRule(3, F1.a.f509b);
        this.f1140d.setLayoutParams(layoutParams);
        this.f1140d.setVisibility(4);
        this.f1144h.addView(this.f1140d);
    }

    private void u(Uri uri) {
        int parseInt;
        String queryParameter = uri.getQueryParameter("errCode");
        String queryParameter2 = uri.getQueryParameter("error_string");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                parseInt = Integer.parseInt(queryParameter);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            v(parseInt, queryParameter2);
        }
        parseInt = -1;
        v(parseInt, queryParameter2);
    }

    private void v(int i5, String str) {
        w("", null, i5, str);
    }

    private void w(String str, String str2, int i5, String str3) {
        J1.b bVar = new J1.b();
        bVar.f1071d = str;
        bVar.f1303a = i5;
        bVar.f1072e = str2;
        bVar.f1304b = str3;
        y(this.f1141e, bVar);
        finish();
    }

    private void x(String str, String str2, String str3, int i5) {
        J1.b bVar = new J1.b();
        bVar.f1071d = str;
        bVar.f1303a = i5;
        bVar.f1072e = str2;
        bVar.f1073f = str3;
        y(this.f1141e, bVar);
        finish();
    }

    protected abstract void A();

    protected void B(int i5) {
        AlertDialog alertDialog = this.f1142f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (this.f1142f == null) {
                View inflate = LayoutInflater.from(this).inflate(F1.b.f514b, (ViewGroup) null, false);
                inflate.findViewById(F1.a.f512e).setOnClickListener(new d(i5));
                this.f1142f = new AlertDialog.Builder(new ContextThemeWrapper(this, R.style.Theme.Holo)).setView(inflate).setCancelable(false).create();
            }
            this.f1142f.show();
        }
    }

    protected void C(SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            AlertDialog create = new AlertDialog.Builder(this.f1150w).create();
            String string = this.f1150w.getString(F1.c.f518c);
            int primaryError = sslError.getPrimaryError();
            if (primaryError == 0) {
                string = this.f1150w.getString(F1.c.f521f);
            } else if (primaryError == 1) {
                string = this.f1150w.getString(F1.c.f519d);
            } else if (primaryError == 2) {
                string = this.f1150w.getString(F1.c.f520e);
            } else if (primaryError == 3) {
                string = this.f1150w.getString(F1.c.f523h);
            }
            String str = string + this.f1150w.getString(F1.c.f517b);
            create.setTitle(F1.c.f524i);
            create.setTitle(str);
            create.setButton(-1, this.f1150w.getString(F1.c.f522g), new b(sslErrorHandler));
            create.setButton(-2, this.f1150w.getString(F1.c.f516a), new c(sslErrorHandler));
            create.setCanceledOnTouchOutside(false);
            create.show();
        } catch (Exception unused) {
            g(sslErrorHandler);
        }
    }

    protected void D() {
        Q1.c.a(this.f1145i, 0);
    }

    protected void E() {
        Q1.c.a(this.f1145i, 8);
    }

    @Override // L1.a
    public void b(M1.a aVar) {
        if (aVar instanceof J1.a) {
            J1.a aVar2 = (J1.a) aVar;
            this.f1141e = aVar2;
            aVar2.f1065f = "https://" + j() + "/oauth/authorize/callback/";
            setRequestedOrientation(-1);
        }
    }

    protected void g(SslErrorHandler sslErrorHandler) {
        if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
        B(this.f1139c);
        this.f1149v = true;
    }

    protected void h() {
        this.f1140d.setWebViewClient(new e());
    }

    protected abstract String i();

    @Override // android.app.Activity
    public boolean isDestroyed() {
        try {
            return super.isDestroyed();
        } catch (Throwable unused) {
            return this.f1148l;
        }
    }

    protected abstract String j();

    protected abstract String k();

    protected View l(ViewGroup viewGroup) {
        return LayoutInflater.from(this).inflate(F1.b.f513a, viewGroup, false);
    }

    protected abstract boolean m(Intent intent, L1.a aVar);

    public final void o() {
        J1.a aVar = this.f1141e;
        if (aVar == null) {
            finish();
            return;
        }
        if (!s()) {
            this.f1149v = true;
            B(this.f1137a);
        } else {
            D();
            h();
            this.f1140d.loadUrl(H1.b.a(this, aVar, k(), i()));
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f1140d.canGoBack()) {
            this.f1140d.goBack();
        } else {
            v(-2, "User cancelled the Authorization");
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1150w = this;
        m(getIntent(), this);
        setContentView(F1.b.f515c);
        q();
        p();
        o();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f1148l = true;
        WebView webView = this.f1140d;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f1140d);
            }
            this.f1140d.stopLoading();
            this.f1140d.setWebViewClient(null);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        AlertDialog alertDialog = this.f1142f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f1142f.dismiss();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    public void r(Context context) {
        this.f1140d = new WebView(context);
        this.f1140d.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        WebSettings settings = this.f1140d.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
    }

    protected abstract boolean s();

    protected void t(int i5) {
        v(i5, "User cancelled the Authorization");
    }

    protected abstract void y(J1.a aVar, M1.b bVar);

    public boolean z(String str, J1.a aVar, M1.b bVar) {
        if (bVar == null || this.f1150w == null || !bVar.a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        bVar.e(bundle);
        String packageName = this.f1150w.getPackageName();
        String a5 = TextUtils.isEmpty(aVar.f1302d) ? Q1.a.a(packageName, str) : aVar.f1302d;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, a5));
        intent.putExtras(bundle);
        intent.addFlags(67108864);
        intent.addFlags(536870912);
        try {
            this.f1150w.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    protected void p() {
    }

    @Override // L1.a
    public void a(M1.b bVar) {
    }

    @Override // L1.a
    public void c(Intent intent) {
    }
}
