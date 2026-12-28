package l4;

/* renamed from: l4.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2816o {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f28326a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f28327b;

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f28328c;

    C2816o(java.util.Map map, java.util.Map map2, G5.d dVar) {
        this.f28326a = map;
        this.f28327b = map2;
        this.f28328c = dVar;
    }

    public final byte[] a(java.lang.Object obj) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            new l4.C2795l(byteArrayOutputStream, this.f28326a, this.f28327b, this.f28328c).k(obj);
        } catch (java.io.IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
