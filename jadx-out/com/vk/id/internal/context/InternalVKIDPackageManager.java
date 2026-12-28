package com.vk.id.internal.context;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InternalVKIDPackageManager {
    @org.jetbrains.annotations.NotNull
    android.content.pm.PackageInfo getPackageInfo(@org.jetbrains.annotations.NotNull java.lang.String str, int i9);

    @org.jetbrains.annotations.NotNull
    java.util.List<android.content.pm.ResolveInfo> queryIntentActivities(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9);

    @org.jetbrains.annotations.NotNull
    java.util.List<android.content.pm.ResolveInfo> queryIntentServices(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9);

    android.content.pm.ResolveInfo resolveActivity(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9);

    android.content.pm.ResolveInfo resolveService(@org.jetbrains.annotations.NotNull android.content.Intent intent, int i9);
}
