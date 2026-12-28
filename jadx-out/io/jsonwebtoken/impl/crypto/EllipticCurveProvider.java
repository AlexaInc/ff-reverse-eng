package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class EllipticCurveProvider extends io.jsonwebtoken.impl.crypto.SignatureProvider {
    private static final java.util.Map<io.jsonwebtoken.SignatureAlgorithm, java.lang.String> EC_CURVE_NAMES = createEcCurveNames();

    /* renamed from: io.jsonwebtoken.impl.crypto.EllipticCurveProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$jsonwebtoken$SignatureAlgorithm;

        static {
            int[] iArr = new int[io.jsonwebtoken.SignatureAlgorithm.values().length];
            $SwitchMap$io$jsonwebtoken$SignatureAlgorithm = iArr;
            try {
                iArr[io.jsonwebtoken.SignatureAlgorithm.ES256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.ES384.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$jsonwebtoken$SignatureAlgorithm[io.jsonwebtoken.SignatureAlgorithm.ES512.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    protected EllipticCurveProvider(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        super(signatureAlgorithm, key);
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isEllipticCurve(), "SignatureAlgorithm must be an Elliptic Curve algorithm.");
    }

    private static java.util.Map<io.jsonwebtoken.SignatureAlgorithm, java.lang.String> createEcCurveNames() {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put(io.jsonwebtoken.SignatureAlgorithm.ES256, "secp256r1");
        hashMap.put(io.jsonwebtoken.SignatureAlgorithm.ES384, "secp384r1");
        hashMap.put(io.jsonwebtoken.SignatureAlgorithm.ES512, "secp521r1");
        return hashMap;
    }

    public static java.security.KeyPair generateKeyPair() {
        return generateKeyPair(io.jsonwebtoken.SignatureAlgorithm.ES512);
    }

    public static int getSignatureByteArrayLength(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) throws io.jsonwebtoken.JwtException {
        int i9 = io.jsonwebtoken.impl.crypto.EllipticCurveProvider.AnonymousClass1.$SwitchMap$io$jsonwebtoken$SignatureAlgorithm[signatureAlgorithm.ordinal()];
        if (i9 == 1) {
            return 64;
        }
        if (i9 == 2) {
            return 96;
        }
        if (i9 == 3) {
            return 132;
        }
        throw new io.jsonwebtoken.JwtException("Unsupported Algorithm: " + signatureAlgorithm.name());
    }

    public static byte[] transcodeSignatureToConcat(byte[] bArr, int i9) throws io.jsonwebtoken.JwtException {
        int i10;
        if (bArr.length < 8 || bArr[0] != 48) {
            throw new io.jsonwebtoken.JwtException("Invalid ECDSA signature format");
        }
        byte b9 = bArr[1];
        if (b9 > 0) {
            i10 = 2;
        } else {
            if (b9 != -127) {
                throw new io.jsonwebtoken.JwtException("Invalid ECDSA signature format");
            }
            i10 = 3;
        }
        int i11 = bArr[i10 + 1];
        int i12 = i11;
        while (i12 > 0 && bArr[((i10 + 2) + i11) - i12] == 0) {
            i12--;
        }
        int i13 = i10 + 2 + i11;
        int i14 = bArr[i13 + 1];
        int i15 = i14;
        while (i15 > 0 && bArr[((i13 + 2) + i14) - i15] == 0) {
            i15--;
        }
        int max = java.lang.Math.max(java.lang.Math.max(i12, i15), i9 / 2);
        int i16 = bArr[i10 - 1];
        if ((i16 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) != bArr.length - i10 || (i16 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) != i11 + 4 + i14 || bArr[i10] != 2 || bArr[i13] != 2) {
            throw new io.jsonwebtoken.JwtException("Invalid ECDSA signature format");
        }
        int i17 = max * 2;
        byte[] bArr2 = new byte[i17];
        java.lang.System.arraycopy(bArr, i13 - i12, bArr2, max - i12, i12);
        java.lang.System.arraycopy(bArr, ((i13 + 2) + i14) - i15, bArr2, i17 - i15, i15);
        return bArr2;
    }

    public static byte[] transcodeSignatureToDER(byte[] bArr) throws io.jsonwebtoken.JwtException {
        byte[] bArr2;
        int length = bArr.length / 2;
        int i9 = length;
        while (i9 > 0 && bArr[length - i9] == 0) {
            i9--;
        }
        int i10 = length - i9;
        int i11 = bArr[i10] < 0 ? i9 + 1 : i9;
        int i12 = length;
        while (i12 > 0 && bArr[(length * 2) - i12] == 0) {
            i12--;
        }
        int i13 = (length * 2) - i12;
        int i14 = bArr[i13] < 0 ? i12 + 1 : i12;
        int i15 = i11 + 4 + i14;
        if (i15 > 255) {
            throw new io.jsonwebtoken.JwtException("Invalid ECDSA signature format");
        }
        int i16 = 1;
        if (i15 < 128) {
            bArr2 = new byte[i11 + 6 + i14];
        } else {
            bArr2 = new byte[i11 + 7 + i14];
            bArr2[1] = -127;
            i16 = 2;
        }
        bArr2[0] = 48;
        bArr2[i16] = (byte) i15;
        bArr2[i16 + 1] = 2;
        bArr2[i16 + 2] = (byte) i11;
        int i17 = i16 + 3 + i11;
        java.lang.System.arraycopy(bArr, i10, bArr2, i17 - i9, i9);
        bArr2[i17] = 2;
        bArr2[i17 + 1] = (byte) i14;
        java.lang.System.arraycopy(bArr, i13, bArr2, ((i17 + 2) + i14) - i12, i12);
        return bArr2;
    }

    public static java.security.KeyPair generateKeyPair(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm) {
        return generateKeyPair(signatureAlgorithm, io.jsonwebtoken.impl.crypto.SignatureProvider.DEFAULT_SECURE_RANDOM);
    }

    public static java.security.KeyPair generateKeyPair(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.SecureRandom secureRandom) {
        return generateKeyPair("EC", null, signatureAlgorithm, secureRandom);
    }

    public static java.security.KeyPair generateKeyPair(java.lang.String str, java.lang.String str2, io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.SecureRandom secureRandom) {
        java.security.KeyPairGenerator keyPairGenerator;
        io.jsonwebtoken.lang.Assert.notNull(signatureAlgorithm, "SignatureAlgorithm argument cannot be null.");
        io.jsonwebtoken.lang.Assert.isTrue(signatureAlgorithm.isEllipticCurve(), "SignatureAlgorithm argument must represent an Elliptic Curve algorithm.");
        try {
            if (io.jsonwebtoken.lang.Strings.hasText(str2)) {
                keyPairGenerator = java.security.KeyPairGenerator.getInstance(str, str2);
            } else {
                keyPairGenerator = java.security.KeyPairGenerator.getInstance(str);
            }
            keyPairGenerator.initialize(new java.security.spec.ECGenParameterSpec(EC_CURVE_NAMES.get(signatureAlgorithm)), secureRandom);
            return keyPairGenerator.generateKeyPair();
        } catch (java.lang.Exception e9) {
            throw new java.lang.IllegalStateException("Unable to generate Elliptic Curve KeyPair: " + e9.getMessage(), e9);
        }
    }
}
