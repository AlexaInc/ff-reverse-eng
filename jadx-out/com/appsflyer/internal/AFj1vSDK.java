package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1vSDK implements com.appsflyer.internal.AFj1ySDK {
    private static android.content.pm.ProviderInfo A_(android.content.Context context) {
        android.content.pm.PackageManager.ComponentInfoFlags of;
        android.content.pm.ProviderInfo resolveContentProvider;
        try {
            if (android.os.Build.VERSION.SDK_INT < 33) {
                return context.getPackageManager().resolveContentProvider("com.huawei.appmarket.commondata", 0);
            }
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            of = android.content.pm.PackageManager.ComponentInfoFlags.of(0L);
            resolveContentProvider = packageManager.resolveContentProvider("com.huawei.appmarket.commondata", of);
            return resolveContentProvider;
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger aFLogger = com.appsflyer.AFLogger.INSTANCE;
            com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.REFERRER;
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, message, th, false, false, false, false, 96, null);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFj1ySDK
    public final boolean AFAdRevenueData(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        return A_(context) != null;
    }

    @Override // com.appsflyer.internal.AFj1ySDK
    public final boolean getMonetizationNetwork(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        android.content.pm.ProviderInfo A_ = A_(context);
        if (A_ == null) {
            return false;
        }
        try {
            return new com.huawei.appgallery.serviceverifykit.api.ServiceVerifyKit.PkgVerifyBuilder(context).setPackageName(((android.content.pm.PackageItemInfo) A_).packageName).setCertChainKey("com.huawei.appgallery.sign_certchain").setCertSignerKey("com.huawei.appgallery.fingerprint_signature").addLegacyInfo("com.huawei.appmarket", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212").addLegacyInfo("com.huawei.appmarket", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F").isValidPkg();
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger aFLogger = com.appsflyer.AFLogger.INSTANCE;
            com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.REFERRER;
            java.lang.String message = th.getMessage();
            com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, message == null ? "" : message, th, false, false, false, false, 96, null);
            return false;
        }
    }
}
