package k1;

import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: k1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1678a implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private volatile String f19573a;

    /* renamed from: b, reason: collision with root package name */
    private volatile String f19574b;

    /* renamed from: c, reason: collision with root package name */
    private volatile String f19575c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Integer f19576d;

    /* renamed from: f, reason: collision with root package name */
    private final int f19578f;

    /* renamed from: h, reason: collision with root package name */
    private int f19580h;

    /* renamed from: i, reason: collision with root package name */
    private volatile long f19581i;

    /* renamed from: g, reason: collision with root package name */
    private volatile Integer f19579g = 0;

    /* renamed from: e, reason: collision with root package name */
    private volatile Integer f19577e = 0;

    public C1678a(String str, int i5, int i6) {
        this.f19573a = str;
        this.f19580h = i5;
        this.f19578f = i6;
    }

    public static C1678a b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("authToken");
            int optInt = jSONObject.optInt("mainPlatform");
            String optString2 = jSONObject.optString("refreshToken");
            String optString3 = jSONObject.optString("openId");
            int optInt2 = jSONObject.optInt("expiryTimestamp");
            int optInt3 = jSONObject.optInt("lastInspectTime");
            long optLong = jSONObject.optLong("refresh_expiry_time");
            C1678a c1678a = new C1678a(optString, jSONObject.optInt("login_platform", 0), optInt);
            c1678a.y(optString2, optString3, optInt2, optInt3);
            c1678a.z(jSONObject);
            c1678a.v(optLong);
            return c1678a;
        } catch (Exception e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public static C1678a o(int i5, JSONObject jSONObject) {
        String optString = jSONObject.optString("open_id", "");
        String string = jSONObject.getString("access_token");
        int i6 = jSONObject.getInt("expiry_time");
        int optInt = jSONObject.optInt("platform");
        String optString2 = jSONObject.optString("refresh_token");
        long optLong = jSONObject.optLong("refresh_expiry_time");
        C1678a c1678a = new C1678a(string, i5, optInt);
        c1678a.t(optString);
        c1678a.w(optString2);
        c1678a.z(jSONObject);
        c1678a.q(i6);
        c1678a.r(t.o());
        c1678a.v(optLong);
        return c1678a;
    }

    public static String x(C1678a c1678a) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authToken", c1678a.f19573a);
            jSONObject.put("expiryTimestamp", c1678a.f19576d);
            jSONObject.put("refreshToken", c1678a.f19574b != null ? c1678a.f19574b : "");
            jSONObject.put("openId", c1678a.f19575c != null ? c1678a.f19575c : "");
            jSONObject.put("lastInspectTime", c1678a.f19577e);
            jSONObject.put("mainPlatform", c1678a.f19578f);
            jSONObject.put("main_active_platform", c1678a.f19579g);
            jSONObject.put("login_platform", c1678a.f19580h);
            jSONObject.put("refresh_expiry_time", c1678a.f19581i);
        } catch (JSONException e5) {
            C0713k.b(e5);
        }
        return jSONObject.toString();
    }

    private void y(String str, String str2, int i5, int i6) {
        this.f19574b = str;
        this.f19575c = str2;
        this.f19576d = Integer.valueOf(i5);
        this.f19577e = Integer.valueOf(i6);
    }

    public C1678a a(JSONObject jSONObject) {
        C1678a c1678a = new C1678a(this.f19573a, this.f19580h, jSONObject.optInt("platform"));
        c1678a.q(jSONObject.optInt("expiry_time"));
        c1678a.z(jSONObject);
        c1678a.w(l());
        c1678a.t(jSONObject.optString("open_id"));
        c1678a.r(t.o());
        c1678a.v(k());
        return c1678a;
    }

    public synchronized String c() {
        return this.f19573a;
    }

    public synchronized int d() {
        return this.f19576d.intValue();
    }

    public synchronized int e() {
        return this.f19577e.intValue();
    }

    public int f() {
        return this.f19580h;
    }

    public int g() {
        return this.f19578f;
    }

    public synchronized String h() {
        return this.f19575c;
    }

    public int i() {
        return this.f19578f;
    }

    public Integer j() {
        return this.f19579g;
    }

    public long k() {
        return this.f19581i;
    }

    public synchronized String l() {
        return this.f19574b;
    }

    public synchronized boolean m() {
        boolean z5;
        if (!t.t(this.f19573a) && !t.t(this.f19575c)) {
            z5 = this.f19576d != null;
        }
        return z5;
    }

    public boolean n() {
        return this.f19581i > 0 && this.f19581i < ((long) t.o());
    }

    public synchronized void p(String str) {
        this.f19573a = str;
    }

    public synchronized void q(int i5) {
        this.f19576d = Integer.valueOf(i5);
    }

    public synchronized void r(int i5) {
        this.f19577e = Integer.valueOf(i5);
    }

    public synchronized void s(int i5) {
        this.f19580h = i5;
    }

    public synchronized void t(String str) {
        this.f19575c = str;
    }

    public synchronized void u(Integer num) {
        this.f19579g = num;
    }

    public synchronized void v(long j5) {
        this.f19581i = j5;
    }

    public synchronized void w(String str) {
        this.f19574b = str;
    }

    public synchronized C1678a z(JSONObject jSONObject) {
        this.f19579g = Integer.valueOf(jSONObject.optInt("main_active_platform", 0));
        return this;
    }
}
