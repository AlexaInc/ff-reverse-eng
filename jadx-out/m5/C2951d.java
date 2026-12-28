package m5;

/* renamed from: m5.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2951d implements Z4.e {

    /* renamed from: c, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f28838c = e5.AbstractC1933b.EnumC0299b.f23541a;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.Collection f28839d = java.util.Arrays.asList(64);

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f28840e = new byte[16];

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f28841f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    private final m5.m f28842a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f28843b;

    public C2951d(byte[] bArr) {
        if (!f28838c.a()) {
            throw new java.security.GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f28839d.contains(java.lang.Integer.valueOf(bArr.length))) {
            byte[] copyOfRange = java.util.Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f28843b = java.util.Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f28842a = new m5.m(copyOfRange);
        } else {
            throw new java.security.InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    private byte[] c(byte[]... bArr) {
        if (bArr.length == 0) {
            return this.f28842a.a(f28841f, 16);
        }
        byte[] a9 = this.f28842a.a(f28840e, 16);
        for (int i9 = 0; i9 < bArr.length - 1; i9++) {
            byte[] bArr2 = bArr[i9];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            a9 = m5.AbstractC2953f.e(i5.AbstractC2106a.b(a9), this.f28842a.a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.f28842a.a(bArr3.length >= 16 ? m5.AbstractC2953f.f(bArr3, a9) : m5.AbstractC2953f.e(i5.AbstractC2106a.a(bArr3), i5.AbstractC2106a.b(a9)), 16);
    }

    @Override // Z4.e
    public byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483631) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        javax.crypto.Cipher cipher = (javax.crypto.Cipher) m5.i.f28865b.a("AES/CTR/NoPadding");
        byte[] c9 = c(bArr2, bArr);
        byte[] bArr3 = (byte[]) c9.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(1, new javax.crypto.spec.SecretKeySpec(this.f28843b, "AES"), new javax.crypto.spec.IvParameterSpec(bArr3));
        return m5.AbstractC2953f.a(c9, cipher.doFinal(bArr));
    }

    @Override // Z4.e
    public byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 16) {
            throw new java.security.GeneralSecurityException("Ciphertext too short.");
        }
        javax.crypto.Cipher cipher = (javax.crypto.Cipher) m5.i.f28865b.a("AES/CTR/NoPadding");
        byte[] copyOfRange = java.util.Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) copyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(2, new javax.crypto.spec.SecretKeySpec(this.f28843b, "AES"), new javax.crypto.spec.IvParameterSpec(bArr3));
        byte[] copyOfRange2 = java.util.Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] doFinal = cipher.doFinal(copyOfRange2);
        if (copyOfRange2.length == 0 && doFinal == null && m5.q.b()) {
            doFinal = new byte[0];
        }
        if (m5.AbstractC2953f.b(copyOfRange, c(bArr2, doFinal))) {
            return doFinal;
        }
        throw new javax.crypto.AEADBadTagException("Integrity check failed.");
    }
}
