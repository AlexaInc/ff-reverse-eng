package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RsaSigner extends io.jsonwebtoken.impl.crypto.RsaProvider implements io.jsonwebtoken.impl.crypto.Signer {
    public RsaSigner(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        if ((key instanceof java.security.PrivateKey) && (key instanceof java.security.interfaces.RSAKey)) {
            return;
        }
        throw new java.lang.IllegalArgumentException("RSA signatures must be computed using an RSA PrivateKey.  The specified key of type " + key.getClass().getName() + " is not an RSA PrivateKey.");
    }

    protected byte[] doSign(byte[] bArr) throws java.security.InvalidKeyException, java.security.SignatureException {
        java.security.PrivateKey privateKey = (java.security.PrivateKey) this.key;
        java.security.Signature createSignatureInstance = createSignatureInstance();
        createSignatureInstance.initSign(privateKey);
        createSignatureInstance.update(bArr);
        return createSignatureInstance.sign();
    }

    @Override // io.jsonwebtoken.impl.crypto.Signer
    public byte[] sign(byte[] bArr) {
        try {
            return doSign(bArr);
        } catch (java.security.InvalidKeyException e9) {
            throw new io.jsonwebtoken.security.SignatureException("Invalid RSA PrivateKey. " + e9.getMessage(), e9);
        } catch (java.security.SignatureException e10) {
            throw new io.jsonwebtoken.security.SignatureException("Unable to calculate signature using RSA PrivateKey. " + e10.getMessage(), e10);
        }
    }
}
