package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class SignatureProvider {
    public static final java.security.SecureRandom DEFAULT_SECURE_RANDOM;
    protected final io.jsonwebtoken.SignatureAlgorithm alg;
    protected final java.security.Key key;

    static {
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        DEFAULT_SECURE_RANDOM = secureRandom;
        secureRandom.nextBytes(new byte[64]);
    }

    protected SignatureProvider(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        io.jsonwebtoken.lang.Assert.notNull(signatureAlgorithm, "SignatureAlgorithm cannot be null.");
        io.jsonwebtoken.lang.Assert.notNull(key, "Key cannot be null.");
        this.alg = signatureAlgorithm;
        this.key = key;
    }

    protected java.security.Signature createSignatureInstance() {
        try {
            return getSignatureInstance();
        } catch (java.security.NoSuchAlgorithmException e9) {
            java.lang.String str = "Unavailable " + this.alg.getFamilyName() + " Signature algorithm '" + this.alg.getJcaName() + "'.";
            if (!this.alg.isJdkStandard() && !isBouncyCastleAvailable()) {
                str = str + " This is not a standard JDK algorithm. Try including BouncyCastle in the runtime classpath.";
            }
            throw new io.jsonwebtoken.security.SignatureException(str, e9);
        }
    }

    protected java.security.Signature getSignatureInstance() throws java.security.NoSuchAlgorithmException {
        return java.security.Signature.getInstance(this.alg.getJcaName());
    }

    protected boolean isBouncyCastleAvailable() {
        return io.jsonwebtoken.lang.RuntimeEnvironment.BOUNCY_CASTLE_AVAILABLE;
    }
}
