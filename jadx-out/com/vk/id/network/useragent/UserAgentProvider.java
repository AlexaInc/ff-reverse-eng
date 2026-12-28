package com.vk.id.network.useragent;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UserAgentProvider {

    @org.jetbrains.annotations.NotNull
    private final android.content.Context context;

    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i displaySize$delegate;

    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i packageInfo$delegate;

    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i userAgent$delegate;

    public UserAgentProvider(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.userAgent$delegate = s7.AbstractC3237j.a(new kotlin.jvm.functions.Function0() { // from class: g7.a
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                java.lang.String userAgent_delegate$lambda$0;
                userAgent_delegate$lambda$0 = com.vk.id.network.useragent.UserAgentProvider.userAgent_delegate$lambda$0(com.vk.id.network.useragent.UserAgentProvider.this);
                return userAgent_delegate$lambda$0;
            }
        });
        this.packageInfo$delegate = s7.AbstractC3237j.a(new kotlin.jvm.functions.Function0() { // from class: g7.b
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                android.content.pm.PackageInfo packageInfo_delegate$lambda$1;
                packageInfo_delegate$lambda$1 = com.vk.id.network.useragent.UserAgentProvider.packageInfo_delegate$lambda$1(com.vk.id.network.useragent.UserAgentProvider.this);
                return packageInfo_delegate$lambda$1;
            }
        });
        this.displaySize$delegate = s7.AbstractC3237j.a(new kotlin.jvm.functions.Function0() { // from class: g7.c
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                android.graphics.Point displaySize_delegate$lambda$3;
                displaySize_delegate$lambda$3 = com.vk.id.network.useragent.UserAgentProvider.displaySize_delegate$lambda$3(com.vk.id.network.useragent.UserAgentProvider.this);
                return displaySize_delegate$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.graphics.Point displaySize_delegate$lambda$3(com.vk.id.network.useragent.UserAgentProvider userAgentProvider) {
        java.lang.Object systemService = userAgentProvider.context.getSystemService("window");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        android.graphics.Point point = new android.graphics.Point();
        ((android.view.WindowManager) systemService).getDefaultDisplay().getRealSize(point);
        return point;
    }

    private final java.lang.String getAppBuild() {
        android.content.pm.PackageInfo packageInfo = getPackageInfo();
        java.lang.String l9 = packageInfo != null ? java.lang.Long.valueOf(K.a.a(packageInfo)).toString() : null;
        return l9 == null ? "" : l9;
    }

    private final java.lang.String getAppVersion() {
        android.content.pm.PackageInfo packageInfo = getPackageInfo();
        java.lang.String str = packageInfo != null ? packageInfo.versionName : null;
        return str == null ? "" : str;
    }

    private final android.graphics.Point getDisplaySize() {
        return (android.graphics.Point) this.displaySize$delegate.getValue();
    }

    private final android.content.pm.PackageInfo getPackageInfo() {
        return (android.content.pm.PackageInfo) this.packageInfo$delegate.getValue();
    }

    private final java.lang.String getPackageName() {
        return this.context.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.content.pm.PackageInfo packageInfo_delegate$lambda$1(com.vk.id.network.useragent.UserAgentProvider userAgentProvider) {
        try {
            return userAgentProvider.context.getPackageManager().getPackageInfo(userAgentProvider.context.getPackageName(), 0);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    private final java.lang.String toHumanReadableAscii(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i9 = 0;
        while (i9 < str.length()) {
            int codePointAt = str.codePointAt(i9);
            if (32 > codePointAt || codePointAt >= 127) {
                sb.append('?');
            } else {
                sb.appendCodePoint(codePointAt);
            }
            i9 += java.lang.Character.charCount(codePointAt);
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String userAgent_delegate$lambda$0(com.vk.id.network.useragent.UserAgentProvider userAgentProvider) {
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format(java.util.Locale.US, "%s/%s-%s (Android %s; SDK %d; %s; %s %s; %s; %dx%d)", java.util.Arrays.copyOf(new java.lang.Object[]{"VKID_2.7.1(" + userAgentProvider.getPackageName() + ")", userAgentProvider.getAppVersion(), userAgentProvider.getAppBuild(), android.os.Build.VERSION.RELEASE, java.lang.Integer.valueOf(android.os.Build.VERSION.SDK_INT), android.os.Build.SUPPORTED_ABIS[0], android.os.Build.MANUFACTURER, android.os.Build.MODEL, java.lang.System.getProperty("user.language"), java.lang.Integer.valueOf(java.lang.Math.max(userAgentProvider.getDisplaySize().x, userAgentProvider.getDisplaySize().y)), java.lang.Integer.valueOf(java.lang.Math.min(userAgentProvider.getDisplaySize().x, userAgentProvider.getDisplaySize().y))}, 11));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return userAgentProvider.toHumanReadableAscii(format);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getUserAgent$network_release() {
        return (java.lang.String) this.userAgent$delegate.getValue();
    }
}
