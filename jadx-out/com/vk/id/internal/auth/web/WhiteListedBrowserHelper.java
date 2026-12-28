package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class WhiteListedBrowserHelper {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.WhiteListedBrowserHelper INSTANCE = new com.vk.id.internal.auth.web.WhiteListedBrowserHelper();

    @org.jetbrains.annotations.NotNull
    private static final java.util.List<com.vk.id.internal.auth.web.VersionedBrowserMatcher> WHITE_LIST = kotlin.collections.CollectionsKt.n(com.vk.id.internal.auth.web.VersionedBrowserMatcher.CHROME_BROWSER, com.vk.id.internal.auth.web.VersionedBrowserMatcher.CHROME_CUSTOM_TAB, com.vk.id.internal.auth.web.VersionedBrowserMatcher.FIREFOX_CUSTOM_TAB, com.vk.id.internal.auth.web.VersionedBrowserMatcher.FIREFOX_BROWSER, com.vk.id.internal.auth.web.VersionedBrowserMatcher.SAMSUNG_BROWSER, com.vk.id.internal.auth.web.VersionedBrowserMatcher.SAMSUNG_CUSTOM_TAB);
    public static final int $stable = 8;

    private WhiteListedBrowserHelper() {
    }

    public final com.vk.id.internal.auth.web.BrowserDescriptor selectBestBrowser(@org.jetbrains.annotations.NotNull com.vk.id.internal.context.InternalVKIDPackageManager pm) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pm, "pm");
        try {
            java.util.List<com.vk.id.internal.auth.web.BrowserDescriptor> allBrowsers = com.vk.id.internal.auth.web.BrowserSelector.INSTANCE.getAllBrowsers(pm);
            for (com.vk.id.internal.auth.web.BrowserDescriptor browserDescriptor : allBrowsers) {
                java.util.Iterator<com.vk.id.internal.auth.web.VersionedBrowserMatcher> it = WHITE_LIST.iterator();
                while (it.hasNext()) {
                    if (it.next().matches(browserDescriptor)) {
                        return browserDescriptor;
                    }
                }
            }
            if (allBrowsers.isEmpty()) {
                return null;
            }
            return allBrowsers.get(0);
        } catch (java.lang.Exception e9) {
            android.util.Log.e("BrowserSelector", "Exception in select browser", e9);
            return null;
        }
    }
}
