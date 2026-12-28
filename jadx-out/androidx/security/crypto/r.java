package androidx.security.crypto;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final android.security.keystore.KeyGenParameterSpec f11265a = a("_androidx_security_master_key_");

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f11266b = new java.lang.Object();

    private static android.security.keystore.KeyGenParameterSpec a(java.lang.String str) {
        android.security.keystore.KeyGenParameterSpec.Builder blockModes;
        android.security.keystore.KeyGenParameterSpec.Builder encryptionPaddings;
        android.security.keystore.KeyGenParameterSpec.Builder keySize;
        android.security.keystore.KeyGenParameterSpec build;
        blockModes = androidx.security.crypto.f.a(str, 3).setBlockModes("GCM");
        encryptionPaddings = blockModes.setEncryptionPaddings("NoPadding");
        keySize = encryptionPaddings.setKeySize(256);
        build = keySize.build();
        return build;
    }

    private static void b(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        try {
            javax.crypto.KeyGenerator keyGenerator = javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(keyGenParameterSpec);
            keyGenerator.generateKey();
        } catch (java.security.ProviderException e9) {
            throw new java.security.GeneralSecurityException(e9.getMessage(), e9);
        }
    }

    public static java.lang.String c(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        java.lang.String keystoreAlias;
        java.lang.String keystoreAlias2;
        e(keyGenParameterSpec);
        synchronized (f11266b) {
            try {
                keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
                if (!d(keystoreAlias)) {
                    b(keyGenParameterSpec);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        keystoreAlias2 = keyGenParameterSpec.getKeystoreAlias();
        return keystoreAlias2;
    }

    private static boolean d(java.lang.String str) {
        java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore.containsAlias(str);
    }

    static void e(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        int keySize;
        int keySize2;
        java.lang.String[] blockModes;
        java.lang.String[] blockModes2;
        int purposes;
        int purposes2;
        java.lang.String[] encryptionPaddings;
        java.lang.String[] encryptionPaddings2;
        boolean isUserAuthenticationRequired;
        int userAuthenticationValidityDurationSeconds;
        keySize = keyGenParameterSpec.getKeySize();
        if (keySize != 256) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("invalid key size, want 256 bits got ");
            keySize2 = keyGenParameterSpec.getKeySize();
            sb.append(keySize2);
            sb.append(" bits");
            throw new java.lang.IllegalArgumentException(sb.toString());
        }
        blockModes = keyGenParameterSpec.getBlockModes();
        if (!java.util.Arrays.equals(blockModes, new java.lang.String[]{"GCM"})) {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            sb2.append("invalid block mode, want GCM got ");
            blockModes2 = keyGenParameterSpec.getBlockModes();
            sb2.append(java.util.Arrays.toString(blockModes2));
            throw new java.lang.IllegalArgumentException(sb2.toString());
        }
        purposes = keyGenParameterSpec.getPurposes();
        if (purposes != 3) {
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
            sb3.append("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got ");
            purposes2 = keyGenParameterSpec.getPurposes();
            sb3.append(purposes2);
            throw new java.lang.IllegalArgumentException(sb3.toString());
        }
        encryptionPaddings = keyGenParameterSpec.getEncryptionPaddings();
        if (!java.util.Arrays.equals(encryptionPaddings, new java.lang.String[]{"NoPadding"})) {
            java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
            sb4.append("invalid padding mode, want NoPadding got ");
            encryptionPaddings2 = keyGenParameterSpec.getEncryptionPaddings();
            sb4.append(java.util.Arrays.toString(encryptionPaddings2));
            throw new java.lang.IllegalArgumentException(sb4.toString());
        }
        isUserAuthenticationRequired = keyGenParameterSpec.isUserAuthenticationRequired();
        if (isUserAuthenticationRequired) {
            userAuthenticationValidityDurationSeconds = keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds();
            if (userAuthenticationValidityDurationSeconds < 1) {
                throw new java.lang.IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
            }
        }
    }
}
