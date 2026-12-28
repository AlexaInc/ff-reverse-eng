package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class EllipticCurveSigner extends io.jsonwebtoken.impl.crypto.EllipticCurveProvider implements io.jsonwebtoken.impl.crypto.Signer {
    public EllipticCurveSigner(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        if ((key instanceof java.security.PrivateKey) && (key instanceof java.security.interfaces.ECKey)) {
            return;
        }
        throw new java.lang.IllegalArgumentException("Elliptic Curve signatures must be computed using an EC PrivateKey.  The specified key of type " + key.getClass().getName() + " is not an EC PrivateKey.");
    }

    protected byte[] doSign(byte[] bArr) throws java.security.InvalidKeyException, java.security.SignatureException, io.jsonwebtoken.JwtException {
        java.security.PrivateKey privateKey = (java.security.PrivateKey) this.key;
        java.security.Signature createSignatureInstance = createSignatureInstance();
        createSignatureInstance.initSign(privateKey);
        createSignatureInstance.update(bArr);
        return io.jsonwebtoken.impl.crypto.EllipticCurveProvider.transcodeSignatureToConcat(createSignatureInstance.sign(), io.jsonwebtoken.impl.crypto.EllipticCurveProvider.getSignatureByteArrayLength(this.alg));
    }

    @Override // io.jsonwebtoken.impl.crypto.Signer
    public byte[] sign(byte[] bArr) {
        try {
            return doSign(bArr);
        } catch (io.jsonwebtoken.JwtException e9) {
            throw new io.jsonwebtoken.security.SignatureException("Unable to convert signature to JOSE format. " + e9.getMessage(), e9);
        } catch (java.security.InvalidKeyException e10) {
            throw new io.jsonwebtoken.security.SignatureException("Invalid Elliptic Curve PrivateKey. " + e10.getMessage(), e10);
        } catch (java.security.SignatureException e11) {
            throw new io.jsonwebtoken.security.SignatureException("Unable to calculate signature using Elliptic Curve PrivateKey. " + e11.getMessage(), e11);
        }
    }
}
