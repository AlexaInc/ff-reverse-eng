package n2;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import h2.AbstractC1530b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.b0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b0 extends Dialog {

    /* renamed from: v, reason: collision with root package name */
    public static final b f22480v = new b(null);

    /* renamed from: w, reason: collision with root package name */
    private static final int f22481w = h2.f.f19070a;

    /* renamed from: x, reason: collision with root package name */
    private static volatile int f22482x;

    /* renamed from: a, reason: collision with root package name */
    private String f22483a;

    /* renamed from: b, reason: collision with root package name */
    private String f22484b;

    /* renamed from: c, reason: collision with root package name */
    private d f22485c;

    /* renamed from: d, reason: collision with root package name */
    private WebView f22486d;

    /* renamed from: e, reason: collision with root package name */
    private ProgressDialog f22487e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView f22488f;

    /* renamed from: g, reason: collision with root package name */
    private FrameLayout f22489g;

    /* renamed from: h, reason: collision with root package name */
    private e f22490h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f22491i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f22492j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f22493k;

    /* renamed from: l, reason: collision with root package name */
    private WindowManager.LayoutParams f22494l;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            X.o();
            return b0.f22482x;
        }

        protected final void b(Context context) {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo != null ? applicationInfo.metaData : null) != null && b0.f22482x == 0) {
                    e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        public final b0 c(Context context, String str, Bundle bundle, int i5, com.facebook.login.z zVar, d dVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(zVar, "targetApp");
            b0.s(context);
            return new b0(context, str, bundle, i5, zVar, dVar, null);
        }

        public final b0 d(Context context, String str, Bundle bundle, int i5, d dVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            b0.s(context);
            return new b0(context, str, bundle, i5, com.facebook.login.z.f11414c, dVar, null);
        }

        public final void e(int i5) {
            if (i5 == 0) {
                i5 = b0.f22481w;
            }
            b0.f22482x = i5;
        }

        private b() {
        }
    }

    private final class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ProgressDialog progressDialog;
            Intrinsics.checkNotNullParameter(webView, "view");
            Intrinsics.checkNotNullParameter(str, "url");
            super.onPageFinished(webView, str);
            if (!b0.this.f22492j && (progressDialog = b0.this.f22487e) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = b0.this.f22489g;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView r5 = b0.this.r();
            if (r5 != null) {
                r5.setVisibility(0);
            }
            ImageView imageView = b0.this.f22488f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            b0.this.f22493k = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ProgressDialog progressDialog;
            Intrinsics.checkNotNullParameter(webView, "view");
            Intrinsics.checkNotNullParameter(str, "url");
            W.k0("FacebookSDK.WebDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
            if (b0.this.f22492j || (progressDialog = b0.this.f22487e) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i5, String str, String str2) {
            Intrinsics.checkNotNullParameter(webView, "view");
            Intrinsics.checkNotNullParameter(str, "description");
            Intrinsics.checkNotNullParameter(str2, "failingUrl");
            super.onReceivedError(webView, i5, str, str2);
            b0.this.y(new R1.h(str, i5, str2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            Intrinsics.checkNotNullParameter(webView, "view");
            Intrinsics.checkNotNullParameter(sslErrorHandler, "handler");
            Intrinsics.checkNotNullParameter(sslError, "error");
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslErrorHandler.cancel();
            b0.this.y(new R1.h(null, -11, null));
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
        @Override // android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean shouldOverrideUrlLoading(android.webkit.WebView r6, java.lang.String r7) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.b0.c.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
        }
    }

    public interface d {
        void a(Bundle bundle, R1.j jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends AsyncTask {

        /* renamed from: a, reason: collision with root package name */
        private final String f22503a;

        /* renamed from: b, reason: collision with root package name */
        private final Bundle f22504b;

        /* renamed from: c, reason: collision with root package name */
        private Exception[] f22505c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ b0 f22506d;

        public e(b0 b0Var, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "action");
            Intrinsics.checkNotNullParameter(bundle, "parameters");
            this.f22506d = b0Var;
            this.f22503a = str;
            this.f22504b = bundle;
            this.f22505c = new Exception[0];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(String[] strArr, int i5, e eVar, CountDownLatch countDownLatch, com.facebook.h hVar) {
            FacebookRequestError b5;
            String str;
            Intrinsics.checkNotNullParameter(strArr, "$results");
            Intrinsics.checkNotNullParameter(eVar, "this$0");
            Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
            Intrinsics.checkNotNullParameter(hVar, "response");
            try {
                b5 = hVar.b();
                str = "Error staging photo.";
            } catch (Exception e5) {
                eVar.f22505c[i5] = e5;
            }
            if (b5 != null) {
                String m5 = b5.m();
                if (m5 != null) {
                    str = m5;
                }
                throw new R1.k(hVar, str);
            }
            JSONObject c5 = hVar.c();
            if (c5 == null) {
                throw new R1.j("Error staging photo.");
            }
            String optString = c5.optString("uri");
            if (optString == null) {
                throw new R1.j("Error staging photo.");
            }
            strArr[i5] = optString;
            countDownLatch.countDown();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String[] doInBackground(Void... voidArr) {
            Intrinsics.checkNotNullParameter(voidArr, "p0");
            String[] stringArray = this.f22504b.getStringArray("media");
            if (stringArray == null) {
                return null;
            }
            final String[] strArr = new String[stringArray.length];
            this.f22505c = new Exception[stringArray.length];
            final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            AccessToken e5 = AccessToken.f10947l.e();
            try {
                int length = stringArray.length;
                for (final int i5 = 0; i5 < length; i5++) {
                    if (isCancelled()) {
                        Iterator it = concurrentLinkedQueue.iterator();
                        while (it.hasNext()) {
                            ((com.facebook.f) it.next()).cancel(true);
                        }
                        return null;
                    }
                    Uri parse = Uri.parse(stringArray[i5]);
                    if (W.f0(parse)) {
                        strArr[i5] = parse.toString();
                        countDownLatch.countDown();
                    } else {
                        GraphRequest.b bVar = new GraphRequest.b() { // from class: n2.c0
                            @Override // com.facebook.GraphRequest.b
                            public final void a(com.facebook.h hVar) {
                                b0.e.c(strArr, i5, this, countDownLatch, hVar);
                            }
                        };
                        Intrinsics.c(parse);
                        concurrentLinkedQueue.add(z2.l.u(e5, parse, bVar).l());
                    }
                }
                countDownLatch.await();
                return strArr;
            } catch (Exception unused) {
                Iterator it2 = concurrentLinkedQueue.iterator();
                while (it2.hasNext()) {
                    ((com.facebook.f) it2.next()).cancel(true);
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String[] strArr) {
            ProgressDialog progressDialog = this.f22506d.f22487e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            for (Exception exc : this.f22505c) {
                if (exc != null) {
                    this.f22506d.y(exc);
                    return;
                }
            }
            if (strArr == null) {
                this.f22506d.y(new R1.j("Failed to stage photos for web dialog"));
                return;
            }
            List e5 = kotlin.collections.j.e(strArr);
            if (e5.contains(null)) {
                this.f22506d.y(new R1.j("Failed to stage photos for web dialog"));
                return;
            }
            W.r0(this.f22504b, "media", new JSONArray((Collection) e5));
            this.f22506d.f22483a = W.g(C2213N.b(), com.facebook.e.w() + "/dialog/" + this.f22503a, this.f22504b).toString();
            ImageView imageView = this.f22506d.f22488f;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.f22506d.C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
    }

    public /* synthetic */ class f {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22507a;

        static {
            int[] iArr = new int[com.facebook.login.z.values().length];
            try {
                iArr[com.facebook.login.z.f11415d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f22507a = iArr;
        }
    }

    public static final class g extends WebView {
        g(Context context) {
            super(context);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onWindowFocusChanged(boolean z5) {
            try {
                super.onWindowFocusChanged(z5);
            } catch (NullPointerException unused) {
            }
        }
    }

    public /* synthetic */ b0(Context context, String str, Bundle bundle, int i5, com.facebook.login.z zVar, d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, bundle, i5, zVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i5) {
        try {
            LinearLayout linearLayout = new LinearLayout(getContext());
            g gVar = new g(getContext());
            this.f22486d = gVar;
            gVar.setVerticalScrollBarEnabled(false);
            WebView webView = this.f22486d;
            if (webView != null) {
                webView.setHorizontalScrollBarEnabled(false);
            }
            WebView webView2 = this.f22486d;
            if (webView2 != null) {
                webView2.setWebViewClient(new c());
            }
            WebView webView3 = this.f22486d;
            WebSettings settings = webView3 != null ? webView3.getSettings() : null;
            if (settings != null) {
                settings.setJavaScriptEnabled(true);
            }
            WebView webView4 = this.f22486d;
            if (webView4 != null) {
                String str = this.f22483a;
                if (str == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                webView4.loadUrl(str);
            }
            WebView webView5 = this.f22486d;
            if (webView5 != null) {
                webView5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            }
            WebView webView6 = this.f22486d;
            if (webView6 != null) {
                webView6.setVisibility(4);
            }
            WebView webView7 = this.f22486d;
            WebSettings settings2 = webView7 != null ? webView7.getSettings() : null;
            if (settings2 != null) {
                settings2.setSavePassword(false);
            }
            WebView webView8 = this.f22486d;
            WebSettings settings3 = webView8 != null ? webView8.getSettings() : null;
            if (settings3 != null) {
                settings3.setSaveFormData(false);
            }
            WebView webView9 = this.f22486d;
            if (webView9 != null) {
                webView9.setFocusable(true);
            }
            WebView webView10 = this.f22486d;
            if (webView10 != null) {
                webView10.setFocusableInTouchMode(true);
            }
            WebView webView11 = this.f22486d;
            if (webView11 != null) {
                webView11.setOnTouchListener(new View.OnTouchListener() { // from class: n2.Z
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        boolean D5;
                        D5 = b0.D(view, motionEvent);
                        return D5;
                    }
                });
            }
            linearLayout.setPadding(i5, i5, i5, i5);
            linearLayout.addView(this.f22486d);
            linearLayout.setBackgroundColor(-872415232);
            FrameLayout frameLayout = this.f22489g;
            if (frameLayout != null) {
                frameLayout.addView(linearLayout);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    private final void o() {
        ImageView imageView = new ImageView(getContext());
        this.f22488f = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: n2.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b0.p(b0.this, view);
            }
        });
        Drawable drawable = getContext().getResources().getDrawable(AbstractC1530b.f19052a);
        ImageView imageView2 = this.f22488f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f22488f;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(b0 b0Var, View view) {
        Intrinsics.checkNotNullParameter(b0Var, "this$0");
        b0Var.cancel();
    }

    private final int q(int i5, float f5, int i6, int i7) {
        int i8 = (int) (i5 / f5);
        return (int) (i5 * (i8 <= i6 ? 1.0d : i8 >= i7 ? 0.5d : (((i7 - i8) / (i7 - i6)) * 0.5d) + 0.5d));
    }

    protected static final void s(Context context) {
        f22480v.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(b0 b0Var, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(b0Var, "this$0");
        b0Var.cancel();
    }

    protected final void A(String str) {
        Intrinsics.checkNotNullParameter(str, "expectedRedirectUrl");
        this.f22484b = str;
    }

    public final void B(d dVar) {
        this.f22485c = dVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f22485c == null || this.f22491i) {
            return;
        }
        y(new R1.l());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.f22486d;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.f22492j && (progressDialog = this.f22487e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f22492j = false;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (W.o0(context) && (layoutParams = this.f22494l) != null) {
            if ((layoutParams != null ? layoutParams.token : null) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                WindowManager.LayoutParams layoutParams2 = this.f22494l;
                W.k0("FacebookSDK.WebDialog", "Set token on onAttachedToWindow(): " + (layoutParams2 != null ? layoutParams2.token : null));
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f22487e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f22487e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(h2.e.f19066d));
        }
        ProgressDialog progressDialog3 = this.f22487e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f22487e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: n2.Y
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    b0.v(b0.this, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.f22489g = new FrameLayout(getContext());
        x();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        o();
        if (this.f22483a != null) {
            ImageView imageView = this.f22488f;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f22489g;
        if (frameLayout != null) {
            frameLayout.addView(this.f22488f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f22489g;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f22492j = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i5 == 4) {
            WebView webView = this.f22486d;
            if (webView != null && webView != null && webView.canGoBack()) {
                WebView webView2 = this.f22486d;
                if (webView2 != null) {
                    webView2.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i5, keyEvent);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        e eVar = this.f22490h;
        if (eVar != null) {
            if ((eVar != null ? eVar.getStatus() : null) == AsyncTask.Status.PENDING) {
                e eVar2 = this.f22490h;
                if (eVar2 != null) {
                    eVar2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f22487e;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        x();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        e eVar = this.f22490h;
        if (eVar != null) {
            eVar.cancel(true);
            ProgressDialog progressDialog = this.f22487e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "params");
        if (layoutParams.token == null) {
            this.f22494l = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }

    protected final WebView r() {
        return this.f22486d;
    }

    protected final boolean t() {
        return this.f22491i;
    }

    protected final boolean u() {
        return this.f22493k;
    }

    public Bundle w(String str) {
        Uri parse = Uri.parse(str);
        Bundle p02 = W.p0(parse.getQuery());
        p02.putAll(W.p0(parse.getFragment()));
        return p02;
    }

    public final void x() {
        Object systemService = getContext().getSystemService("window");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i5 = displayMetrics.widthPixels;
        int i6 = displayMetrics.heightPixels;
        int i7 = i5 < i6 ? i5 : i6;
        if (i5 < i6) {
            i5 = i6;
        }
        int min = Math.min(q(i7, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int min2 = Math.min(q(i5, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(min, min2);
        }
    }

    protected final void y(Throwable th) {
        if (this.f22485c == null || this.f22491i) {
            return;
        }
        this.f22491i = true;
        R1.j jVar = th instanceof R1.j ? (R1.j) th : new R1.j(th);
        d dVar = this.f22485c;
        if (dVar != null) {
            dVar.a(null, jVar);
        }
        dismiss();
    }

    protected final void z(Bundle bundle) {
        d dVar = this.f22485c;
        if (dVar == null || this.f22491i) {
            return;
        }
        this.f22491i = true;
        if (dVar != null) {
            dVar.a(bundle, null);
        }
        dismiss();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    protected b0(Context context, String str) {
        this(context, str, f22480v.a());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "url");
    }

    private b0(Context context, String str, int i5) {
        super(context, i5 == 0 ? f22480v.a() : i5);
        this.f22484b = "fbconnect://success";
        this.f22483a = str;
    }

    private b0(Context context, String str, Bundle bundle, int i5, com.facebook.login.z zVar, d dVar) {
        super(context, i5 == 0 ? f22480v.a() : i5);
        Uri g5;
        this.f22484b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = W.X(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f22484b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", com.facebook.e.m());
        G7.G g6 = G7.G.a;
        String format = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{com.facebook.e.B()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
        bundle.putString("sdk", format);
        this.f22485c = dVar;
        if (Intrinsics.a(str, "share") && bundle.containsKey("media")) {
            this.f22490h = new e(this, str, bundle);
            return;
        }
        if (f.f22507a[zVar.ordinal()] == 1) {
            g5 = W.g(C2213N.k(), "oauth/authorize", bundle);
        } else {
            g5 = W.g(C2213N.b(), com.facebook.e.w() + "/dialog/" + str, bundle);
        }
        this.f22483a = g5.toString();
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f22495a;

        /* renamed from: b, reason: collision with root package name */
        private String f22496b;

        /* renamed from: c, reason: collision with root package name */
        private String f22497c;

        /* renamed from: d, reason: collision with root package name */
        private int f22498d;

        /* renamed from: e, reason: collision with root package name */
        private d f22499e;

        /* renamed from: f, reason: collision with root package name */
        private Bundle f22500f;

        /* renamed from: g, reason: collision with root package name */
        private AccessToken f22501g;

        public a(Context context, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "action");
            AccessToken.c cVar = AccessToken.f10947l;
            this.f22501g = cVar.e();
            if (!cVar.g()) {
                String J5 = W.J(context);
                if (J5 == null) {
                    throw new R1.j("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.f22496b = J5;
            }
            b(context, str, bundle);
        }

        private final void b(Context context, String str, Bundle bundle) {
            this.f22495a = context;
            this.f22497c = str;
            if (bundle != null) {
                this.f22500f = bundle;
            } else {
                this.f22500f = new Bundle();
            }
        }

        public b0 a() {
            AccessToken accessToken = this.f22501g;
            if (accessToken != null) {
                Bundle bundle = this.f22500f;
                if (bundle != null) {
                    bundle.putString("app_id", accessToken != null ? accessToken.O() : null);
                }
                Bundle bundle2 = this.f22500f;
                if (bundle2 != null) {
                    AccessToken accessToken2 = this.f22501g;
                    bundle2.putString("access_token", accessToken2 != null ? accessToken2.z() : null);
                }
            } else {
                Bundle bundle3 = this.f22500f;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.f22496b);
                }
            }
            b bVar = b0.f22480v;
            Context context = this.f22495a;
            if (context != null) {
                return bVar.d(context, this.f22497c, this.f22500f, this.f22498d, this.f22499e);
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String c() {
            return this.f22496b;
        }

        public final Context d() {
            return this.f22495a;
        }

        public final d e() {
            return this.f22499e;
        }

        public final Bundle f() {
            return this.f22500f;
        }

        public final int g() {
            return this.f22498d;
        }

        public final a h(d dVar) {
            this.f22499e = dVar;
            return this;
        }

        public a(Context context, String str, String str2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str2, "action");
            this.f22496b = X.n(str == null ? W.J(context) : str, "applicationId");
            b(context, str2, bundle);
        }
    }
}
