package com.vk.id.internal.auth.pkce;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class PkceGeneratorSHA256 {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.pkce.PkceGeneratorSHA256.Companion Companion = new com.vk.id.internal.auth.pkce.PkceGeneratorSHA256.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PkceGeneratorSHA256() {
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.internal.auth.pkce.PkceGeneratorSHA256.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logger = internalVKIDLog.createLoggerForTag(simpleName);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String deriveCodeVerifierChallenge(@org.jetbrains.annotations.NotNull java.lang.String codeVerifier) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            java.nio.charset.Charset forName = java.nio.charset.Charset.forName("ISO_8859_1");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
            byte[] bytes = codeVerifier.getBytes(forName);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            return android.util.Base64.encodeToString(messageDigest.digest(), 11);
        } catch (java.io.UnsupportedEncodingException e9) {
            this.logger.error("Can't encode codeVerifier", e9);
            throw new java.lang.IllegalStateException("ISO_8859_1 encoding not supported", e9);
        } catch (java.security.NoSuchAlgorithmException e10) {
            this.logger.error("SHA-256 algorithm not available", e10);
            return codeVerifier;
        }
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String generateRandomCodeVerifier(@org.jetbrains.annotations.NotNull java.security.SecureRandom entropySource) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entropySource, "entropySource");
        byte[] bArr = new byte[128];
        entropySource.nextBytes(bArr);
        java.lang.String encodeToString = android.util.Base64.encodeToString(bArr, 11);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        return encodeToString;
    }
}
