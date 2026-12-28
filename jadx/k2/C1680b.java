package k2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import j$.util.concurrent.ConcurrentHashMap;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import l2.C1978a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: k2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1680b {

    /* renamed from: a, reason: collision with root package name */
    private static C1680b f19626a;

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap f19627b;

    /* renamed from: c, reason: collision with root package name */
    private static C1978a f19628c;

    /* renamed from: k2.b$b, reason: collision with other inner class name */
    private static class C0230b extends BroadcastReceiver {
        private C0230b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CompletableFuture a5;
            try {
                JSONObject jSONObject = new JSONObject(intent.getStringExtra("returnPayload"));
                String string = jSONObject.getString("requestID");
                if (!C1680b.f19627b.containsKey(string) || (a5 = AbstractC1681c.a(C1680b.f19627b.remove(string))) == null) {
                    return;
                }
                a5.complete(C1680b.i(jSONObject, string));
            } catch (JSONException unused) {
            }
        }
    }

    private C1680b(Context context) {
        IntentFilter intentFilter = new IntentFilter("com.facebook.gamingservices.DAEMON_RESPONSE");
        HandlerThread handlerThread = new HandlerThread("com.facebook.gamingservices.DAEMON_RESPONSE_HANDLER");
        handlerThread.start();
        context.registerReceiver(new C0230b(), intentFilter, null, new Handler(handlerThread.getLooper()));
        f19627b = new ConcurrentHashMap();
        f19628c = C1978a.b(context);
    }

    private static com.facebook.h c(String str) {
        return d(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
    }

    static com.facebook.h d(FacebookRequestError facebookRequestError, String str) {
        f19628c.f(facebookRequestError, str);
        return new com.facebook.h(new GraphRequest(), null, facebookRequestError);
    }

    private static com.facebook.h e(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject("error");
        return optJSONObject != null ? d(new FacebookRequestError(optJSONObject.optInt("code"), optJSONObject.optString("type"), optJSONObject.optString("message")), str) : c(str);
    }

    private static com.facebook.h f(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONObject("success") != null) {
            f19628c.g(str);
            return new com.facebook.h(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONObject("success"));
        }
        if (jSONObject.optJSONArray("success") == null) {
            return c(str);
        }
        f19628c.g(str);
        return new com.facebook.h(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONArray("success"));
    }

    static synchronized C1680b g(Context context) {
        C1680b c1680b;
        synchronized (C1680b.class) {
            try {
                if (f19626a == null) {
                    f19626a = new C1680b(context);
                }
                c1680b = f19626a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1680b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.facebook.h i(JSONObject jSONObject, String str) {
        return !jSONObject.isNull("success") ? f(jSONObject, str) : !jSONObject.isNull("error") ? e(jSONObject, str) : c(str);
    }

    synchronized ConcurrentHashMap h() {
        return f19627b;
    }
}
