package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class y extends a5.AbstractC0761b {

    /* renamed from: a, reason: collision with root package name */
    private final a5.C0755A f6909a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f6910b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f6911c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f6912d;

    private y(a5.C0755A c0755a, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f6909a = c0755a;
        this.f6910b = c3017b;
        this.f6911c = c3016a;
        this.f6912d = num;
    }

    public static a5.y a(a5.C0755A.a aVar, n5.C3017b c3017b, java.lang.Integer num) {
        a5.C0755A.a aVar2 = a5.C0755A.a.f6788d;
        if (aVar != aVar2 && num == null) {
            throw new java.security.GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new java.security.GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c3017b.b() == 32) {
            a5.C0755A a9 = a5.C0755A.a(aVar);
            return new a5.y(a9, c3017b, b(a9, num), num);
        }
        throw new java.security.GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c3017b.b());
    }

    private static n5.C3016a b(a5.C0755A c0755a, java.lang.Integer num) {
        if (c0755a.b() == a5.C0755A.a.f6788d) {
            return n5.C3016a.a(new byte[0]);
        }
        if (c0755a.b() == a5.C0755A.a.f6787c) {
            return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (c0755a.b() == a5.C0755A.a.f6786b) {
            return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new java.lang.IllegalStateException("Unknown Variant: " + c0755a.b());
    }
}
