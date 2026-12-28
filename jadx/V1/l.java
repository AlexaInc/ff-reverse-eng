package V1;

import G7.G;
import R1.B;
import V1.l;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2204E;
import n2.C2207H;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final a f2978e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final String f2979f;

    /* renamed from: g, reason: collision with root package name */
    private static l f2980g;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f2981a;

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f2982b;

    /* renamed from: c, reason: collision with root package name */
    private Timer f2983c;

    /* renamed from: d, reason: collision with root package name */
    private String f2984d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(com.facebook.h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "it");
            C2207H.f22397e.b(B.f2210e, l.f2979f, "App index sent to FB!");
        }

        public final GraphRequest b(String str, AccessToken accessToken, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str3, "requestType");
            if (str == null) {
                return null;
            }
            GraphRequest.c cVar = GraphRequest.f11045n;
            G g5 = G.a;
            String format = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            GraphRequest A5 = cVar.A(accessToken, format, null, null);
            Bundle u5 = A5.u();
            if (u5 == null) {
                u5 = new Bundle();
            }
            u5.putString("tree", str);
            u5.putString("app_version", a2.g.d());
            u5.putString("platform", "android");
            u5.putString("request_type", str3);
            if (Intrinsics.a(str3, "app_indexing")) {
                u5.putString("device_session_id", e.g());
            }
            A5.H(u5);
            A5.D(new GraphRequest.b() { // from class: V1.k
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.h hVar) {
                    l.a.c(hVar);
                }
            });
            return A5;
        }

        private a() {
        }
    }

    private static final class b implements Callable {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2985a;

        public b(View view) {
            Intrinsics.checkNotNullParameter(view, "rootView");
            this.f2985a = new WeakReference(view);
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            View view = (View) this.f2985a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            view.draw(new Canvas(createBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
            return encodeToString;
        }
    }

    public static final class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Activity activity = (Activity) l.this.f2982b.get();
                View e5 = a2.g.e(activity);
                if (activity != null && e5 != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (e.h()) {
                        if (C2204E.b()) {
                            W1.e.a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(e5));
                        l.this.f2981a.post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception e6) {
                            Log.e(l.f2979f, "Failed to take screenshot.", e6);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(W1.f.d(e5));
                            jSONObject.put("view", jSONArray);
                        } catch (JSONException unused) {
                            Log.e(l.f2979f, "Failed to create JSONObject");
                        }
                        String jSONObject2 = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
                        l.this.j(jSONObject2);
                    }
                }
            } catch (Exception e7) {
                Log.e(l.f2979f, "UI Component tree indexing failure!", e7);
            }
        }
    }

    static {
        String canonicalName = l.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f2979f = canonicalName;
    }

    public l(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f2982b = new WeakReference(activity);
        this.f2984d = null;
        this.f2981a = new Handler(Looper.getMainLooper());
        f2980g = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(l lVar, TimerTask timerTask) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        Intrinsics.checkNotNullParameter(timerTask, "$indexingTask");
        try {
            Timer timer = lVar.f2983c;
            if (timer != null) {
                timer.cancel();
            }
            lVar.f2984d = null;
            Timer timer2 = new Timer();
            timer2.scheduleAtFixedRate(timerTask, 0L, 1000L);
            lVar.f2983c = timer2;
        } catch (Exception e5) {
            Log.e(f2979f, "Error scheduling indexing job", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final String str) {
        com.facebook.e.t().execute(new Runnable() { // from class: V1.j
            @Override // java.lang.Runnable
            public final void run() {
                l.k(str, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(String str, l lVar) {
        Intrinsics.checkNotNullParameter(str, "$tree");
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        String n02 = W.n0(str);
        AccessToken e5 = AccessToken.f10947l.e();
        if (n02 == null || !Intrinsics.a(n02, lVar.f2984d)) {
            lVar.g(f2978e.b(str, e5, com.facebook.e.m(), "app_indexing"), n02);
        }
    }

    public final void g(GraphRequest graphRequest, String str) {
        if (graphRequest == null) {
            return;
        }
        com.facebook.h k5 = graphRequest.k();
        try {
            JSONObject c5 = k5.c();
            if (c5 != null) {
                if (Intrinsics.a("true", c5.optString("success"))) {
                    C2207H.f22397e.b(B.f2210e, f2979f, "Successfully send UI component tree to server");
                    this.f2984d = str;
                }
                if (c5.has("is_app_indexing_enabled")) {
                    e.n(c5.getBoolean("is_app_indexing_enabled"));
                    return;
                }
                return;
            }
            Log.e(f2979f, "Error sending UI component tree to Facebook: " + k5.b());
        } catch (JSONException e5) {
            Log.e(f2979f, "Error decoding server response.", e5);
        }
    }

    public final void h() {
        final c cVar = new c();
        try {
            com.facebook.e.t().execute(new Runnable() { // from class: V1.i
                @Override // java.lang.Runnable
                public final void run() {
                    l.i(l.this, cVar);
                }
            });
        } catch (RejectedExecutionException e5) {
            Log.e(f2979f, "Error scheduling indexing job", e5);
        }
    }

    public final void l() {
        if (((Activity) this.f2982b.get()) == null) {
            return;
        }
        try {
            Timer timer = this.f2983c;
            if (timer != null) {
                timer.cancel();
            }
            this.f2983c = null;
        } catch (Exception e5) {
            Log.e(f2979f, "Error unscheduling indexing job", e5);
        }
    }
}
