package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class MacProvider extends io.jsonwebtoken.impl.crypto.SignatureProvider {
    protected MacProvider(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isHmac(), "SignatureAlgorithm must be a HMAC SHA algorithm.");
    }

    public static javax.crypto.SecretKey generateKey() {
        return generateKey(io.jsonwebtoken.SignatureAlgorithm.HS512);
    }

    public static javax.crypto.SecretKey generateKey(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) {
        return generateKey(signatureAlgorithm, io.jsonwebtoken.impl.crypto.SignatureProvider.DEFAULT_SECURE_RANDOM);
    }

    @java.lang.Deprecated
    public static javax.crypto.SecretKey generateKey(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.SecureRandom secureRandom) {
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isHmac(), "SignatureAlgorithm argument must represent an HMAC algorithm.");
        try {
            return javax.crypto.KeyGenerator.getInstance(signatureAlgorithm.getJcaName()).generateKey();
        } catch (java.security.NoSuchAlgorithmException e9) {
            throw new java.lang.IllegalStateException("The " + signatureAlgorithm.getJcaName() + " algorithm is not available.  This should never happen on JDK 7 or later - please report this to the JJWT developers.", e9);
        }
    }
}
