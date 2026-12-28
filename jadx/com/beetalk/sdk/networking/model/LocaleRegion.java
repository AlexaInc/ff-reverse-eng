package com.beetalk.sdk.networking.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocaleRegion {

    @NotNull
    public static final String BR = "br";

    @NotNull
    public static final String CN = "cn";

    @NotNull
    public static final LocaleRegion INSTANCE = new LocaleRegion();

    @NotNull
    public static final String KR = "kr";

    @NotNull
    public static final String TR = "tr";

    @NotNull
    public static final String US = "us";

    @NotNull
    public static final String VN = "vn";

    private LocaleRegion() {
    }

    public final boolean a(String str, String... strArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "regions");
        for (String str2 : strArr) {
            if (StringsKt.y(str, str2, true)) {
                return true;
            }
        }
        return false;
    }
}
