package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RsaSignatureValidator extends io.jsonwebtoken.impl.crypto.RsaProvider implements io.jsonwebtoken.impl.crypto.SignatureValidator {
    private final io.jsonwebtoken.impl.crypto.RsaSigner SIGNER;

    public RsaSignatureValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        boolean z9 = key instanceof java.security.interfaces.RSAPrivateKey;
        io.jsonwebtoken.lang.Assert.isTrue(z9 || (key instanceof java.security.interfaces.RSAPublicKey), "RSA Signature validation requires either a RSAPublicKey or RSAPrivateKey instance.");
        this.SIGNER = z9 ? new io.jsonwebtoken.impl.crypto.RsaSigner(signatureAlgorithm, key) : null;
    }

    protected boolean doVerify(java.security.Signature signature, java.security.PublicKey publicKey, byte[] bArr, byte[] bArr2) throws java.security.InvalidKeyException, java.security.SignatureException {
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    @Override // io.jsonwebtoken.impl.crypto.SignatureValidator
    public boolean isValid(byte[] bArr, byte[] bArr2) {
        if (!(this.key instanceof java.security.PublicKey)) {
            io.jsonwebtoken.lang.Assert.notNull(this.SIGNER, "RSA Signer instance cannot be null.  This is a bug.  Please report it.");
            return java.security.MessageDigest.isEqual(this.SIGNER.sign(bArr), bArr2);
        }
        try {
            return doVerify(createSignatureInstance(), (java.security.PublicKey) this.key, bArr, bArr2);
        } catch (java.lang.Exception e9) {
            throw new io.jsonwebtoken.security.SignatureException("Unable to verify RSA signature using configured PublicKey. " + e9.getMessage(), e9);
        }
    }
}
