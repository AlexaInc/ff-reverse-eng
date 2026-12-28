package m5;

/* renamed from: m5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2950c implements Z4.a {

    /* renamed from: b, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f28836b = e5.AbstractC1933b.EnumC0299b.f23542b;

    /* renamed from: a, reason: collision with root package name */
    private final b5.C0902b f28837a;

    public C2950c(byte[] bArr) {
        if (!f28836b.a()) {
            throw new java.security.GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f28837a = new b5.C0902b(bArr, true);
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        return this.f28837a.b(m5.p.c(12), bArr, bArr2);
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        return this.f28837a.a(java.util.Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
