package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocaleRegion {

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String BR = "br";

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String CN = "cn";

    @org.jetbrains.annotations.NotNull
    public static final com.beetalk.sdk.networking.model.LocaleRegion INSTANCE = new com.beetalk.sdk.networking.model.LocaleRegion();

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String KR = "kr";

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String TR = "tr";

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String US = "us";

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String VN = "vn";

    private LocaleRegion() {
    }

    public final boolean a(java.lang.String str, java.lang.String... regions) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(regions, "regions");
        for (java.lang.String str2 : regions) {
            if (kotlin.text.StringsKt.y(str, str2, true)) {
                return true;
            }
        }
        return false;
    }
}
