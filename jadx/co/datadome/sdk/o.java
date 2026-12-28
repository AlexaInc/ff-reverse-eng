package co.datadome.sdk;

import Z7.B;
import Z7.D;
import Z7.w;
import Z7.z;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.TrafficStats;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import co.datadome.sdk.DataDomeSDK;
import co.datadome.sdk.JavascriptInterfaceDataDomeListener;
import co.datadome.sdk.w;
import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import com.google.gson.Gson;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import w0.C2433a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class o {
    public static final String DATADOME_COOKIE_PREFIX = "datadome=";
    public static final String HTTP_HEADER_ACCEPT = "Accept";
    public static final String HTTP_HEADER_COOKIE = "Cookie";
    public static final String HTTP_HEADER_SET_COOKIE = "Set-Cookie";

    /* renamed from: v, reason: collision with root package name */
    private static ConditionVariable f9443v = new ConditionVariable();

    /* renamed from: w, reason: collision with root package name */
    private static AtomicBoolean f9444w = new AtomicBoolean(false);

    /* renamed from: x, reason: collision with root package name */
    private static List f9445x = DesugarCollections.synchronizedList(new ArrayList());

    /* renamed from: y, reason: collision with root package name */
    private static AtomicBoolean f9446y = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    private Boolean f9447a;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f9448b;
    public Boolean bypassDataDomeAcceptHeader;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f9449c;

    /* renamed from: d, reason: collision with root package name */
    protected DataDomeSDK.BackBehaviour f9450d;

    /* renamed from: e, reason: collision with root package name */
    protected WeakReference f9451e;

    /* renamed from: f, reason: collision with root package name */
    protected WeakReference f9452f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9453g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9454h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9455i;

    /* renamed from: j, reason: collision with root package name */
    protected B f9456j;

    /* renamed from: k, reason: collision with root package name */
    protected DataDomeSDKListener f9457k;

    /* renamed from: l, reason: collision with root package name */
    protected DataDomeSDKManualIntegrationListener f9458l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f9459m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9460n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9461o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9462p;

    /* renamed from: q, reason: collision with root package name */
    private w.a f9463q;

    /* renamed from: r, reason: collision with root package name */
    private ArrayList f9464r;

    /* renamed from: s, reason: collision with root package name */
    private ExecutorService f9465s;

    /* renamed from: t, reason: collision with root package name */
    private Date f9466t;

    /* renamed from: u, reason: collision with root package name */
    private b f9467u;
    public String userAgent;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f9468a;

        a(w wVar) {
            this.f9468a = wVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            D i5;
            try {
                try {
                    Log.i("DataDome", "Logging events");
                    i5 = new z.a().e(1L, TimeUnit.SECONDS).b(new c(new Random().nextInt(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF))).c().a(new B.a().h(this.f9468a.a()).l("https://api-sdk.datadome.co/sdk/").b()).i();
                    try {
                    } catch (Throwable th) {
                        if (i5 != null) {
                            try {
                                i5.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                    o.f9446y.set(false);
                }
            } catch (Exception e5) {
                Log.e("DataDome", "Event Tracker", e5);
            }
            if (i5.e() == 200 && i5.a() != null) {
                Map map = (Map) new Gson().fromJson(i5.a().i(), Map.class);
                String str = (String) map.get("cookie");
                if (TextUtils.isEmpty(str)) {
                    StringBuilder sb = new StringBuilder("Send tracking payload failed\ncause: ");
                    sb.append(map.containsKey("body") ? (String) map.get("body") : "Unknown error");
                    Log.e("DataDome", sb.toString());
                } else {
                    o oVar = (o) o.this.f9452f.get();
                    if (oVar != null) {
                        Objects.requireNonNull(str);
                        oVar.t(str);
                    }
                    o.this.L();
                }
                i5.close();
            }
            i5.close();
            o.this.u(new Date());
            r.a("Failed sending tracking payload " + i5.a());
            r.a("Failed sending tracking payload with code " + i5.e());
            i5.close();
        }
    }

    class b extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        q f9470a;

        public b(q qVar) {
            this.f9470a = qVar;
        }

        private void a() {
            o.resetHandlingResponseInProgress();
            Intent intent = new Intent();
            intent.setAction("co.datadome.sdk.CAPTCHA_RESULT");
            intent.putExtra("captcha_result", 0);
            C2433a.b(((Application) o.this.f9451e.get()).getApplicationContext()).d(intent);
        }

        private void b(Context context, Intent intent) {
            o.this.v(false);
            String stringExtra = intent.getStringExtra("cookie");
            String stringExtra2 = intent.getStringExtra("captcha_url");
            Log.i("DataDome", "Did resolve captcha with cookie " + stringExtra);
            o.this.f9464r.clear();
            o.this.t(stringExtra);
            q qVar = this.f9470a;
            if (qVar != null) {
                qVar.onCaptchaDismissed();
                this.f9470a.onCaptchaSuccess();
            }
            o.this.logEvent(DataDomeSDK.a.CAPTCHA_SUCCESS.a("sdk"));
            r.a("captcha succeed with url " + stringExtra2);
            if (o.this.f9447a.booleanValue()) {
                a();
            }
            o.this.B(false);
        }

        private void c() {
            q qVar = this.f9470a;
            if (qVar != null) {
                qVar.onCaptchaLoaded();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("captcha_result", 0);
            if (intExtra == -1) {
                b(context, intent);
                o.this.f9460n = true;
                DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener = o.this.f9458l;
                if (dataDomeSDKManualIntegrationListener != null) {
                    dataDomeSDKManualIntegrationListener.onComplete(null);
                }
            } else if (intExtra == 1) {
                c();
                o.this.v(true);
            } else {
                if (this.f9470a != null && !o.this.f9460n) {
                    this.f9470a.onCaptchaDismissed();
                    this.f9470a.onCaptchaCancelled();
                }
                o oVar = o.this;
                if (oVar.f9458l != null && !oVar.f9460n) {
                    o.this.f9458l.onDismiss();
                }
                o.this.v(false);
                o.this.B(false);
                o.resetHandlingResponseInProgress();
                o.this.logEvent(DataDomeSDK.a.CAPTCHA_FAILURE.a("sdk"));
                r.a("onReceive ->  captcha dismissed");
            }
            if (intExtra == -1 || intExtra == 0) {
                o oVar2 = o.this;
                oVar2.f9449c = Boolean.valueOf(oVar2.f9460n);
                o.M();
            }
        }
    }

    private static class c implements Z7.w {

        /* renamed from: a, reason: collision with root package name */
        int f9472a;

        c(int i5) {
            this.f9472a = i5;
            if (i5 > 0) {
                TrafficStats.setThreadStatsTag(i5);
            }
        }

        public D intercept(w.a aVar) {
            int i5 = this.f9472a;
            if (i5 > 0) {
                TrafficStats.setThreadStatsTag(i5);
            }
            return aVar.b(aVar.request());
        }
    }

    public o() {
        Boolean bool = Boolean.FALSE;
        this.f9447a = bool;
        this.f9448b = bool;
        this.f9449c = bool;
        this.bypassDataDomeAcceptHeader = bool;
        this.f9450d = DataDomeSDK.BackBehaviour.GO_BACKGROUND;
        this.f9451e = new WeakReference(null);
        this.f9452f = new WeakReference(this);
        this.f9454h = "";
        this.f9455i = "";
        new ArrayList();
        this.f9459m = false;
        this.f9460n = false;
        this.f9461o = false;
        this.f9462p = null;
        this.f9463q = w.a.OKHTTP;
        this.f9464r = new ArrayList();
        this.f9465s = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final String str) {
        ArrayList arrayList;
        Application application = (Application) this.f9451e.get();
        if (application == null || application.getBaseContext() == null) {
            Log.e("DataDome", "Failed to display a DataDome CAPTCHA due to an unexpected null application context. A non-null application instance must be provided when the SDK is initialized.");
            if (this.f9457k != null) {
                logEvent(DataDomeSDK.a.NULL_CONTEXT.a("sdk"));
                this.f9457k.onError(504, "Empty application context.");
                return;
            }
            return;
        }
        final Context applicationContext = application.getApplicationContext();
        String i5 = i();
        if (this.f9447a.booleanValue()) {
            WebView webView = new WebView(application);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.loadUrl(str);
            r.a("loading device check url " + str);
            webView.addJavascriptInterface(new JavascriptInterfaceDataDomeListener(new JavascriptInterfaceDataDomeListener.DataDomeJavascriptInterfaceListener() { // from class: co.datadome.sdk.n
                @Override // co.datadome.sdk.JavascriptInterfaceDataDomeListener.DataDomeJavascriptInterfaceListener
                public final void onCaptchaSuccess(String str2) {
                    o.this.n(applicationContext, str, str2);
                }
            }), "android");
            return;
        }
        Intent intent = new Intent();
        intent.setClass(applicationContext, CaptchaActivity.class);
        intent.addFlags(276824064);
        intent.putExtra("cookie", i5);
        intent.putExtra("captcha_url", str);
        intent.putExtra("backBehaviour", this.f9450d);
        intent.putExtra("is_response_type_hard_block", this.f9448b);
        if (this.f9461o && (arrayList = this.f9464r) != null && arrayList.size() > 0) {
            intent.putStringArrayListExtra("cookieHeaders", this.f9464r);
            intent.putExtra("isSfcc", this.f9461o);
        }
        intent.putExtra("responsePageLanguage", this.f9462p);
        IntentFilter intentFilter = new IntentFilter("co.datadome.sdk.CAPTCHA_RESULT");
        if (this.f9467u != null) {
            C2433a.b(applicationContext).e(this.f9467u);
        }
        this.f9467u = new b(this.f9457k);
        C2433a.b(applicationContext).c(this.f9467u, intentFilter);
        applicationContext.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(boolean z5) {
        this.f9447a = Boolean.valueOf(z5);
    }

    private void G(String str) {
        try {
            J(str);
        } catch (Exception e5) {
            Log.e("DataDome", "Load Captcha View", e5);
            DataDomeSDKListener dataDomeSDKListener = this.f9457k;
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onError(505, "Can't start Captcha web view");
            }
        }
    }

    private void J(final String str) {
        if (this.f9459m) {
            Log.i("DataDome", "Captcha already displayed");
        } else {
            v(true);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: co.datadome.sdk.l
                @Override // java.lang.Runnable
                public final void run() {
                    o.this.A(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        u(new Date());
        f9445x.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M() {
        f9443v.open();
    }

    private Boolean N() {
        return Boolean.valueOf(!f9446y.get() && (this.f9466t == null || (new Date().getTime() - this.f9466t.getTime() > 10000 && f9445x.size() >= 5)));
    }

    private DataDomeSDK.ResponseType e(int i5) {
        this.f9448b = Boolean.FALSE;
        int i6 = i5 & Utils.MAX_STRENGTH_VALUE;
        if (i6 == 1) {
            return DataDomeSDK.ResponseType.BLOCK;
        }
        if (i6 != 2) {
            return i6 != 3 ? i6 != 4 ? DataDomeSDK.ResponseType.TRAP : DataDomeSDK.ResponseType.REDIRECT : DataDomeSDK.ResponseType.DEVICE_CHECK;
        }
        DataDomeSDK.ResponseType responseType = DataDomeSDK.ResponseType.HARD_BLOCK;
        this.f9448b = Boolean.TRUE;
        return responseType;
    }

    private Boolean f(int i5, Map map) {
        String j5 = j(map);
        r.a("X-DD-B header: " + j5);
        if (j5 != null) {
            try {
                if (x(Integer.parseInt(j5)).booleanValue()) {
                    B(true);
                    r.a("Receiving a fast mode device check response");
                }
            } catch (Exception e5) {
                Log.e("DataDome", "Failed to convert x-dd-b header to integer " + e5.getLocalizedMessage());
            }
        }
        return Boolean.valueOf((i5 == 403 || i5 == 401) && !DataDomeUtils.isNullOrEmpty(j5).booleanValue());
    }

    public static Boolean isHandlingResponseInProgress() {
        return Boolean.valueOf(f9444w.get());
    }

    private void k(int i5, String str) {
        DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener = this.f9458l;
        if (dataDomeSDKManualIntegrationListener != null) {
            dataDomeSDKManualIntegrationListener.onError(Integer.valueOf(i5), "Not captcha's url found");
            f9444w.set(false);
        }
    }

    private void l(D d5, p pVar) {
        Log.i("DataDome", "Handling the blocked response");
        DataDomeSDKListener dataDomeSDKListener = this.f9457k;
        if (dataDomeSDKListener != null) {
            dataDomeSDKListener.onHangOnRequest(d5.e());
        }
        try {
            r.a("Blocked response: " + pVar.b() + "\nFor request " + d5.x().k());
            String string = new JSONObject(pVar.b()).getString("url");
            StringBuilder sb = new StringBuilder();
            sb.append("blocked captcha url: ");
            sb.append(string);
            r.a(sb.toString());
            if (DataDomeUtils.isNullOrEmpty(string).booleanValue()) {
                DataDomeSDKListener dataDomeSDKListener2 = this.f9457k;
                if (dataDomeSDKListener2 != null) {
                    dataDomeSDKListener2.onError(504, "Not captcha's url found");
                    return;
                }
                return;
            }
            DataDomeSDKListener dataDomeSDKListener3 = this.f9457k;
            if (dataDomeSDKListener3 != null) {
                dataDomeSDKListener3.willDisplayCaptcha();
            }
            G(string);
            f9443v.close();
            f9443v.block();
        } catch (JSONException e5) {
            Log.e("DataDome", "Blocked Response Handling", e5);
            DataDomeSDKListener dataDomeSDKListener4 = this.f9457k;
            if (dataDomeSDKListener4 != null) {
                dataDomeSDKListener4.onError(503, "Problem parsing json");
            }
        }
    }

    private void m(D d5, Map map) {
        Log.i("DataDome", "Handling Salesforce blocked response");
        DataDomeSDKListener dataDomeSDKListener = this.f9457k;
        if (dataDomeSDKListener != null) {
            dataDomeSDKListener.onHangOnRequest(d5.e());
        }
        String h5 = d5.h("location");
        if (h5 == null) {
            DataDomeSDKListener dataDomeSDKListener2 = this.f9457k;
            if (dataDomeSDKListener2 != null) {
                dataDomeSDKListener2.onError(504, "Not captcha's url found");
                return;
            }
            return;
        }
        DataDomeSDKListener dataDomeSDKListener3 = this.f9457k;
        if (dataDomeSDKListener3 != null) {
            dataDomeSDKListener3.willDisplayCaptcha();
        }
        r.a("Retrieved challenge URL: " + h5 + "\nFor request " + d5.x().k());
        Iterator it = d5.l("set-cookie").iterator();
        while (it.hasNext()) {
            this.f9464r.add(DataDomeUtils.getCookieValueName((String) it.next()));
        }
        String str = (String) map.get("dwsid");
        if (!TextUtils.isEmpty(str)) {
            this.f9464r.add("dwsid=" + str);
        }
        G(h5);
        f9443v.close();
        f9443v.block();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Context context, String str, String str2) {
        r.a("Fast mode device-check passed and got cookie: " + str2);
        if (str2.isEmpty() || !str2.startsWith(DATADOME_COOKIE_PREFIX)) {
            return;
        }
        r.a("got new cookie from device check: " + str2);
        IntentFilter intentFilter = new IntentFilter("co.datadome.sdk.CAPTCHA_RESULT");
        this.f9467u = new b(this.f9457k);
        C2433a.b(context).c(this.f9467u, intentFilter);
        Intent intent = new Intent();
        intent.setAction("co.datadome.sdk.CAPTCHA_RESULT");
        intent.putExtra("captcha_result", -1);
        intent.putExtra("cookie", str2);
        intent.putExtra("captcha_url", str);
        C2433a.b(context).d(intent);
    }

    public static void resetHandlingResponseInProgress() {
        f9444w.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(Date date) {
        this.f9466t = date;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(boolean z5) {
        this.f9459m = z5;
    }

    private Boolean x(int i5) {
        DataDomeSDK.ResponseType e5 = e(i5);
        DataDomeSDK.ResponseType responseType = DataDomeSDK.ResponseType.DEVICE_CHECK;
        if (!e5.equals(responseType)) {
            return Boolean.FALSE;
        }
        r.a("Response type " + responseType);
        return Boolean.valueOf(((i5 >> 8) & 1) == 1);
    }

    protected void E() {
        if (N().booleanValue()) {
            f9446y.set(true);
            this.f9465s.execute(new a(new w(this.f9457k, this.f9451e, new x(i(), this.f9454h, this.f9455i, this.f9453g, this.userAgent, f9445x), this.f9463q)));
        }
    }

    protected D d(D d5, Map map, String str, Z7.e eVar) {
        logEvent(DataDomeSDK.a.RESPONSE_VALIDATION.a("sdk"));
        boolean booleanValue = g(d5).booleanValue();
        this.f9461o = booleanValue;
        if (booleanValue && !this.bypassDataDomeAcceptHeader.booleanValue()) {
            Log.e("DataDome", "bypassDataDomeAcceptHeader argument is not enabled is datadome sdk instance");
        }
        q(w.a.OKHTTP);
        if (!f(d5.e(), map).booleanValue() && !this.f9461o) {
            DataDomeSDKListener dataDomeSDKListener = this.f9457k;
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onDataDomeResponse(d5.e(), str);
            }
            E();
            return d5;
        }
        Log.i("DataDome", "Blocked request by DataDome");
        p pVar = new p(eVar.clone(), map, str);
        synchronized (f9443v) {
            try {
                try {
                    Log.i("DataDome", "Validating the response");
                    this.f9460n = false;
                    if (f9444w.get()) {
                        Log.i("DataDome", "Validating another response already");
                        f9443v.wait();
                    } else {
                        f9444w.set(true);
                        if (this.f9461o) {
                            m(d5, map);
                        } else {
                            l(d5, pVar);
                        }
                    }
                    if (!this.f9449c.booleanValue()) {
                        return d5;
                    }
                    D i5 = pVar.a().i();
                    r.a("Retried failed request " + pVar.a().request().k() + " finished with code: " + i5.e());
                    return i5;
                } catch (Exception e5) {
                    Log.e("DataDome", "Response Handling", e5);
                    f9444w.set(false);
                    return d5;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Boolean g(D d5) {
        if (d5.e() != 302) {
            return Boolean.FALSE;
        }
        String h5 = d5.h("location");
        return (h5 == null || h5.isEmpty()) ? Boolean.FALSE : Boolean.valueOf(h5.toLowerCase(Locale.ROOT).contains("dduser-challenge"));
    }

    public List<DataDomeEvent> getCurrentEvents() {
        return f9445x;
    }

    public B getRequest() {
        return this.f9456j;
    }

    protected String i() {
        return DataDomeUtils.parseCookieValue(y());
    }

    protected String j(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            if (((String) entry.getKey()).equalsIgnoreCase("X-DD-B") || ((String) entry.getKey()).equalsIgnoreCase("X-SF-CC-X-dd-b")) {
                return (String) entry.getValue();
            }
        }
        return null;
    }

    public void logEvent(DataDomeEvent dataDomeEvent) {
        if (f9445x.size() < 80) {
            try {
                f9445x.add(dataDomeEvent);
            } catch (Exception unused) {
            }
        }
    }

    protected void q(w.a aVar) {
        this.f9463q = aVar;
    }

    protected void r(Boolean bool) {
        r.f9476a.set(bool.booleanValue());
    }

    protected void s(Integer num, Map map, int i5, String str) {
        j(map);
        if (!f(i5, map).booleanValue()) {
            DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener = this.f9458l;
            if (dataDomeSDKManualIntegrationListener != null) {
                dataDomeSDKManualIntegrationListener.onDismiss();
            }
            E();
            return;
        }
        Log.i("DataDome", "Blocked request by DataDome");
        try {
            if (f9444w.get()) {
                DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener2 = this.f9458l;
                if (dataDomeSDKManualIntegrationListener2 != null) {
                    dataDomeSDKManualIntegrationListener2.onRequestInProgress(num);
                    return;
                }
                return;
            }
            f9444w.set(true);
            try {
                String string = new JSONObject(str).getString("url");
                if (DataDomeUtils.isNullOrEmpty(string).booleanValue()) {
                    k(num.intValue(), "Not captcha's url found");
                    return;
                }
                DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener3 = this.f9458l;
                if (dataDomeSDKManualIntegrationListener3 != null) {
                    dataDomeSDKManualIntegrationListener3.willDisplayCaptcha();
                }
                Log.i("DataDome", "Showing captcha");
                G(string);
                f9443v.close();
                f9443v.block();
                f9444w.set(false);
                DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener4 = this.f9458l;
                if (dataDomeSDKManualIntegrationListener4 != null) {
                    dataDomeSDKManualIntegrationListener4.onDismiss();
                }
            } catch (JSONException e5) {
                k(num.intValue(), "Problem parsing json");
                new Handler().postDelayed(new Runnable() { // from class: co.datadome.sdk.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.M();
                    }
                }, 500L);
                Log.e("DataDome", "Manual Response Handling", e5);
            }
        } catch (Exception e6) {
            k(num.intValue(), "Exception error: " + e6.getLocalizedMessage());
            Log.e("DataDome", "Manual Response Handling", e6);
        }
    }

    protected void t(String str) {
        Application application = (Application) this.f9451e.get();
        if (application == null || application.getBaseContext() == null) {
            Log.e("DataDome", "Failed to set a cookie value for DataDome due to an unexpected null application context. A non-null application instance must be provided when the SDK is initialized.");
            return;
        }
        u d5 = u.d(application, this.f9454h);
        if (!str.startsWith(DATADOME_COOKIE_PREFIX)) {
            str = DATADOME_COOKIE_PREFIX + str;
        }
        d5.g(str);
    }

    protected String y() {
        Application application = (Application) this.f9451e.get();
        if (application != null && application.getBaseContext() != null) {
            String h5 = u.d(application, this.f9454h).h();
            return (h5 == null || !h5.startsWith(DATADOME_COOKIE_PREFIX)) ? "" : h5;
        }
        if (this.f9457k != null) {
            logEvent(DataDomeSDK.a.NULL_CONTEXT.a("sdk"));
            this.f9457k.onError(504, "Empty application context.");
        }
        return "";
    }
}
