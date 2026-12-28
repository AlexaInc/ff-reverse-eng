package m5;

/* renamed from: m5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2949b implements Z4.a {

    /* renamed from: e, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f28829e = e5.AbstractC1933b.EnumC0299b.f23541a;

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.ThreadLocal f28830f = new m5.C2949b.a();

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.ThreadLocal f28831g = new m5.C2949b.C0354b();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f28832a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f28833b;

    /* renamed from: c, reason: collision with root package name */
    private final javax.crypto.spec.SecretKeySpec f28834c;

    /* renamed from: d, reason: collision with root package name */
    private final int f28835d;

    /* renamed from: m5.b$a */
    class a extends java.lang.ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Cipher initialValue() {
            try {
                return (javax.crypto.Cipher) m5.i.f28865b.a("AES/ECB/NOPADDING");
            } catch (java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    /* renamed from: m5.b$b, reason: collision with other inner class name */
    class C0354b extends java.lang.ThreadLocal {
        C0354b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Cipher initialValue() {
            try {
                return (javax.crypto.Cipher) m5.i.f28865b.a("AES/CTR/NOPADDING");
            } catch (java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    public C2949b(byte[] bArr, int i9) {
        if (!f28829e.a()) {
            throw new java.security.GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i9 != 12 && i9 != 16) {
            throw new java.lang.IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f28835d = i9;
        m5.r.a(bArr.length);
        javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(bArr, "AES");
        this.f28834c = secretKeySpec;
        javax.crypto.Cipher cipher = (javax.crypto.Cipher) f28830f.get();
        cipher.init(1, secretKeySpec);
        byte[] c9 = c(cipher.doFinal(new byte[16]));
        this.f28832a = c9;
        this.f28833b = c(c9);
    }

    private static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i9 = 0;
        while (i9 < 15) {
            int i10 = i9 + 1;
            bArr2[i9] = (byte) (((bArr[i9] << 1) ^ ((bArr[i10] & 255) >>> 7)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            i9 = i10;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    private byte[] d(javax.crypto.Cipher cipher, int i9, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i9;
        if (i11 == 0) {
            return cipher.doFinal(f(bArr2, this.f28832a));
        }
        byte[] doFinal = cipher.doFinal(bArr2);
        int i12 = 0;
        while (i11 - i12 > 16) {
            for (int i13 = 0; i13 < 16; i13++) {
                doFinal[i13] = (byte) (doFinal[i13] ^ bArr[(i10 + i12) + i13]);
            }
            doFinal = cipher.doFinal(doFinal);
            i12 += 16;
        }
        return cipher.doFinal(f(doFinal, e(java.util.Arrays.copyOfRange(bArr, i12 + i10, i10 + i11))));
    }

    private byte[] e(byte[] bArr) {
        if (bArr.length == 16) {
            return f(bArr, this.f28832a);
        }
        byte[] copyOf = java.util.Arrays.copyOf(this.f28833b, 16);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            copyOf[i9] = (byte) (copyOf[i9] ^ bArr[i9]);
        }
        copyOf[bArr.length] = (byte) (copyOf[bArr.length] ^ 128);
        return copyOf;
    }

    private static byte[] f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
        }
        return bArr3;
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i9 = this.f28835d;
        if (length > 2147483631 - i9) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i9 + 16];
        byte[] c9 = m5.p.c(i9);
        java.lang.System.arraycopy(c9, 0, bArr3, 0, this.f28835d);
        javax.crypto.Cipher cipher = (javax.crypto.Cipher) f28830f.get();
        cipher.init(1, this.f28834c);
        byte[] d9 = d(cipher, 0, c9, 0, c9.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] d10 = d(cipher, 1, bArr4, 0, bArr4.length);
        javax.crypto.Cipher cipher2 = (javax.crypto.Cipher) f28831g.get();
        cipher2.init(1, this.f28834c, new javax.crypto.spec.IvParameterSpec(d9));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f28835d);
        byte[] d11 = d(cipher, 2, bArr3, this.f28835d, bArr.length);
        int length2 = bArr.length + this.f28835d;
        for (int i10 = 0; i10 < 16; i10++) {
            bArr3[length2 + i10] = (byte) ((d10[i10] ^ d9[i10]) ^ d11[i10]);
        }
        return bArr3;
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = (bArr.length - this.f28835d) - 16;
        if (length < 0) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        javax.crypto.Cipher cipher = (javax.crypto.Cipher) f28830f.get();
        cipher.init(1, this.f28834c);
        byte[] d9 = d(cipher, 0, bArr, 0, this.f28835d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] d10 = d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] d11 = d(cipher, 2, bArr, this.f28835d, length);
        int length2 = bArr.length - 16;
        byte b9 = 0;
        for (int i9 = 0; i9 < 16; i9++) {
            b9 = (byte) (b9 | (((bArr[length2 + i9] ^ d10[i9]) ^ d9[i9]) ^ d11[i9]));
        }
        if (b9 != 0) {
            throw new javax.crypto.AEADBadTagException("tag mismatch");
        }
        javax.crypto.Cipher cipher2 = (javax.crypto.Cipher) f28831g.get();
        cipher2.init(1, this.f28834c, new javax.crypto.spec.IvParameterSpec(d9));
        return cipher2.doFinal(bArr, this.f28835d, length);
    }
}
