package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class S0 {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f26865a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f26866b;

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f26867c;

    S0(java.util.Map map, java.util.Map map2, G5.d dVar) {
        this.f26865a = map;
        this.f26866b = map2;
        this.f26867c = dVar;
    }

    public final byte[] a(java.lang.Object obj) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            new k4.P0(byteArrayOutputStream, this.f26865a, this.f26866b, this.f26867c).k(obj);
        } catch (java.io.IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
