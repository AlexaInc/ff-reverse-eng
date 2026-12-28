package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class EllipticCurveSignatureValidator extends io.jsonwebtoken.impl.crypto.EllipticCurveProvider implements io.jsonwebtoken.impl.crypto.SignatureValidator {
    private static final java.lang.String EC_PUBLIC_KEY_REQD_MSG = "Elliptic Curve signature validation requires an ECPublicKey instance.";

    public EllipticCurveSignatureValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        io.jsonwebtoken.lang.Assert.isTrue(key instanceof java.security.interfaces.ECPublicKey, EC_PUBLIC_KEY_REQD_MSG);
    }

    protected boolean doVerify(java.security.Signature signature, java.security.PublicKey publicKey, byte[] bArr, byte[] bArr2) throws java.security.InvalidKeyException, java.security.SignatureException {
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    @Override // io.jsonwebtoken.impl.crypto.SignatureValidator
    public boolean isValid(byte[] bArr, byte[] bArr2) {
        java.security.Signature createSignatureInstance = createSignatureInstance();
        java.security.PublicKey publicKey = (java.security.PublicKey) this.key;
        try {
            if (io.jsonwebtoken.impl.crypto.EllipticCurveProvider.getSignatureByteArrayLength(this.alg) == bArr2.length || bArr2[0] != 48) {
                bArr2 = io.jsonwebtoken.impl.crypto.EllipticCurveProvider.transcodeSignatureToDER(bArr2);
            }
            return doVerify(createSignatureInstance, publicKey, bArr, bArr2);
        } catch (java.lang.Exception e9) {
            throw new io.jsonwebtoken.security.SignatureException("Unable to verify Elliptic Curve signature using configured ECPublicKey. " + e9.getMessage(), e9);
        }
    }
}
