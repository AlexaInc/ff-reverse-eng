package n5;

/* renamed from: n5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3017b {

    /* renamed from: a, reason: collision with root package name */
    private final n5.C3016a f29675a;

    private C3017b(n5.C3016a c3016a) {
        this.f29675a = c3016a;
    }

    public static n5.C3017b a(byte[] bArr, Z4.y yVar) {
        if (yVar != null) {
            return new n5.C3017b(n5.C3016a.a(bArr));
        }
        throw new java.lang.NullPointerException("SecretKeyAccess required");
    }

    public int b() {
        return this.f29675a.c();
    }
}
