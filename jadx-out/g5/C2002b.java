package g5;

/* renamed from: g5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2002b implements Z4.a {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f24204b = "b";

    /* renamed from: a, reason: collision with root package name */
    private final javax.crypto.SecretKey f24205a;

    C2002b(java.lang.String str, java.security.KeyStore keyStore) {
        javax.crypto.SecretKey secretKey = (javax.crypto.SecretKey) keyStore.getKey(str, null);
        this.f24205a = secretKey;
        if (secretKey != null) {
            return;
        }
        throw new java.security.InvalidKeyException("Keystore cannot load the key with ID: " + str);
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        javax.crypto.spec.GCMParameterSpec gCMParameterSpec = new javax.crypto.spec.GCMParameterSpec(128, bArr, 0, 12);
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f24205a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    private byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f24205a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        java.lang.System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }

    private static void e() {
        try {
            java.lang.Thread.sleep((int) (java.lang.Math.random() * 100.0d));
        } catch (java.lang.InterruptedException unused) {
        }
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            return d(bArr, bArr2);
        } catch (java.security.GeneralSecurityException | java.security.ProviderException e9) {
            android.util.Log.w(f24204b, "encountered a potentially transient KeyStore error, will wait and retry", e9);
            e();
            return d(bArr, bArr2);
        }
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        try {
            return c(bArr, bArr2);
        } catch (java.security.ProviderException e9) {
            e = e9;
            android.util.Log.w(f24204b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            e();
            return c(bArr, bArr2);
        } catch (javax.crypto.AEADBadTagException e10) {
            throw e10;
        } catch (java.security.GeneralSecurityException e11) {
            e = e11;
            android.util.Log.w(f24204b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            e();
            return c(bArr, bArr2);
        }
    }
}
