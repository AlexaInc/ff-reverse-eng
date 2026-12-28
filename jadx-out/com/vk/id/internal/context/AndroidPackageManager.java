package com.vk.id.internal.context;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AndroidPackageManager implements com.vk.id.internal.context.InternalVKIDPackageManager {

    @org.jetbrains.annotations.NotNull
    private final android.content.pm.PackageManager packageManager;

    public AndroidPackageManager(@org.jetbrains.annotations.NotNull android.content.pm.PackageManager packageManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.packageManager = packageManager;
    }

    @Override // com.vk.id.internal.context.InternalVKIDPackageManager
    @org.jetbrains.annotations.NotNull
    public android.content.pm.PackageInfo getPackageInfo(@org.jetbrains.annotations.NotNull java.lang.String packageName, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        android.content.pm.PackageInfo packageInfo = this.packageManager.getPackageInfo(packageName, i9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
        return packageInfo;
    }

    @Override // com.vk.id.internal.context.InternalVKIDPackageManager
    @android.annotation.SuppressLint({"QueryPermissionsNeeded"})
    @org.jetbrains.annotations.NotNull
    public java.util.List<android.content.pm.ResolveInfo> queryIntentActivities(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        java.util.List<android.content.pm.ResolveInfo> queryIntentActivities = this.packageManager.queryIntentActivities(intent, i9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
        return queryIntentActivities;
    }

    @Override // com.vk.id.internal.context.InternalVKIDPackageManager
    @android.annotation.SuppressLint({"QueryPermissionsNeeded"})
    @org.jetbrains.annotations.NotNull
    public java.util.List<android.content.pm.ResolveInfo> queryIntentServices(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        java.util.List<android.content.pm.ResolveInfo> queryIntentServices = this.packageManager.queryIntentServices(intent, i9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(queryIntentServices, "queryIntentServices(...)");
        return queryIntentServices;
    }

    @Override // com.vk.id.internal.context.InternalVKIDPackageManager
    public android.content.pm.ResolveInfo resolveActivity(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        return this.packageManager.resolveActivity(intent, i9);
    }

    @Override // com.vk.id.internal.context.InternalVKIDPackageManager
    public android.content.pm.ResolveInfo resolveService(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        return this.packageManager.resolveService(intent, i9);
    }
}
