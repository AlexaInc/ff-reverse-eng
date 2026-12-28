package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class m implements k5.InterfaceC2674a {

    /* renamed from: d, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f28876d = e5.AbstractC1933b.EnumC0299b.f23541a;

    /* renamed from: a, reason: collision with root package name */
    private final javax.crypto.SecretKey f28877a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f28878b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f28879c;

    public m(byte[] bArr) {
        m5.r.a(bArr.length);
        this.f28877a = new javax.crypto.spec.SecretKeySpec(bArr, "AES");
        b();
    }

    private void b() {
        javax.crypto.Cipher c9 = c();
        c9.init(1, this.f28877a);
        byte[] b9 = i5.AbstractC2106a.b(c9.doFinal(new byte[16]));
        this.f28878b = b9;
        this.f28879c = i5.AbstractC2106a.b(b9);
    }

    private static javax.crypto.Cipher c() {
        if (f28876d.a()) {
            return (javax.crypto.Cipher) m5.i.f28865b.a("AES/ECB/NoPadding");
        }
        throw new java.security.GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // k5.InterfaceC2674a
    public byte[] a(byte[] bArr, int i9) {
        if (i9 > 16) {
            throw new java.security.InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        javax.crypto.Cipher c9 = c();
        c9.init(1, this.f28877a);
        int max = java.lang.Math.max(1, (int) java.lang.Math.ceil(bArr.length / 16.0d));
        byte[] d9 = max * 16 == bArr.length ? m5.AbstractC2953f.d(bArr, (max - 1) * 16, this.f28878b, 0, 16) : m5.AbstractC2953f.e(i5.AbstractC2106a.a(java.util.Arrays.copyOfRange(bArr, (max - 1) * 16, bArr.length)), this.f28879c);
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < max - 1; i10++) {
            bArr2 = c9.doFinal(m5.AbstractC2953f.d(bArr2, 0, bArr, i10 * 16, 16));
        }
        return java.util.Arrays.copyOf(c9.doFinal(m5.AbstractC2953f.e(d9, bArr2)), i9);
    }
}
