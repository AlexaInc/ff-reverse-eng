package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultSignatureValidatorFactory implements io.jsonwebtoken.impl.crypto.SignatureValidatorFactory {
    public static final io.jsonwebtoken.impl.crypto.SignatureValidatorFactory INSTANCE = new io.jsonwebtoken.impl.crypto.DefaultSignatureValidatorFactory();

    /* renamed from: io.jsonwebtoken.impl.crypto.DefaultSignatureValidatorFactory$1, reason: invalid class name */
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
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.RS384.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.RS512.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS256.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS384.ordinal()] = 8;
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

    @Override // io.jsonwebtoken.impl.crypto.SignatureValidatorFactory
    public io.jsonwebtoken.impl.crypto.SignatureValidator createSignatureValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        io.jsonwebtoken.lang.Assert.notNull(signatureAlgorithm, "SignatureAlgorithm cannot be null.");
        io.jsonwebtoken.lang.Assert.notNull(key, "Signing Key cannot be null.");
        switch (io.jsonwebtoken.impl.crypto.DefaultSignatureValidatorFactory.AnonymousClass1.$SwitchMap$io$jsonwebtoken$SignatureAlgorithm[signatureAlgorithm.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return new io.jsonwebtoken.impl.crypto.MacValidator(signatureAlgorithm, key);
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return new io.jsonwebtoken.impl.crypto.RsaSignatureValidator(signatureAlgorithm, key);
            case 10:
            case 11:
            case 12:
                return new io.jsonwebtoken.impl.crypto.EllipticCurveSignatureValidator(signatureAlgorithm, key);
            default:
                throw new java.lang.IllegalArgumentException("The '" + signatureAlgorithm.name() + "' algorithm cannot be used for signing.");
        }
    }
}
