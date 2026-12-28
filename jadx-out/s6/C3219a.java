package s6;

/* renamed from: s6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3219a {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f30664a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f30665b;

    /* renamed from: c, reason: collision with root package name */
    private final n6.C3019b f30666c;

    public C3219a(android.content.Context context, java.lang.String str) {
        this(context.getApplicationContext(), str, s6.AbstractC3221c.b());
    }

    private long b(java.lang.String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return java.lang.Long.valueOf(this.f30666c.a(this.f30664a, str)).longValue();
        } catch (java.lang.NumberFormatException unused) {
            return -1L;
        }
    }

    private java.lang.String c(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return this.f30666c.a(this.f30664a, str);
    }

    private java.lang.String d(long j9) {
        return this.f30666c.b(this.f30664a, java.lang.String.valueOf(j9));
    }

    private java.lang.String e(java.lang.String str) {
        return this.f30666c.b(this.f30664a, str);
    }

    public void a() {
        this.f30664a.getSharedPreferences(this.f30665b, 0).edit().clear().apply();
    }

    public s6.C3223e f() {
        android.content.SharedPreferences sharedPreferences = this.f30664a.getSharedPreferences(this.f30665b, 0);
        try {
            java.lang.String c9 = c(sharedPreferences.getString("accessToken", null));
            long b9 = b(sharedPreferences.getString("expiresIn", null));
            long b10 = b(sharedPreferences.getString("issuedClientTime", null));
            if (android.text.TextUtils.isEmpty(c9) || b9 == -1 || b10 == -1) {
                return null;
            }
            return new s6.C3223e(c9, b9, b10, (java.lang.String) y6.AbstractC3484c.a(c(sharedPreferences.getString("refreshToken", null)), ""));
        } catch (n6.C3018a e9) {
            a();
            throw e9;
        }
    }

    public void g(s6.C3223e c3223e) {
        this.f30664a.getSharedPreferences(this.f30665b, 0).edit().putString("accessToken", e(c3223e.a())).putString("expiresIn", d(c3223e.b())).putString("issuedClientTime", d(c3223e.c())).putString("refreshToken", e(c3223e.d())).apply();
    }

    public C3219a(android.content.Context context, java.lang.String str, n6.C3019b c3019b) {
        this.f30664a = context;
        this.f30665b = "com.linecorp.linesdk.accesstoken." + str;
        this.f30666c = c3019b;
    }
}
