package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum SignatureAlgorithm {
    NONE("none", "No digital signature or MAC performed", "None", null, false, 0, 0),
    HS256("HS256", "HMAC using SHA-256", "HMAC", "HmacSHA256", true, 256, 256),
    HS384("HS384", "HMAC using SHA-384", "HMAC", "HmacSHA384", true, 384, 384),
    HS512("HS512", "HMAC using SHA-512", "HMAC", "HmacSHA512", true, 512, 512),
    RS256("RS256", "RSASSA-PKCS-v1_5 using SHA-256", "RSA", "SHA256withRSA", true, 256, 2048),
    RS384("RS384", "RSASSA-PKCS-v1_5 using SHA-384", "RSA", "SHA384withRSA", true, 384, 2048),
    RS512("RS512", "RSASSA-PKCS-v1_5 using SHA-512", "RSA", "SHA512withRSA", true, 512, 2048),
    ES256("ES256", "ECDSA using P-256 and SHA-256", "ECDSA", "SHA256withECDSA", true, 256, 256),
    ES384("ES384", "ECDSA using P-384 and SHA-384", "ECDSA", "SHA384withECDSA", true, 384, 384),
    ES512("ES512", "ECDSA using P-521 and SHA-512", "ECDSA", "SHA512withECDSA", true, 512, 521),
    PS256("PS256", "RSASSA-PSS using SHA-256 and MGF1 with SHA-256", "RSA", "RSASSA-PSS", false, 256, 2048),
    PS384("PS384", "RSASSA-PSS using SHA-384 and MGF1 with SHA-384", "RSA", "RSASSA-PSS", false, 384, 2048),
    PS512("PS512", "RSASSA-PSS using SHA-512 and MGF1 with SHA-512", "RSA", "RSASSA-PSS", false, 512, 2048);

    private static final java.util.List<io.jsonwebtoken.SignatureAlgorithm> PREFERRED_EC_ALGS;
    private static final java.util.List<io.jsonwebtoken.SignatureAlgorithm> PREFERRED_HMAC_ALGS;
    private final java.lang.String description;
    private final int digestLength;
    private final java.lang.String familyName;
    private final java.lang.String jcaName;
    private final boolean jdkStandard;
    private final int minKeyLength;
    private final java.lang.String value;

    static {
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm = HS256;
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm2 = HS384;
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm3 = HS512;
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm4 = ES256;
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm5 = ES384;
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm6 = ES512;
        PREFERRED_HMAC_ALGS = j$.util.DesugarCollections.unmodifiableList(java.util.Arrays.asList(signatureAlgorithm3, signatureAlgorithm2, signatureAlgorithm));
        PREFERRED_EC_ALGS = j$.util.DesugarCollections.unmodifiableList(java.util.Arrays.asList(signatureAlgorithm6, signatureAlgorithm5, signatureAlgorithm4));
    }

    SignatureAlgorithm(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, boolean z9, int i9, int i10) {
        this.value = str;
        this.description = str2;
        this.familyName = str3;
        this.jcaName = str4;
        this.jdkStandard = z9;
        this.digestLength = i9;
        this.minKeyLength = i10;
    }

    private void assertValid(java.security.Key key, boolean z9) throws io.jsonwebtoken.security.InvalidKeyException {
        if (this == NONE) {
            throw new io.jsonwebtoken.security.InvalidKeyException("The 'NONE' signature algorithm does not support cryptographic keys.");
        }
        if (isHmac()) {
            if (!(key instanceof javax.crypto.SecretKey)) {
                throw new io.jsonwebtoken.security.InvalidKeyException(this.familyName + " " + keyType(z9) + " keys must be SecretKey instances.");
            }
            javax.crypto.SecretKey secretKey = (javax.crypto.SecretKey) key;
            byte[] encoded = secretKey.getEncoded();
            if (encoded == null) {
                throw new io.jsonwebtoken.security.InvalidKeyException("The " + keyType(z9) + " key's encoded bytes cannot be null.");
            }
            java.lang.String algorithm = secretKey.getAlgorithm();
            if (algorithm == null) {
                throw new io.jsonwebtoken.security.InvalidKeyException("The " + keyType(z9) + " key's algorithm cannot be null.");
            }
            if (!HS256.jcaName.equalsIgnoreCase(algorithm) && !HS384.jcaName.equalsIgnoreCase(algorithm) && !HS512.jcaName.equalsIgnoreCase(algorithm)) {
                throw new io.jsonwebtoken.security.InvalidKeyException("The " + keyType(z9) + " key's algorithm '" + algorithm + "' does not equal a valid HmacSHA* algorithm name and cannot be used with " + name() + ".");
            }
            int length = encoded.length * 8;
            if (length >= this.minKeyLength) {
                return;
            }
            throw new io.jsonwebtoken.security.WeakKeyException("The " + keyType(z9) + " key's size is " + length + " bits which is not secure enough for the " + name() + " algorithm.  The JWT JWA Specification (RFC 7518, Section 3.2) states that keys used with " + name() + " MUST have a size >= " + this.minKeyLength + " bits (the key size must be greater than or equal to the hash output size).  Consider using the " + io.jsonwebtoken.security.Keys.class.getName() + " class's 'secretKeyFor(SignatureAlgorithm." + name() + ")' method to create a key guaranteed to be secure enough for " + name() + ".  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information.");
        }
        if (z9 && !(key instanceof java.security.PrivateKey)) {
            throw new io.jsonwebtoken.security.InvalidKeyException(this.familyName + " signing keys must be PrivateKey instances.");
        }
        if (isEllipticCurve()) {
            if (!(key instanceof java.security.interfaces.ECKey)) {
                throw new io.jsonwebtoken.security.InvalidKeyException(this.familyName + " " + keyType(z9) + " keys must be ECKey instances.");
            }
            int bitLength = ((java.security.interfaces.ECKey) key).getParams().getOrder().bitLength();
            if (bitLength >= this.minKeyLength) {
                return;
            }
            throw new io.jsonwebtoken.security.WeakKeyException("The " + keyType(z9) + " key's size (ECParameterSpec order) is " + bitLength + " bits which is not secure enough for the " + name() + " algorithm.  The JWT JWA Specification (RFC 7518, Section 3.4) states that keys used with " + name() + " MUST have a size >= " + this.minKeyLength + " bits.  Consider using the " + io.jsonwebtoken.security.Keys.class.getName() + " class's 'keyPairFor(SignatureAlgorithm." + name() + ")' method to create a key pair guaranteed to be secure enough for " + name() + ".  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information.");
        }
        if (!(key instanceof java.security.interfaces.RSAKey)) {
            throw new io.jsonwebtoken.security.InvalidKeyException(this.familyName + " " + keyType(z9) + " keys must be RSAKey instances.");
        }
        int bitLength2 = ((java.security.interfaces.RSAKey) key).getModulus().bitLength();
        if (bitLength2 < this.minKeyLength) {
            java.lang.String str = name().startsWith("P") ? "3.5" : "3.3";
            throw new io.jsonwebtoken.security.WeakKeyException("The " + keyType(z9) + " key's size is " + bitLength2 + " bits which is not secure enough for the " + name() + " algorithm.  The JWT JWA Specification (RFC 7518, Section " + str + ") states that keys used with " + name() + " MUST have a size >= " + this.minKeyLength + " bits.  Consider using the " + io.jsonwebtoken.security.Keys.class.getName() + " class's 'keyPairFor(SignatureAlgorithm." + name() + ")' method to create a key pair guaranteed to be secure enough for " + name() + ".  See https://tools.ietf.org/html/rfc7518#section-" + str + " for more information.");
        }
    }

    public static io.jsonwebtoken.SignatureAlgorithm forName(java.lang.String str) throws io.jsonwebtoken.security.SignatureException {
        for (io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm : values()) {
            if (signatureAlgorithm.getValue().equalsIgnoreCase(str)) {
                return signatureAlgorithm;
            }
        }
        throw new io.jsonwebtoken.security.SignatureException("Unsupported signature algorithm '" + str + "'");
    }

    public static io.jsonwebtoken.SignatureAlgorithm forSigningKey(java.security.Key key) throws io.jsonwebtoken.security.InvalidKeyException {
        if (key == null) {
            throw new io.jsonwebtoken.security.InvalidKeyException("Key argument cannot be null.");
        }
        boolean z9 = key instanceof javax.crypto.SecretKey;
        if (!z9 && (!(key instanceof java.security.PrivateKey) || (!(key instanceof java.security.interfaces.ECKey) && !(key instanceof java.security.interfaces.RSAKey)))) {
            throw new io.jsonwebtoken.security.InvalidKeyException("JWT standard signing algorithms require either 1) a SecretKey for HMAC-SHA algorithms or 2) a private RSAKey for RSA algorithms or 3) a private ECKey for Elliptic Curve algorithms.  The specified key is of type " + key.getClass().getName());
        }
        if (z9) {
            int length = io.jsonwebtoken.lang.Arrays.length(((javax.crypto.SecretKey) key).getEncoded()) * 8;
            for (io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm : PREFERRED_HMAC_ALGS) {
                if (length >= signatureAlgorithm.minKeyLength) {
                    return signatureAlgorithm;
                }
            }
            throw new io.jsonwebtoken.security.WeakKeyException("The specified SecretKey is not strong enough to be used with JWT HMAC signature algorithms.  The JWT specification requires HMAC keys to be >= 256 bits long.  The specified key is " + length + " bits.  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information.");
        }
        if (!(key instanceof java.security.interfaces.RSAKey)) {
            int bitLength = ((java.security.interfaces.ECKey) key).getParams().getOrder().bitLength();
            for (io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm2 : PREFERRED_EC_ALGS) {
                if (bitLength >= signatureAlgorithm2.minKeyLength) {
                    signatureAlgorithm2.assertValidSigningKey(key);
                    return signatureAlgorithm2;
                }
            }
            throw new io.jsonwebtoken.security.WeakKeyException("The specified Elliptic Curve signing key is not strong enough to be used with JWT ECDSA signature algorithms.  The JWT specification requires ECDSA keys to be >= 256 bits long.  The specified ECDSA key is " + bitLength + " bits.  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information.");
        }
        int bitLength2 = ((java.security.interfaces.RSAKey) key).getModulus().bitLength();
        if (bitLength2 >= 4096) {
            io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm3 = RS512;
            signatureAlgorithm3.assertValidSigningKey(key);
            return signatureAlgorithm3;
        }
        if (bitLength2 >= 3072) {
            io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm4 = RS384;
            signatureAlgorithm4.assertValidSigningKey(key);
            return signatureAlgorithm4;
        }
        io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm5 = RS256;
        if (bitLength2 >= signatureAlgorithm5.minKeyLength) {
            signatureAlgorithm5.assertValidSigningKey(key);
            return signatureAlgorithm5;
        }
        throw new io.jsonwebtoken.security.WeakKeyException("The specified RSA signing key is not strong enough to be used with JWT RSA signature algorithms.  The JWT specification requires RSA keys to be >= 2048 bits long.  The specified RSA key is " + bitLength2 + " bits.  See https://tools.ietf.org/html/rfc7518#section-3.3 for more information.");
    }

    private static java.lang.String keyType(boolean z9) {
        return z9 ? "signing" : "verification";
    }

    public void assertValidSigningKey(java.security.Key key) throws io.jsonwebtoken.security.InvalidKeyException {
        assertValid(key, true);
    }

    public void assertValidVerificationKey(java.security.Key key) throws io.jsonwebtoken.security.InvalidKeyException {
        assertValid(key, false);
    }

    public java.lang.String getDescription() {
        return this.description;
    }

    public java.lang.String getFamilyName() {
        return this.familyName;
    }

    public java.lang.String getJcaName() {
        return this.jcaName;
    }

    public int getMinKeyLength() {
        return this.minKeyLength;
    }

    public java.lang.String getValue() {
        return this.value;
    }

    public boolean isEllipticCurve() {
        return this.familyName.equals("ECDSA");
    }

    public boolean isHmac() {
        return this.familyName.equals("HMAC");
    }

    public boolean isJdkStandard() {
        return this.jdkStandard;
    }

    public boolean isRsa() {
        return this.familyName.equals("RSA");
    }
}
