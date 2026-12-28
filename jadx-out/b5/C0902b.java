package b5;

/* renamed from: b5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0902b {

    /* renamed from: c, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f12035c = e5.AbstractC1933b.EnumC0299b.f23542b;

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.ThreadLocal f12036d = new b5.C0902b.a();

    /* renamed from: a, reason: collision with root package name */
    private final javax.crypto.SecretKey f12037a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12038b;

    /* renamed from: b5.b$a */
    class a extends java.lang.ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Cipher initialValue() {
            try {
                return (javax.crypto.Cipher) m5.i.f28865b.a("AES/GCM/NoPadding");
            } catch (java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    public C0902b(byte[] bArr, boolean z9) {
        if (!f12035c.a()) {
            throw new java.security.GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        m5.r.a(bArr.length);
        this.f12037a = new javax.crypto.spec.SecretKeySpec(bArr, "AES");
        this.f12038b = z9;
    }

    private static java.security.spec.AlgorithmParameterSpec c(byte[] bArr) {
        return d(bArr, 0, bArr.length);
    }

    private static java.security.spec.AlgorithmParameterSpec d(byte[] bArr, int i9, int i10) {
        return (!m5.q.b() || m5.q.a() > 19) ? new javax.crypto.spec.GCMParameterSpec(128, bArr, i9, i10) : new javax.crypto.spec.IvParameterSpec(bArr, i9, i10);
    }

    public byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length != 12) {
            throw new java.security.GeneralSecurityException("iv is wrong size");
        }
        boolean z9 = this.f12038b;
        if (bArr2.length < (z9 ? 28 : 16)) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        if (z9 && !java.nio.ByteBuffer.wrap(bArr).equals(java.nio.ByteBuffer.wrap(bArr2, 0, 12))) {
            throw new java.security.GeneralSecurityException("iv does not match prepended iv");
        }
        java.security.spec.AlgorithmParameterSpec c9 = c(bArr);
        java.lang.ThreadLocal threadLocal = f12036d;
        ((javax.crypto.Cipher) threadLocal.get()).init(2, this.f12037a, c9);
        if (bArr3 != null && bArr3.length != 0) {
            ((javax.crypto.Cipher) threadLocal.get()).updateAAD(bArr3);
        }
        boolean z10 = this.f12038b;
        return ((javax.crypto.Cipher) threadLocal.get()).doFinal(bArr2, z10 ? 12 : 0, z10 ? bArr2.length - 12 : bArr2.length);
    }

    public byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length != 12) {
            throw new java.security.GeneralSecurityException("iv is wrong size");
        }
        if (bArr2.length > 2147483619) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        boolean z9 = this.f12038b;
        byte[] bArr4 = new byte[z9 ? bArr2.length + 28 : bArr2.length + 16];
        if (z9) {
            java.lang.System.arraycopy(bArr, 0, bArr4, 0, 12);
        }
        java.security.spec.AlgorithmParameterSpec c9 = c(bArr);
        java.lang.ThreadLocal threadLocal = f12036d;
        ((javax.crypto.Cipher) threadLocal.get()).init(1, this.f12037a, c9);
        if (bArr3 != null && bArr3.length != 0) {
            ((javax.crypto.Cipher) threadLocal.get()).updateAAD(bArr3);
        }
        int doFinal = ((javax.crypto.Cipher) threadLocal.get()).doFinal(bArr2, 0, bArr2.length, bArr4, this.f12038b ? 12 : 0);
        if (doFinal == bArr2.length + 16) {
            return bArr4;
        }
        throw new java.security.GeneralSecurityException(java.lang.String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, java.lang.Integer.valueOf(doFinal - bArr2.length)));
    }
}
