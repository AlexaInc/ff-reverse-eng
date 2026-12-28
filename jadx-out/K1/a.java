package K1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a extends android.app.Activity implements L1.a {

    /* renamed from: d, reason: collision with root package name */
    protected android.webkit.WebView f1928d;

    /* renamed from: e, reason: collision with root package name */
    protected J1.a f1929e;

    /* renamed from: f, reason: collision with root package name */
    protected android.app.AlertDialog f1930f;

    /* renamed from: g, reason: collision with root package name */
    protected android.widget.RelativeLayout f1931g;

    /* renamed from: h, reason: collision with root package name */
    protected android.widget.RelativeLayout f1932h;

    /* renamed from: i, reason: collision with root package name */
    protected android.widget.FrameLayout f1933i;

    /* renamed from: j, reason: collision with root package name */
    private int f1934j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f1935k;

    /* renamed from: w, reason: collision with root package name */
    private android.content.Context f1938w;

    /* renamed from: x, reason: collision with root package name */
    protected android.widget.TextView f1939x;

    /* renamed from: a, reason: collision with root package name */
    int f1925a = -12;

    /* renamed from: b, reason: collision with root package name */
    int f1926b = -13;

    /* renamed from: c, reason: collision with root package name */
    int f1927c = -15;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f1936l = false;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f1937v = false;

    /* renamed from: K1.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0040a implements android.view.View.OnClickListener {
        ViewOnClickListenerC0040a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            K1.a.this.t(-2);
        }
    }

    class b implements android.content.DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.webkit.SslErrorHandler f1941a;

        b(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f1941a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(android.content.DialogInterface dialogInterface, int i9) {
            K1.a.this.g(this.f1941a);
        }
    }

    class c implements android.content.DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.webkit.SslErrorHandler f1943a;

        c(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f1943a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(android.content.DialogInterface dialogInterface, int i9) {
            K1.a.this.g(this.f1943a);
        }
    }

    class d implements android.view.View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1945a;

        d(int i9) {
            this.f1945a = i9;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            K1.a.this.t(this.f1945a);
        }
    }

    public class e extends android.webkit.WebViewClient {
        public e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(android.webkit.WebView webView, java.lang.String str) {
            K1.a aVar = K1.a.this;
            aVar.f1935k = false;
            android.webkit.WebView webView2 = aVar.f1928d;
            if (webView2 == null || webView2.getProgress() != 100) {
                return;
            }
            K1.a.this.E();
            if (K1.a.this.f1934j == 0) {
                K1.a aVar2 = K1.a.this;
                if (aVar2.f1937v) {
                    return;
                }
                Q1.c.a(aVar2.f1928d, 0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(android.webkit.WebView webView, java.lang.String str, android.graphics.Bitmap bitmap) {
            K1.a aVar = K1.a.this;
            if (aVar.f1935k) {
                return;
            }
            aVar.f1934j = 0;
            K1.a aVar2 = K1.a.this;
            aVar2.f1935k = true;
            aVar2.D();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(android.webkit.WebView webView, int i9, java.lang.String str, java.lang.String str2) {
            K1.a.this.f1934j = i9;
            K1.a aVar = K1.a.this;
            aVar.B(aVar.f1927c);
            K1.a.this.f1937v = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(android.webkit.WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
            K1.a.this.C(sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, java.lang.String str) {
            if (!K1.a.this.s()) {
                K1.a aVar = K1.a.this;
                aVar.B(aVar.f1925a);
            } else {
                if (K1.a.this.n(str)) {
                    return true;
                }
                K1.a.this.f1928d.loadUrl(str);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(java.lang.String str) {
        java.lang.String str2;
        if (android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        android.net.Uri parse = android.net.Uri.parse(str);
        J1.a aVar = this.f1929e;
        if (aVar == null || (str2 = aVar.f1772f) == null || !str.startsWith(str2)) {
            return false;
        }
        java.lang.String queryParameter = parse.getQueryParameter("code");
        java.lang.String queryParameter2 = parse.getQueryParameter("state");
        java.lang.String queryParameter3 = parse.getQueryParameter("scopes");
        if (android.text.TextUtils.isEmpty(queryParameter)) {
            u(parse);
            return false;
        }
        x(queryParameter, queryParameter2, queryParameter3, 0);
        return true;
    }

    private void q() {
        this.f1932h = (android.widget.RelativeLayout) findViewById(F1.a.f733d);
        this.f1931g = (android.widget.RelativeLayout) findViewById(F1.a.f731b);
        android.widget.TextView textView = (android.widget.TextView) findViewById(F1.a.f730a);
        this.f1939x = textView;
        textView.setOnClickListener(new K1.a.ViewOnClickListenerC0040a());
        A();
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) findViewById(F1.a.f732c);
        this.f1933i = frameLayout;
        android.view.View l9 = l(frameLayout);
        if (l9 != null) {
            this.f1933i.removeAllViews();
            this.f1933i.addView(l9);
        }
        r(this);
        if (this.f1928d.getParent() != null) {
            ((android.view.ViewGroup) this.f1928d.getParent()).removeView(this.f1928d);
        }
        android.widget.RelativeLayout.LayoutParams layoutParams = (android.widget.RelativeLayout.LayoutParams) this.f1928d.getLayoutParams();
        layoutParams.addRule(3, F1.a.f731b);
        this.f1928d.setLayoutParams(layoutParams);
        this.f1928d.setVisibility(4);
        this.f1932h.addView(this.f1928d);
    }

    private void u(android.net.Uri uri) {
        int parseInt;
        java.lang.String queryParameter = uri.getQueryParameter("errCode");
        java.lang.String queryParameter2 = uri.getQueryParameter("error_string");
        if (!android.text.TextUtils.isEmpty(queryParameter)) {
            try {
                parseInt = java.lang.Integer.parseInt(queryParameter);
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
            v(parseInt, queryParameter2);
        }
        parseInt = -1;
        v(parseInt, queryParameter2);
    }

    private void v(int i9, java.lang.String str) {
        w("", null, i9, str);
    }

    private void w(java.lang.String str, java.lang.String str2, int i9, java.lang.String str3) {
        J1.b bVar = new J1.b();
        bVar.f1778d = str;
        bVar.f2351a = i9;
        bVar.f1779e = str2;
        bVar.f2352b = str3;
        y(this.f1929e, bVar);
        finish();
    }

    private void x(java.lang.String str, java.lang.String str2, java.lang.String str3, int i9) {
        J1.b bVar = new J1.b();
        bVar.f1778d = str;
        bVar.f2351a = i9;
        bVar.f1779e = str2;
        bVar.f1780f = str3;
        y(this.f1929e, bVar);
        finish();
    }

    protected abstract void A();

    protected void B(int i9) {
        android.app.AlertDialog alertDialog = this.f1930f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (this.f1930f == null) {
                android.view.View inflate = android.view.LayoutInflater.from(this).inflate(F1.b.f736b, (android.view.ViewGroup) null, false);
                inflate.findViewById(F1.a.f734e).setOnClickListener(new K1.a.d(i9));
                this.f1930f = new android.app.AlertDialog.Builder(new android.view.ContextThemeWrapper(this, android.R.style.Theme.Holo)).setView(inflate).setCancelable(false).create();
            }
            this.f1930f.show();
        }
    }

    protected void C(android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
        try {
            android.app.AlertDialog create = new android.app.AlertDialog.Builder(this.f1938w).create();
            java.lang.String string = this.f1938w.getString(F1.c.f740c);
            int primaryError = sslError.getPrimaryError();
            if (primaryError == 0) {
                string = this.f1938w.getString(F1.c.f743f);
            } else if (primaryError == 1) {
                string = this.f1938w.getString(F1.c.f741d);
            } else if (primaryError == 2) {
                string = this.f1938w.getString(F1.c.f742e);
            } else if (primaryError == 3) {
                string = this.f1938w.getString(F1.c.f745h);
            }
            java.lang.String str = string + this.f1938w.getString(F1.c.f739b);
            create.setTitle(F1.c.f746i);
            create.setTitle(str);
            create.setButton(-1, this.f1938w.getString(F1.c.f744g), new K1.a.b(sslErrorHandler));
            create.setButton(-2, this.f1938w.getString(F1.c.f738a), new K1.a.c(sslErrorHandler));
            create.setCanceledOnTouchOutside(false);
            create.show();
        } catch (java.lang.Exception unused) {
            g(sslErrorHandler);
        }
    }

    protected void D() {
        Q1.c.a(this.f1933i, 0);
    }

    protected void E() {
        Q1.c.a(this.f1933i, 8);
    }

    @Override // L1.a
    public void b(M1.a aVar) {
        if (aVar instanceof J1.a) {
            J1.a aVar2 = (J1.a) aVar;
            this.f1929e = aVar2;
            aVar2.f1772f = "https://" + j() + "/oauth/authorize/callback/";
            setRequestedOrientation(-1);
        }
    }

    protected void g(android.webkit.SslErrorHandler sslErrorHandler) {
        if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
        B(this.f1927c);
        this.f1937v = true;
    }

    protected void h() {
        this.f1928d.setWebViewClient(new K1.a.e());
    }

    protected abstract java.lang.String i();

    @Override // android.app.Activity
    public boolean isDestroyed() {
        try {
            return super.isDestroyed();
        } catch (java.lang.Throwable unused) {
            return this.f1936l;
        }
    }

    protected abstract java.lang.String j();

    protected abstract java.lang.String k();

    protected android.view.View l(android.view.ViewGroup viewGroup) {
        return android.view.LayoutInflater.from(this).inflate(F1.b.f735a, viewGroup, false);
    }

    protected abstract boolean m(android.content.Intent intent, L1.a aVar);

    public final void o() {
        J1.a aVar = this.f1929e;
        if (aVar == null) {
            finish();
            return;
        }
        if (!s()) {
            this.f1937v = true;
            B(this.f1925a);
        } else {
            D();
            h();
            this.f1928d.loadUrl(H1.b.a(this, aVar, k(), i()));
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f1928d.canGoBack()) {
            this.f1928d.goBack();
        } else {
            v(-2, "User cancelled the Authorization");
        }
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        this.f1938w = this;
        m(getIntent(), this);
        setContentView(F1.b.f737c);
        q();
        p();
        o();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f1936l = true;
        android.webkit.WebView webView = this.f1928d;
        if (webView != null) {
            android.view.ViewParent parent = webView.getParent();
            if (parent != null) {
                ((android.view.ViewGroup) parent).removeView(this.f1928d);
            }
            this.f1928d.stopLoading();
            this.f1928d.setWebViewClient(null);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        android.app.AlertDialog alertDialog = this.f1930f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f1930f.dismiss();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    public void r(android.content.Context context) {
        this.f1928d = new android.webkit.WebView(context);
        this.f1928d.setLayoutParams(new android.widget.RelativeLayout.LayoutParams(-1, -1));
        android.webkit.WebSettings settings = this.f1928d.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
    }

    protected abstract boolean s();

    protected void t(int i9) {
        v(i9, "User cancelled the Authorization");
    }

    protected abstract void y(J1.a aVar, M1.b bVar);

    public boolean z(java.lang.String str, J1.a aVar, M1.b bVar) {
        if (bVar == null || this.f1938w == null || !bVar.a()) {
            return false;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bVar.e(bundle);
        java.lang.String packageName = this.f1938w.getPackageName();
        java.lang.String a9 = android.text.TextUtils.isEmpty(aVar.f2350d) ? Q1.a.a(packageName, str) : aVar.f2350d;
        android.content.Intent intent = new android.content.Intent();
        intent.setComponent(new android.content.ComponentName(packageName, a9));
        intent.putExtras(bundle);
        intent.addFlags(67108864);
        intent.addFlags(536870912);
        try {
            this.f1938w.startActivity(intent);
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    protected void p() {
    }

    @Override // L1.a
    public void a(M1.b bVar) {
    }

    @Override // L1.a
    public void c(android.content.Intent intent) {
    }
}
