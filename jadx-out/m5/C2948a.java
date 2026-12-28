package m5;

/* renamed from: m5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2948a implements m5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f28824d = e5.AbstractC1933b.EnumC0299b.f23542b;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.ThreadLocal f28825e = new m5.C2948a.C0353a();

    /* renamed from: a, reason: collision with root package name */
    private final javax.crypto.spec.SecretKeySpec f28826a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28827b;

    /* renamed from: c, reason: collision with root package name */
    private final int f28828c;

    /* renamed from: m5.a$a, reason: collision with other inner class name */
    class C0353a extends java.lang.ThreadLocal {
        C0353a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Cipher initialValue() {
            try {
                return (javax.crypto.Cipher) m5.i.f28865b.a("AES/CTR/NoPadding");
            } catch (java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    public C2948a(byte[] bArr, int i9) {
        if (!f28824d.a()) {
            throw new java.security.GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        m5.r.a(bArr.length);
        this.f28826a = new javax.crypto.spec.SecretKeySpec(bArr, "AES");
        int blockSize = ((javax.crypto.Cipher) f28825e.get()).getBlockSize();
        this.f28828c = blockSize;
        if (i9 < 12 || i9 > blockSize) {
            throw new java.security.GeneralSecurityException("invalid IV size");
        }
        this.f28827b = i9;
    }

    private void c(byte[] bArr, int i9, int i10, byte[] bArr2, int i11, byte[] bArr3, boolean z9) {
        javax.crypto.Cipher cipher = (javax.crypto.Cipher) f28825e.get();
        byte[] bArr4 = new byte[this.f28828c];
        java.lang.System.arraycopy(bArr3, 0, bArr4, 0, this.f28827b);
        javax.crypto.spec.IvParameterSpec ivParameterSpec = new javax.crypto.spec.IvParameterSpec(bArr4);
        if (z9) {
            cipher.init(1, this.f28826a, ivParameterSpec);
        } else {
            cipher.init(2, this.f28826a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i9, i10, bArr2, i11) != i10) {
            throw new java.security.GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // m5.l
    public byte[] a(byte[] bArr) {
        int length = bArr.length;
        int i9 = this.f28827b;
        if (length > com.google.protobuf.Reader.READ_DONE - i9) {
            throw new java.security.GeneralSecurityException("plaintext length can not exceed " + (com.google.protobuf.Reader.READ_DONE - this.f28827b));
        }
        byte[] bArr2 = new byte[bArr.length + i9];
        byte[] c9 = m5.p.c(i9);
        java.lang.System.arraycopy(c9, 0, bArr2, 0, this.f28827b);
        c(bArr, 0, bArr.length, bArr2, this.f28827b, c9, true);
        return bArr2;
    }

    @Override // m5.l
    public byte[] b(byte[] bArr) {
        int length = bArr.length;
        int i9 = this.f28827b;
        if (length < i9) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i9];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i9);
        int length2 = bArr.length;
        int i10 = this.f28827b;
        byte[] bArr3 = new byte[length2 - i10];
        c(bArr, i10, bArr.length - i10, bArr3, 0, bArr2, false);
        return bArr3;
    }
}
