package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class G extends a5.AbstractC0761b {

    /* renamed from: a, reason: collision with root package name */
    private final a5.I f6801a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f6802b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f6803c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f6804d;

    private G(a5.I i9, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f6801a = i9;
        this.f6802b = c3017b;
        this.f6803c = c3016a;
        this.f6804d = num;
    }

    public static a5.G a(a5.I.a aVar, n5.C3017b c3017b, java.lang.Integer num) {
        a5.I.a aVar2 = a5.I.a.f6809d;
        if (aVar != aVar2 && num == null) {
            throw new java.security.GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new java.security.GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (c3017b.b() == 32) {
            a5.I a9 = a5.I.a(aVar);
            return new a5.G(a9, c3017b, b(a9, num), num);
        }
        throw new java.security.GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c3017b.b());
    }

    private static n5.C3016a b(a5.I i9, java.lang.Integer num) {
        if (i9.b() == a5.I.a.f6809d) {
            return n5.C3016a.a(new byte[0]);
        }
        if (i9.b() == a5.I.a.f6808c) {
            return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (i9.b() == a5.I.a.f6807b) {
            return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new java.lang.IllegalStateException("Unknown Variant: " + i9.b());
    }
}
