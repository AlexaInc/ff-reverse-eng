package c5;

/* renamed from: c5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0979a implements Z4.a {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.ThreadLocal f12387b = new c5.C0979a.C0215a();

    /* renamed from: a, reason: collision with root package name */
    private final javax.crypto.SecretKey f12388a;

    /* renamed from: c5.a$a, reason: collision with other inner class name */
    class C0215a extends java.lang.ThreadLocal {
        C0215a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Cipher initialValue() {
            try {
                return (javax.crypto.Cipher) m5.i.f28865b.a("AES/GCM-SIV/NoPadding");
            } catch (java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    public C0979a(byte[] bArr) {
        m5.r.a(bArr.length);
        this.f12388a = new javax.crypto.spec.SecretKeySpec(bArr, "AES");
    }

    private static java.security.spec.AlgorithmParameterSpec c(byte[] bArr) {
        return d(bArr, 0, bArr.length);
    }

    private static java.security.spec.AlgorithmParameterSpec d(byte[] bArr, int i9, int i10) {
        try {
            java.lang.Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new javax.crypto.spec.GCMParameterSpec(128, bArr, i9, i10);
        } catch (java.lang.ClassNotFoundException unused) {
            if (m5.q.b()) {
                return new javax.crypto.spec.IvParameterSpec(bArr, i9, i10);
            }
            throw new java.security.GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] c9 = m5.p.c(12);
        java.lang.System.arraycopy(c9, 0, bArr3, 0, 12);
        java.security.spec.AlgorithmParameterSpec c10 = c(c9);
        java.lang.ThreadLocal threadLocal = f12387b;
        ((javax.crypto.Cipher) threadLocal.get()).init(1, this.f12388a, c10);
        if (bArr2 != null && bArr2.length != 0) {
            ((javax.crypto.Cipher) threadLocal.get()).updateAAD(bArr2);
        }
        int doFinal = ((javax.crypto.Cipher) threadLocal.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (doFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new java.security.GeneralSecurityException(java.lang.String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, java.lang.Integer.valueOf(doFinal - bArr.length)));
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        java.security.spec.AlgorithmParameterSpec d9 = d(bArr, 0, 12);
        java.lang.ThreadLocal threadLocal = f12387b;
        ((javax.crypto.Cipher) threadLocal.get()).init(2, this.f12388a, d9);
        if (bArr2 != null && bArr2.length != 0) {
            ((javax.crypto.Cipher) threadLocal.get()).updateAAD(bArr2);
        }
        return ((javax.crypto.Cipher) threadLocal.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
