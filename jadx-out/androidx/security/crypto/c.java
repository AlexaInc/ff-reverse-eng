package androidx.security.crypto;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f11253a;

    /* renamed from: b, reason: collision with root package name */
    private final android.security.keystore.KeyGenParameterSpec f11254b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11255a;

        static {
            int[] iArr = new int[androidx.security.crypto.c.EnumC0192c.values().length];
            f11255a = iArr;
            try {
                iArr[androidx.security.crypto.c.EnumC0192c.AES256_GCM.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.String f11256a;

        /* renamed from: b, reason: collision with root package name */
        android.security.keystore.KeyGenParameterSpec f11257b;

        /* renamed from: c, reason: collision with root package name */
        androidx.security.crypto.c.EnumC0192c f11258c;

        /* renamed from: d, reason: collision with root package name */
        boolean f11259d;

        /* renamed from: e, reason: collision with root package name */
        int f11260e;

        /* renamed from: f, reason: collision with root package name */
        boolean f11261f;

        /* renamed from: g, reason: collision with root package name */
        final android.content.Context f11262g;

        static class a {

            /* renamed from: androidx.security.crypto.c$b$a$a, reason: collision with other inner class name */
            static class C0190a {
                static void a(android.security.keystore.KeyGenParameterSpec.Builder builder) {
                    builder.setIsStrongBoxBacked(true);
                }
            }

            /* renamed from: androidx.security.crypto.c$b$a$b, reason: collision with other inner class name */
            static class C0191b {
                static void a(android.security.keystore.KeyGenParameterSpec.Builder builder, int i9, int i10) {
                    builder.setUserAuthenticationParameters(i9, i10);
                }
            }

            static androidx.security.crypto.c a(androidx.security.crypto.c.b bVar) {
                androidx.security.crypto.c.EnumC0192c enumC0192c = bVar.f11258c;
                if (enumC0192c == null && bVar.f11257b == null) {
                    throw new java.lang.IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                }
                if (enumC0192c == androidx.security.crypto.c.EnumC0192c.AES256_GCM) {
                    android.security.keystore.KeyGenParameterSpec.Builder keySize = new android.security.keystore.KeyGenParameterSpec.Builder(bVar.f11256a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256);
                    if (bVar.f11259d) {
                        keySize.setUserAuthenticationRequired(true);
                        if (android.os.Build.VERSION.SDK_INT >= 30) {
                            androidx.security.crypto.c.b.a.C0191b.a(keySize, bVar.f11260e, 3);
                        } else {
                            keySize.setUserAuthenticationValidityDurationSeconds(bVar.f11260e);
                        }
                    }
                    if (android.os.Build.VERSION.SDK_INT >= 28 && bVar.f11261f && bVar.f11262g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                        androidx.security.crypto.c.b.a.C0190a.a(keySize);
                    }
                    bVar.f11257b = keySize.build();
                }
                android.security.keystore.KeyGenParameterSpec keyGenParameterSpec = bVar.f11257b;
                if (keyGenParameterSpec != null) {
                    return new androidx.security.crypto.c(androidx.security.crypto.r.c(keyGenParameterSpec), bVar.f11257b);
                }
                throw new java.lang.NullPointerException("KeyGenParameterSpec was null after build() check");
            }

            static java.lang.String b(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
                return keyGenParameterSpec.getKeystoreAlias();
            }
        }

        public b(android.content.Context context) {
            this(context, "_androidx_security_master_key_");
        }

        public androidx.security.crypto.c a() {
            return android.os.Build.VERSION.SDK_INT >= 23 ? androidx.security.crypto.c.b.a.a(this) : new androidx.security.crypto.c(this.f11256a, null);
        }

        public androidx.security.crypto.c.b b(androidx.security.crypto.c.EnumC0192c enumC0192c) {
            if (androidx.security.crypto.c.a.f11255a[enumC0192c.ordinal()] != 1) {
                throw new java.lang.IllegalArgumentException("Unsupported scheme: " + enumC0192c);
            }
            if (android.os.Build.VERSION.SDK_INT >= 23 && this.f11257b != null) {
                throw new java.lang.IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
            }
            this.f11258c = enumC0192c;
            return this;
        }

        public b(android.content.Context context, java.lang.String str) {
            this.f11262g = context.getApplicationContext();
            this.f11256a = str;
        }
    }

    /* renamed from: androidx.security.crypto.c$c, reason: collision with other inner class name */
    public enum EnumC0192c {
        AES256_GCM
    }

    c(java.lang.String str, java.lang.Object obj) {
        this.f11253a = str;
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            this.f11254b = androidx.security.crypto.b.a(obj);
        } else {
            this.f11254b = null;
        }
    }

    java.lang.String a() {
        return this.f11253a;
    }

    public boolean b() {
        if (android.os.Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f11253a);
        } catch (java.io.IOException | java.security.KeyStoreException | java.security.NoSuchAlgorithmException | java.security.cert.CertificateException unused) {
            return false;
        }
    }

    public java.lang.String toString() {
        return "MasterKey{keyAlias=" + this.f11253a + ", isKeyStoreBacked=" + b() + "}";
    }
}
