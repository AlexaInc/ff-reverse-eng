package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VersionedBrowserMatcher implements com.vk.id.internal.auth.web.BrowserMatcher {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.internal.auth.web.BrowserMatcher ANY_BROWSER;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher CHROME_BROWSER;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher CHROME_CUSTOM_TAB;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher FIREFOX_BROWSER;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher FIREFOX_CUSTOM_TAB;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher SAMSUNG_BROWSER;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher SAMSUNG_CUSTOM_TAB;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String mPackageName;

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.String> mSignatureHashes;
    private final boolean mUsingCustomTab;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.web.VersionRange mVersionRange;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionedBrowserMatcher.Companion Companion = new com.vk.id.internal.auth.web.VersionedBrowserMatcher.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        java.util.Set<java.lang.String> set = com.vk.id.internal.auth.web.Browsers$Chrome.SIGNATURE_SET;
        com.vk.id.internal.auth.web.VersionRange.Companion companion = com.vk.id.internal.auth.web.VersionRange.Companion;
        CHROME_CUSTOM_TAB = new com.vk.id.internal.auth.web.VersionedBrowserMatcher("com.android.chrome", set, true, companion.atLeast(com.vk.id.internal.auth.web.Browsers$Chrome.MINIMUM_VERSION_FOR_CUSTOM_TAB));
        com.vk.id.internal.auth.web.VersionRange versionRange = com.vk.id.internal.auth.web.VersionRange.ANY_VERSION;
        CHROME_BROWSER = new com.vk.id.internal.auth.web.VersionedBrowserMatcher("com.android.chrome", set, false, versionRange);
        java.util.Set<java.lang.String> set2 = com.vk.id.internal.auth.web.Browsers$Firefox.SIGNATURE_SET;
        FIREFOX_CUSTOM_TAB = new com.vk.id.internal.auth.web.VersionedBrowserMatcher("org.mozilla.firefox", set2, true, companion.atLeast(com.vk.id.internal.auth.web.Browsers$Firefox.MINIMUM_VERSION_FOR_CUSTOM_TAB));
        FIREFOX_BROWSER = new com.vk.id.internal.auth.web.VersionedBrowserMatcher("org.mozilla.firefox", set2, false, versionRange);
        java.util.Set<java.lang.String> set3 = com.vk.id.internal.auth.web.Browsers$SBrowser.SIGNATURE_SET;
        SAMSUNG_BROWSER = new com.vk.id.internal.auth.web.VersionedBrowserMatcher("com.sec.android.app.sbrowser", set3, false, versionRange);
        ANY_BROWSER = new com.vk.id.internal.auth.web.BrowserMatcher() { // from class: com.vk.id.internal.auth.web.VersionedBrowserMatcher$Companion$ANY_BROWSER$1
        };
        SAMSUNG_CUSTOM_TAB = new com.vk.id.internal.auth.web.VersionedBrowserMatcher("com.sec.android.app.sbrowser", set3, true, companion.atLeast(com.vk.id.internal.auth.web.Browsers$SBrowser.MINIMUM_VERSION_FOR_CUSTOM_TAB));
    }

    public VersionedBrowserMatcher(@org.jetbrains.annotations.NotNull java.lang.String mPackageName, @org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> mSignatureHashes, boolean z9, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.web.VersionRange mVersionRange) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mPackageName, "mPackageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mSignatureHashes, "mSignatureHashes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mVersionRange, "mVersionRange");
        this.mPackageName = mPackageName;
        this.mSignatureHashes = mSignatureHashes;
        this.mUsingCustomTab = z9;
        this.mVersionRange = mVersionRange;
    }

    public boolean matches(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.web.BrowserDescriptor descriptor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return kotlin.jvm.internal.Intrinsics.a(this.mPackageName, descriptor.getPackageName()) && this.mUsingCustomTab == descriptor.getUseCustomTab() && this.mVersionRange.matches(descriptor.getVersion()) && kotlin.jvm.internal.Intrinsics.a(this.mSignatureHashes, descriptor.getSignatureHashes());
    }
}
