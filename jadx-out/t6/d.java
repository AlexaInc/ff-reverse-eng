package t6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d implements u6.c {

    /* renamed from: a, reason: collision with root package name */
    private final u6.C3328b f30836a;

    public d() {
        this(new u6.C3328b());
    }

    @Override // u6.c
    public java.lang.Object a(java.io.InputStream inputStream) {
        try {
            return b(this.f30836a.a(inputStream));
        } catch (org.json.JSONException e9) {
            throw new java.io.IOException(e9);
        }
    }

    protected abstract java.lang.Object b(org.json.JSONObject jSONObject);

    d(u6.C3328b c3328b) {
        this.f30836a = c3328b;
    }
}
