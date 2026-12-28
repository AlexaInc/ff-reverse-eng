package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class RsaProvider extends io.jsonwebtoken.impl.crypto.SignatureProvider {
    private static final java.util.Map<io.jsonwebtoken.SignatureAlgorithm, java.security.spec.PSSParameterSpec> PSS_PARAMETER_SPECS = createPssParameterSpecs();

    /* renamed from: io.jsonwebtoken.impl.crypto.RsaProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$jsonwebtoken$SignatureAlgorithm;

        static {
            int[] iArr = new int[io.jsonwebtoken.SignatureAlgorithm.values().length];
            $SwitchMap$io$jsonwebtoken$SignatureAlgorithm = iArr;
            try {
                iArr[io.jsonwebtoken.SignatureAlgorithm.RS256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS256.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.RS384.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.PS384.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    static {
        io.jsonwebtoken.lang.RuntimeEnvironment.enableBouncyCastleIfPossible();
    }

    protected RsaProvider(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isRsa(), "SignatureAlgorithm must be an RSASSA or RSASSA-PSS algorithm.");
    }

    private static java.util.Map<io.jsonwebtoken.SignatureAlgorithm, java.security.spec.PSSParameterSpec> createPssParameterSpecs() {
        java.util.HashMap hashMap = new java.util.HashMap();
        java.security.spec.MGF1ParameterSpec mGF1ParameterSpec = java.security.spec.MGF1ParameterSpec.SHA256;
        hashMap.put(io.jsonwebtoken.SignatureAlgorithm.PS256, new java.security.spec.PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 32, 1));
        java.security.spec.MGF1ParameterSpec mGF1ParameterSpec2 = java.security.spec.MGF1ParameterSpec.SHA384;
        hashMap.put(io.jsonwebtoken.SignatureAlgorithm.PS384, new java.security.spec.PSSParameterSpec(mGF1ParameterSpec2.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec2, 48, 1));
        java.security.spec.MGF1ParameterSpec mGF1ParameterSpec3 = java.security.spec.MGF1ParameterSpec.SHA512;
        hashMap.put(io.jsonwebtoken.SignatureAlgorithm.PS512, new java.security.spec.PSSParameterSpec(mGF1ParameterSpec3.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec3, 64, 1));
        return hashMap;
    }

    public static java.security.KeyPair generateKeyPair() {
        return generateKeyPair(4096);
    }

    @Override // io.jsonwebtoken.impl.crypto.SignatureProvider
    protected java.security.Signature createSignatureInstance() {
        java.security.Signature createSignatureInstance = super.createSignatureInstance();
        java.security.spec.PSSParameterSpec pSSParameterSpec = PSS_PARAMETER_SPECS.get(this.alg);
        if (pSSParameterSpec != null) {
            setParameter(createSignatureInstance, pSSParameterSpec);
        }
        return createSignatureInstance;
    }

    protected void doSetParameter(java.security.Signature signature, java.security.spec.PSSParameterSpec pSSParameterSpec) throws java.security.InvalidAlgorithmParameterException {
        signature.setParameter(pSSParameterSpec);
    }

    protected void setParameter(java.security.Signature signature, java.security.spec.PSSParameterSpec pSSParameterSpec) {
        try {
            doSetParameter(signature, pSSParameterSpec);
        } catch (java.security.InvalidAlgorithmParameterException e9) {
            throw new io.jsonwebtoken.security.SignatureException("Unsupported RSASSA-PSS parameter '" + pSSParameterSpec + "': " + e9.getMessage(), e9);
        }
    }

    public static java.security.KeyPair generateKeyPair(int i9) {
        return generateKeyPair(i9, io.jsonwebtoken.impl.crypto.SignatureProvider.DEFAULT_SECURE_RANDOM);
    }

    public static java.security.KeyPair generateKeyPair(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) {
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isRsa(), "Only RSA algorithms are supported by this method.");
        int i9 = io.jsonwebtoken.impl.crypto.RsaProvider.AnonymousClass1.$SwitchMap$io$jsonwebtoken$SignatureAlgorithm[signatureAlgorithm.ordinal()];
        return generateKeyPair((i9 == 1 || i9 == 2) ? 2048 : (i9 == 3 || i9 == 4) ? 3072 : 4096, io.jsonwebtoken.impl.crypto.SignatureProvider.DEFAULT_SECURE_RANDOM);
    }

    public static java.security.KeyPair generateKeyPair(int i9, java.security.SecureRandom secureRandom) {
        return generateKeyPair("RSA", i9, secureRandom);
    }

    protected static java.security.KeyPair generateKeyPair(java.lang.String str, int i9, java.security.SecureRandom secureRandom) {
        try {
            java.security.KeyPairGenerator keyPairGenerator = java.security.KeyPairGenerator.getInstance(str);
            keyPairGenerator.initialize(i9, secureRandom);
            return keyPairGenerator.genKeyPair();
        } catch (java.security.NoSuchAlgorithmException e9) {
            throw new java.lang.IllegalStateException("Unable to obtain an RSA KeyPairGenerator: " + e9.getMessage(), e9);
        }
    }
}
