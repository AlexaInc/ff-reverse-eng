package k1;

/* renamed from: k1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C2378a implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private volatile java.lang.String f26149a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.String f26150b;

    /* renamed from: c, reason: collision with root package name */
    private volatile java.lang.String f26151c;

    /* renamed from: d, reason: collision with root package name */
    private volatile java.lang.Integer f26152d;

    /* renamed from: f, reason: collision with root package name */
    private final int f26154f;

    /* renamed from: h, reason: collision with root package name */
    private int f26156h;

    /* renamed from: i, reason: collision with root package name */
    private volatile long f26157i;

    /* renamed from: g, reason: collision with root package name */
    private volatile java.lang.Integer f26155g = 0;

    /* renamed from: e, reason: collision with root package name */
    private volatile java.lang.Integer f26153e = 0;

    public C2378a(java.lang.String str, int i9, int i10) {
        this.f26149a = str;
        this.f26156h = i9;
        this.f26154f = i10;
    }

    public static k1.C2378a b(java.lang.String str) {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            java.lang.String optString = jSONObject.optString("authToken");
            int optInt = jSONObject.optInt("mainPlatform");
            java.lang.String optString2 = jSONObject.optString("refreshToken");
            java.lang.String optString3 = jSONObject.optString("openId");
            int optInt2 = jSONObject.optInt("expiryTimestamp");
            int optInt3 = jSONObject.optInt("lastInspectTime");
            long optLong = jSONObject.optLong("refresh_expiry_time");
            k1.C2378a c2378a = new k1.C2378a(optString, jSONObject.optInt("login_platform", 0), optInt);
            c2378a.y(optString2, optString3, optInt2, optInt3);
            c2378a.z(jSONObject);
            c2378a.v(optLong);
            return c2378a;
        } catch (java.lang.Exception e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }

    public static k1.C2378a o(int i9, org.json.JSONObject jSONObject) {
        java.lang.String optString = jSONObject.optString("open_id", "");
        java.lang.String string = jSONObject.getString("access_token");
        int i10 = jSONObject.getInt("expiry_time");
        int optInt = jSONObject.optInt("platform");
        java.lang.String optString2 = jSONObject.optString("refresh_token");
        long optLong = jSONObject.optLong("refresh_expiry_time");
        k1.C2378a c2378a = new k1.C2378a(string, i9, optInt);
        c2378a.t(optString);
        c2378a.w(optString2);
        c2378a.z(jSONObject);
        c2378a.q(i10);
        c2378a.r(com.beetalk.sdk.helper.t.o());
        c2378a.v(optLong);
        return c2378a;
    }

    public static java.lang.String x(k1.C2378a c2378a) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put("authToken", c2378a.f26149a);
            jSONObject.put("expiryTimestamp", c2378a.f26152d);
            jSONObject.put("refreshToken", c2378a.f26150b != null ? c2378a.f26150b : "");
            jSONObject.put("openId", c2378a.f26151c != null ? c2378a.f26151c : "");
            jSONObject.put("lastInspectTime", c2378a.f26153e);
            jSONObject.put("mainPlatform", c2378a.f26154f);
            jSONObject.put("main_active_platform", c2378a.f26155g);
            jSONObject.put("login_platform", c2378a.f26156h);
            jSONObject.put("refresh_expiry_time", c2378a.f26157i);
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
        }
        return jSONObject.toString();
    }

    private void y(java.lang.String str, java.lang.String str2, int i9, int i10) {
        this.f26150b = str;
        this.f26151c = str2;
        this.f26152d = java.lang.Integer.valueOf(i9);
        this.f26153e = java.lang.Integer.valueOf(i10);
    }

    public k1.C2378a a(org.json.JSONObject jSONObject) {
        k1.C2378a c2378a = new k1.C2378a(this.f26149a, this.f26156h, jSONObject.optInt("platform"));
        c2378a.q(jSONObject.optInt("expiry_time"));
        c2378a.z(jSONObject);
        c2378a.w(l());
        c2378a.t(jSONObject.optString("open_id"));
        c2378a.r(com.beetalk.sdk.helper.t.o());
        c2378a.v(k());
        return c2378a;
    }

    public synchronized java.lang.String c() {
        return this.f26149a;
    }

    public synchronized int d() {
        return this.f26152d.intValue();
    }

    public synchronized int e() {
        return this.f26153e.intValue();
    }

    public int f() {
        return this.f26156h;
    }

    public int g() {
        return this.f26154f;
    }

    public synchronized java.lang.String h() {
        return this.f26151c;
    }

    public int i() {
        return this.f26154f;
    }

    public java.lang.Integer j() {
        return this.f26155g;
    }

    public long k() {
        return this.f26157i;
    }

    public synchronized java.lang.String l() {
        return this.f26150b;
    }

    public synchronized boolean m() {
        boolean z9;
        if (!com.beetalk.sdk.helper.t.t(this.f26149a) && !com.beetalk.sdk.helper.t.t(this.f26151c)) {
            z9 = this.f26152d != null;
        }
        return z9;
    }

    public boolean n() {
        return this.f26157i > 0 && this.f26157i < ((long) com.beetalk.sdk.helper.t.o());
    }

    public synchronized void p(java.lang.String str) {
        this.f26149a = str;
    }

    public synchronized void q(int i9) {
        this.f26152d = java.lang.Integer.valueOf(i9);
    }

    public synchronized void r(int i9) {
        this.f26153e = java.lang.Integer.valueOf(i9);
    }

    public synchronized void s(int i9) {
        this.f26156h = i9;
    }

    public synchronized void t(java.lang.String str) {
        this.f26151c = str;
    }

    public synchronized void u(java.lang.Integer num) {
        this.f26155g = num;
    }

    public synchronized void v(long j9) {
        this.f26157i = j9;
    }

    public synchronized void w(java.lang.String str) {
        this.f26150b = str;
    }

    public synchronized k1.C2378a z(org.json.JSONObject jSONObject) {
        this.f26155g = java.lang.Integer.valueOf(jSONObject.optInt("main_active_platform", 0));
        return this;
    }
}
