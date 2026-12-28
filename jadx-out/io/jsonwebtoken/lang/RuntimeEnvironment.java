package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RuntimeEnvironment {
    private static final java.util.concurrent.atomic.AtomicBoolean bcLoaded = new java.util.concurrent.atomic.AtomicBoolean(false);
    private static final java.lang.String BC_PROVIDER_CLASS_NAME = "org.bouncycastle.jce.provider.BouncyCastleProvider";
    public static final boolean BOUNCY_CASTLE_AVAILABLE = io.jsonwebtoken.lang.Classes.isAvailable(BC_PROVIDER_CLASS_NAME);

    static {
        enableBouncyCastleIfPossible();
    }

    private RuntimeEnvironment() {
    }

    public static void enableBouncyCastleIfPossible() {
        if (!BOUNCY_CASTLE_AVAILABLE || bcLoaded.get()) {
            return;
        }
        try {
            java.lang.Class forName = io.jsonwebtoken.lang.Classes.forName(BC_PROVIDER_CLASS_NAME);
            for (java.security.Provider provider : java.security.Security.getProviders()) {
                if (forName.isInstance(provider)) {
                    bcLoaded.set(true);
                    return;
                }
            }
            java.security.Security.addProvider((java.security.Provider) io.jsonwebtoken.lang.Classes.newInstance(forName));
            bcLoaded.set(true);
        } catch (io.jsonwebtoken.lang.UnknownClassException unused) {
        }
    }
}
