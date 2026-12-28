package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class SilentAuthInfoUtils {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.app.SilentAuthInfoUtils INSTANCE = new com.vk.id.internal.auth.app.SilentAuthInfoUtils();

    private SilentAuthInfoUtils() {
    }

    private final java.lang.String calculateDigest(com.vk.id.internal.context.InternalVKIDPackageManager internalVKIDPackageManager, java.lang.String str, kotlin.jvm.functions.Function1<? super android.content.pm.Signature, java.lang.String> function1) {
        try {
            android.content.pm.Signature[] signatures = internalVKIDPackageManager.getPackageInfo(str, 64).signatures;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(signatures, "signatures");
            android.content.pm.Signature signature = (android.content.pm.Signature) kotlin.collections.AbstractC2701j.z(signatures);
            if (signature != null) {
                return (java.lang.String) function1.invoke(signature);
            }
        } catch (java.lang.Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String calculateDigestHex$lambda$1(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        java.math.BigInteger bigInteger = new java.math.BigInteger(1, bytes);
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("%0" + (bytes.length << 1) + "X", java.util.Arrays.copyOf(new java.lang.Object[]{bigInteger}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        java.util.Locale ENGLISH = java.util.Locale.ENGLISH;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        java.lang.String lowerCase = format.toLowerCase(ENGLISH);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final java.lang.String calculateDigestHex(@org.jetbrains.annotations.NotNull com.vk.id.internal.context.InternalVKIDPackageManager packageManager, @org.jetbrains.annotations.NotNull java.lang.String pkg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pkg, "pkg");
        return calculateDigest(packageManager, pkg, new com.vk.id.internal.auth.app.SilentAuthInfoUtils$calculateDigestHex$1(INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String calculateDigestHex(android.content.pm.Signature signature) {
        return calculateDigest(signature, new kotlin.jvm.functions.Function1() { // from class: c7.a
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.String calculateDigestHex$lambda$1;
                calculateDigestHex$lambda$1 = com.vk.id.internal.auth.app.SilentAuthInfoUtils.calculateDigestHex$lambda$1((byte[]) obj);
                return calculateDigestHex$lambda$1;
            }
        });
    }

    private final java.lang.String calculateDigest(android.content.pm.Signature signature, kotlin.jvm.functions.Function1<? super byte[], java.lang.String> function1) {
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA");
        messageDigest.update(signature.toByteArray());
        byte[] digest = messageDigest.digest();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        return (java.lang.String) function1.invoke(digest);
    }
}
