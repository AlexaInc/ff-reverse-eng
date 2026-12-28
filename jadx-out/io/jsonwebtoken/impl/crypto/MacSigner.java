package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MacSigner extends io.jsonwebtoken.impl.crypto.MacProvider implements io.jsonwebtoken.impl.crypto.Signer {
    public MacSigner(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, byte[] bArr) {
        this(signatureAlgorithm, new javax.crypto.spec.SecretKeySpec(bArr, signatureAlgorithm.getJcaName()));
    }

    protected javax.crypto.Mac doGetMacInstance() throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        javax.crypto.Mac mac = javax.crypto.Mac.getInstance(this.alg.getJcaName());
        mac.init(this.key);
        return mac;
    }

    protected javax.crypto.Mac getMacInstance() throws io.jsonwebtoken.security.SignatureException {
        try {
            return doGetMacInstance();
        } catch (java.security.InvalidKeyException e9) {
            throw new io.jsonwebtoken.security.SignatureException("The specified signing key is not a valid " + this.alg.name() + " key: " + e9.getMessage(), e9);
        } catch (java.security.NoSuchAlgorithmException e10) {
            throw new io.jsonwebtoken.security.SignatureException("Unable to obtain JCA MAC algorithm '" + this.alg.getJcaName() + "': " + e10.getMessage(), e10);
        }
    }

    @Override // io.jsonwebtoken.impl.crypto.Signer
    public byte[] sign(byte[] bArr) {
        return getMacInstance().doFinal(bArr);
    }

    public MacSigner(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isHmac(), "The MacSigner only supports HMAC signature algorithms.");
        if (key instanceof javax.crypto.SecretKey) {
            return;
        }
        throw new java.lang.IllegalArgumentException("MAC signatures must be computed and verified using a SecretKey.  The specified key of type " + key.getClass().getName() + " is not a SecretKey.");
    }
}
