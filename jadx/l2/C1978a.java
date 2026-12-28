package l2;

import S1.F;
import android.content.Context;
import android.os.Bundle;
import com.facebook.FacebookRequestError;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap;
import org.json.JSONObject;

/* renamed from: l2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1978a {

    /* renamed from: f, reason: collision with root package name */
    private static C1978a f20658f;

    /* renamed from: a, reason: collision with root package name */
    private final F f20659a;

    /* renamed from: b, reason: collision with root package name */
    private String f20660b = null;

    /* renamed from: c, reason: collision with root package name */
    private String f20661c = null;

    /* renamed from: d, reason: collision with root package name */
    private String f20662d = null;

    /* renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap f20663e = new ConcurrentHashMap();

    private C1978a(Context context) {
        this.f20659a = new F(context);
    }

    private Bundle a() {
        Bundle bundle = new Bundle();
        String str = this.f20660b;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = this.f20662d;
        if (str2 != null) {
            bundle.putString("session_id", str2);
        }
        return bundle;
    }

    public static synchronized C1978a b(Context context) {
        C1978a c1978a;
        synchronized (C1978a.class) {
            try {
                if (f20658f == null) {
                    f20658f = new C1978a(context);
                }
                c1978a = f20658f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1978a;
    }

    private Bundle c(String str) {
        Bundle a5 = a();
        if (str != null) {
            String str2 = (String) ConcurrentMap.-EL.getOrDefault(this.f20663e, str, (Object) null);
            a5.putString("request_id", str);
            if (str2 != null) {
                a5.putString("function_type", str2);
                this.f20663e.remove(str);
            }
        }
        return a5;
    }

    private Bundle d(String str, String str2) {
        Bundle a5 = a();
        a5.putString("request_id", str);
        a5.putString("function_type", str2);
        return a5;
    }

    public void e(String str, String str2, JSONObject jSONObject) {
        Bundle d5 = d(str2, str);
        d5.putString("payload", jSONObject.toString());
        this.f20659a.g("cloud_games_preparing_request", d5);
    }

    public void f(FacebookRequestError facebookRequestError, String str) {
        Bundle c5 = c(str);
        c5.putString("error_code", Integer.toString(facebookRequestError.l()));
        c5.putString("error_type", facebookRequestError.n());
        c5.putString("error_message", facebookRequestError.m());
        this.f20659a.g("cloud_games_sending_error_response", c5);
    }

    public void g(String str) {
        this.f20659a.g("cloud_games_sending_success_response", c(str));
    }

    public void h(String str, String str2, JSONObject jSONObject) {
        Bundle d5 = d(str2, str);
        this.f20663e.put(str2, str);
        d5.putString("payload", jSONObject.toString());
        this.f20659a.g("cloud_games_sent_request", d5);
    }
}
