package g5;

/* renamed from: g5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2003c implements Z4.r {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f24206c = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f24207d = "c";

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24208a;

    /* renamed from: b, reason: collision with root package name */
    private java.security.KeyStore f24209b;

    /* renamed from: g5.c$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        java.lang.String f24210a = null;

        /* renamed from: b, reason: collision with root package name */
        java.security.KeyStore f24211b;

        public a() {
            this.f24211b = null;
            if (!g5.C2003c.g()) {
                throw new java.lang.IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
                this.f24211b = keyStore;
                keyStore.load(null);
            } catch (java.io.IOException | java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    public C2003c() {
        this(new g5.C2003c.a());
    }

    static boolean d(java.lang.String str) {
        g5.C2003c c2003c = new g5.C2003c();
        synchronized (f24206c) {
            try {
                if (c2003c.f(str)) {
                    return false;
                }
                e(str);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    static void e(java.lang.String str) {
        android.security.keystore.KeyGenParameterSpec.Builder keySize;
        android.security.keystore.KeyGenParameterSpec.Builder blockModes;
        android.security.keystore.KeyGenParameterSpec.Builder encryptionPaddings;
        android.security.keystore.KeyGenParameterSpec build;
        java.lang.String b9 = m5.r.b("android-keystore://", str);
        javax.crypto.KeyGenerator keyGenerator = javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keySize = androidx.security.crypto.f.a(b9, 3).setKeySize(256);
        blockModes = keySize.setBlockModes("GCM");
        encryptionPaddings = blockModes.setEncryptionPaddings("NoPadding");
        build = encryptionPaddings.build();
        keyGenerator.init(build);
        keyGenerator.generateKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g() {
        return android.os.Build.VERSION.SDK_INT >= 23;
    }

    private static void h() {
        try {
            java.lang.Thread.sleep((int) (java.lang.Math.random() * 40.0d));
        } catch (java.lang.InterruptedException unused) {
        }
    }

    private static Z4.a i(Z4.a aVar) {
        byte[] c9 = m5.p.c(10);
        byte[] bArr = new byte[0];
        if (java.util.Arrays.equals(c9, aVar.b(aVar.a(c9, bArr), bArr))) {
            return aVar;
        }
        throw new java.security.KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r3.toLowerCase(java.util.Locale.US).startsWith("android-keystore://") != false) goto L17;
     */
    @Override // Z4.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.f24208a     // Catch: java.lang.Throwable -> Le
            r1 = 1
            if (r0 == 0) goto L10
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            monitor-exit(r2)
            return r1
        Le:
            r3 = move-exception
            goto L26
        L10:
            java.lang.String r0 = r2.f24208a     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L23
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = r3.toLowerCase(r0)     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = "android-keystore://"
            boolean r3 = r3.startsWith(r0)     // Catch: java.lang.Throwable -> Le
            if (r3 == 0) goto L23
            goto L24
        L23:
            r1 = 0
        L24:
            monitor-exit(r2)
            return r1
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.C2003c.a(java.lang.String):boolean");
    }

    @Override // Z4.r
    public synchronized Z4.a b(java.lang.String str) {
        try {
            java.lang.String str2 = this.f24208a;
            if (str2 != null && !str2.equals(str)) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("this client is bound to %s, cannot load keys bound to %s", this.f24208a, str));
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return i(new g5.C2002b(m5.r.b("android-keystore://", str), this.f24209b));
    }

    synchronized boolean f(java.lang.String str) {
        java.lang.String b9;
        b9 = m5.r.b("android-keystore://", str);
        try {
        } catch (java.lang.NullPointerException unused) {
            android.util.Log.w(f24207d, "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                h();
                java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
                this.f24209b = keyStore;
                keyStore.load(null);
                return this.f24209b.containsAlias(b9);
            } catch (java.io.IOException e9) {
                throw new java.security.GeneralSecurityException(e9);
            }
        }
        return this.f24209b.containsAlias(b9);
    }

    private C2003c(g5.C2003c.a aVar) {
        this.f24208a = aVar.f24210a;
        this.f24209b = aVar.f24211b;
    }
}
