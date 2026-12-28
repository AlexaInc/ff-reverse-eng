package w5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final G5.a f31938a = new I5.d().j(w5.C3369a.f31889a).i();

    static w5.j a(java.lang.String str) {
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        return b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static w5.j b(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9) {
        return new w5.C3370b(str, str2, i(str3), str4, j9);
    }

    private static java.lang.String i(java.lang.String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    public abstract java.lang.String c();

    public abstract java.lang.String d();

    public abstract java.lang.String e();

    public abstract long f();

    public abstract java.lang.String g();

    public x5.F.e.d.AbstractC0421e h() {
        return x5.F.e.d.AbstractC0421e.a().d(x5.F.e.d.AbstractC0421e.b.a().c(g()).b(e()).a()).b(c()).c(d()).e(f()).a();
    }
}
