package io.jsonwebtoken.security;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Keys {
    private static final java.lang.String EC = "io.jsonwebtoken.impl.crypto.EllipticCurveProvider";
    private static final java.lang.String MAC = "io.jsonwebtoken.impl.crypto.MacProvider";
    private static final java.lang.String RSA = "io.jsonwebtoken.impl.crypto.RsaProvider";
    private static final java.lang.Class[] SIG_ARG_TYPES = {io.jsonwebtoken.SignatureAlgorithm.class};
    private static final java.util.List<io.jsonwebtoken.SignatureAlgorithm> PREFERRED_HMAC_ALGS = j$.util.DesugarCollections.unmodifiableList(java.util.Arrays.asList(io.jsonwebtoken.SignatureAlgorithm.HS512, io.jsonwebtoken.SignatureAlgorithm.HS384, io.jsonwebtoken.SignatureAlgorithm.HS256));

    /* renamed from: io.jsonwebtoken.security.Keys$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$jsonwebtoken$SignatureAlgorithm;

        static {
            int[] iArr = new int[io.jsonwebtoken.SignatureAlgorithm.values().length];
            $SwitchMap$io$jsonwebtoken$SignatureAlgorithm = iArr;
            try {
                iArr[io.jsonwebtoken.SignatureAlgorithm.HS256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.HS384.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.HS512.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.RS256.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS256.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.RS384.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS384.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.RS512.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS512.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.ES256.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.ES384.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.ES512.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
        }
    }

    private Keys() {
    }

    public static javax.crypto.SecretKey hmacShaKeyFor(byte[] bArr) throws io.jsonwebtoken.security.WeakKeyException {
        if (bArr == null) {
            throw new io.jsonwebtoken.security.InvalidKeyException("SecretKey byte array cannot be null.");
        }
        int length = bArr.length * 8;
        for (io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm : PREFERRED_HMAC_ALGS) {
            if (length >= signatureAlgorithm.getMinKeyLength()) {
                return new javax.crypto.spec.SecretKeySpec(bArr, signatureAlgorithm.getJcaName());
            }
        }
        throw new io.jsonwebtoken.security.WeakKeyException("The specified key byte array is " + length + " bits which is not secure enough for any JWT HMAC-SHA algorithm.  The JWT JWA Specification (RFC 7518, Section 3.2) states that keys used with HMAC-SHA algorithms MUST have a size >= 256 bits (the key size must be greater than or equal to the hash output size).  Consider using the " + io.jsonwebtoken.security.Keys.class.getName() + "#secretKeyFor(SignatureAlgorithm) method to create a key guaranteed to be secure enough for your preferred HMAC-SHA algorithm.  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information.");
    }

    public static java.security.KeyPair keyPairFor(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) throws java.lang.IllegalArgumentException {
        io.jsonwebtoken.lang.Assert.notNull(signatureAlgorithm, "SignatureAlgorithm cannot be null.");
        switch (io.jsonwebtoken.security.Keys.AnonymousClass1.$SwitchMap$io$jsonwebtoken$SignatureAlgorithm[signatureAlgorithm.ordinal()]) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return (java.security.KeyPair) io.jsonwebtoken.lang.Classes.invokeStatic(RSA, "generateKeyPair", SIG_ARG_TYPES, signatureAlgorithm);
            case 10:
            case 11:
            case 12:
                return (java.security.KeyPair) io.jsonwebtoken.lang.Classes.invokeStatic(EC, "generateKeyPair", SIG_ARG_TYPES, signatureAlgorithm);
            default:
                throw new java.lang.IllegalArgumentException("The " + signatureAlgorithm.name() + " algorithm does not support Key Pairs.");
        }
    }

    public static javax.crypto.SecretKey secretKeyFor(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) throws java.lang.IllegalArgumentException {
        io.jsonwebtoken.lang.Assert.notNull(signatureAlgorithm, "SignatureAlgorithm cannot be null.");
        int i9 = io.jsonwebtoken.security.Keys.AnonymousClass1.$SwitchMap$io$jsonwebtoken$SignatureAlgorithm[signatureAlgorithm.ordinal()];
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            return (javax.crypto.SecretKey) io.jsonwebtoken.lang.Classes.invokeStatic(MAC, "generateKey", SIG_ARG_TYPES, signatureAlgorithm);
        }
        throw new java.lang.IllegalArgumentException("The " + signatureAlgorithm.name() + " algorithm does not support shared secret keys.");
    }
}
