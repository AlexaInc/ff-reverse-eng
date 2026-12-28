package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class BrowserSelector {
    public static final int $stable;

    @org.jetbrains.annotations.NotNull
    private static final java.lang.String ACTION_CUSTOM_TABS_CONNECTION;

    @org.jetbrains.annotations.NotNull
    private static final android.content.Intent BROWSER_INTENT;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.BrowserSelector INSTANCE = new com.vk.id.internal.auth.web.BrowserSelector();

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.logger.InternalVKIDLogger logger;

    static {
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.internal.auth.web.BrowserSelector.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        logger = internalVKIDLog.createLoggerForTag(simpleName);
        java.lang.String str = "android.support.customtabs.action.CustomTabsService";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        ACTION_CUSTOM_TABS_CONNECTION = str;
        android.content.Intent addCategory = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("http://www.example.com")).addCategory("android.intent.category.BROWSABLE");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(addCategory, "addCategory(...)");
        BROWSER_INTENT = addCategory;
        $stable = 8;
    }

    private BrowserSelector() {
    }

    private final boolean hasWarmupService(com.vk.id.internal.context.InternalVKIDPackageManager internalVKIDPackageManager, java.lang.String str) {
        android.content.Intent intent = new android.content.Intent();
        intent.setAction(ACTION_CUSTOM_TABS_CONNECTION);
        intent.setPackage(str);
        return internalVKIDPackageManager.resolveService(intent, 0) != null;
    }

    private final boolean isFullBrowser(android.content.pm.ResolveInfo resolveInfo) {
        if (!resolveInfo.filter.hasAction("android.intent.action.VIEW") || !resolveInfo.filter.hasCategory("android.intent.category.BROWSABLE") || resolveInfo.filter.schemesIterator() == null || resolveInfo.filter.authoritiesIterator() != null) {
            return false;
        }
        java.util.Iterator<java.lang.String> schemesIterator = resolveInfo.filter.schemesIterator();
        boolean z9 = false;
        boolean z10 = false;
        while (schemesIterator.hasNext()) {
            java.lang.String next = schemesIterator.next();
            z9 |= kotlin.jvm.internal.Intrinsics.a("http", next);
            z10 |= kotlin.jvm.internal.Intrinsics.a("https", next);
            if (z9 && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[SYNTHETIC] */
    @android.annotation.SuppressLint({"PackageManagerGetSignatures"})
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.vk.id.internal.auth.web.BrowserDescriptor> getAllBrowsers(@org.jetbrains.annotations.NotNull com.vk.id.internal.context.InternalVKIDPackageManager r12) {
        /*
            r11 = this;
            java.lang.String r0 = "packageName"
            java.lang.String r1 = "pm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            r4 = 64
            if (r2 < r3) goto L18
            r2 = 131136(0x20040, float:1.8376E-40)
            goto L1a
        L18:
            r2 = 64
        L1a:
            android.content.Intent r3 = com.vk.id.internal.auth.web.BrowserSelector.BROWSER_INTENT
            r5 = 0
            android.content.pm.ResolveInfo r6 = r12.resolveActivity(r3, r5)
            if (r6 == 0) goto L28
            android.content.pm.ActivityInfo r6 = r6.activityInfo
            java.lang.String r6 = r6.packageName
            goto L29
        L28:
            r6 = 0
        L29:
            java.util.List r2 = r12.queryIntentActivities(r3, r2)
            java.util.Iterator r2 = r2.iterator()
        L31:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L95
            java.lang.Object r3 = r2.next()
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            boolean r7 = r11.isFullBrowser(r3)
            if (r7 != 0) goto L44
            goto L31
        L44:
            android.content.pm.ActivityInfo r7 = r3.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r7 = r7.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.pm.PackageInfo r7 = r12.getPackageInfo(r7, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.pm.ActivityInfo r8 = r3.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r8 = r8.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            boolean r8 = r11.hasWarmupService(r12, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r8 == 0) goto L75
            com.vk.id.internal.auth.web.BrowserDescriptor r8 = new com.vk.id.internal.auth.web.BrowserDescriptor     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r9 = 1
            r8.<init>(r7, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.pm.ActivityInfo r10 = r3.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r10 = r10.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            boolean r10 = kotlin.jvm.internal.Intrinsics.a(r10, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r10 == 0) goto L72
            r1.add(r5, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            goto L76
        L70:
            r3 = move-exception
            goto L8d
        L72:
            r1.add(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
        L75:
            r9 = 0
        L76:
            com.vk.id.internal.auth.web.BrowserDescriptor r8 = new com.vk.id.internal.auth.web.BrowserDescriptor     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r8.<init>(r7, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.pm.ActivityInfo r3 = r3.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r3 = r3.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r3 == 0) goto L89
            r1.add(r9, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            goto L31
        L89:
            r1.add(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            goto L31
        L8d:
            com.vk.id.logger.InternalVKIDLogger r7 = com.vk.id.internal.auth.web.BrowserSelector.logger
            java.lang.String r8 = "Can't generate browser descriptor without the package info"
            r7.error(r8, r3)
            goto L31
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.internal.auth.web.BrowserSelector.getAllBrowsers(com.vk.id.internal.context.InternalVKIDPackageManager):java.util.List");
    }
}
