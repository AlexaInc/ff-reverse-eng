package u6;

/* renamed from: u6.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3328b implements u6.c {

    /* renamed from: a, reason: collision with root package name */
    private final u6.d f30993a = new u6.d();

    @Override // u6.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public org.json.JSONObject a(java.io.InputStream inputStream) {
        try {
            return new org.json.JSONObject(this.f30993a.a(inputStream));
        } catch (org.json.JSONException e9) {
            throw new java.io.IOException(e9);
        }
    }
}
