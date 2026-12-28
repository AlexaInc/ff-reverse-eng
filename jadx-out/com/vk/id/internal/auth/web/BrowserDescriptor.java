package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class BrowserDescriptor {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String packageName;

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.String> signatureHashes;
    private final boolean useCustomTab;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String version;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.BrowserDescriptor.Companion Companion = new com.vk.id.internal.auth.web.BrowserDescriptor.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String generateSignatureHash(@org.jetbrains.annotations.NotNull android.content.pm.Signature signature) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signature, "signature");
            try {
                return android.util.Base64.encodeToString(java.security.MessageDigest.getInstance("SHA-512").digest(signature.toByteArray()), 10);
            } catch (java.security.NoSuchAlgorithmException e9) {
                com.vk.id.internal.auth.web.BrowserDescriptor.logger.error("Can't generate signature hash", e9);
                throw new java.lang.IllegalStateException("Platform does not supportSHA-512 hashing");
            }
        }

        @org.jetbrains.annotations.NotNull
        public final java.util.Set<java.lang.String> generateSignatureHashes(@org.jetbrains.annotations.NotNull android.content.pm.Signature[] signatures) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signatures, "signatures");
            java.util.HashSet hashSet = new java.util.HashSet();
            for (android.content.pm.Signature signature : signatures) {
                hashSet.add(generateSignatureHash(signature));
            }
            return hashSet;
        }

        private Companion() {
        }
    }

    static {
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.internal.auth.web.BrowserDescriptor.Companion.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        logger = internalVKIDLog.createLoggerForTag(simpleName);
    }

    public BrowserDescriptor(@org.jetbrains.annotations.NotNull java.lang.String packageName, @org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> signatureHashes, @org.jetbrains.annotations.NotNull java.lang.String version, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signatureHashes, "signatureHashes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
        this.packageName = packageName;
        this.signatureHashes = signatureHashes;
        this.version = version;
        this.useCustomTab = z9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof com.vk.id.internal.auth.web.BrowserDescriptor)) {
            com.vk.id.internal.auth.web.BrowserDescriptor browserDescriptor = (com.vk.id.internal.auth.web.BrowserDescriptor) obj;
            if (kotlin.jvm.internal.Intrinsics.a(this.packageName, browserDescriptor.packageName) && kotlin.jvm.internal.Intrinsics.a(this.version, browserDescriptor.version) && this.useCustomTab == browserDescriptor.useCustomTab && kotlin.jvm.internal.Intrinsics.a(this.signatureHashes, browserDescriptor.signatureHashes)) {
                return true;
            }
        }
        return false;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getPackageName() {
        return this.packageName;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Set<java.lang.String> getSignatureHashes() {
        return this.signatureHashes;
    }

    public final boolean getUseCustomTab() {
        return this.useCustomTab;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode = (((this.packageName.hashCode() * 92821) + this.version.hashCode()) * 92821) + (this.useCustomTab ? 1 : 0);
        java.util.Iterator<java.lang.String> it = this.signatureHashes.iterator();
        while (it.hasNext()) {
            hashCode = (hashCode * 92821) + it.next().hashCode();
        }
        return hashCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BrowserDescriptor(@org.jetbrains.annotations.NotNull android.content.pm.PackageInfo r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "packageInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = r5.packageName
            java.lang.String r1 = "packageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.vk.id.internal.auth.web.BrowserDescriptor$Companion r1 = com.vk.id.internal.auth.web.BrowserDescriptor.Companion
            android.content.pm.Signature[] r2 = r5.signatures
            java.lang.String r3 = "signatures"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.util.Set r1 = r1.generateSignatureHashes(r2)
            java.lang.String r5 = r5.versionName
            java.lang.String r2 = "versionName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            r4.<init>(r0, r1, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.internal.auth.web.BrowserDescriptor.<init>(android.content.pm.PackageInfo, boolean):void");
    }
}
