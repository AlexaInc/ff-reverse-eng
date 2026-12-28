package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFb1gSDK {

    @NotNull
    public final String getCurrencyIso4217Code;
    public final int getRevenue;

    public AFb1gSDK(int i5, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.getRevenue = i5;
        this.getCurrencyIso4217Code = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFb1gSDK)) {
            return false;
        }
        AFb1gSDK aFb1gSDK = (AFb1gSDK) obj;
        return this.getRevenue == aFb1gSDK.getRevenue && Intrinsics.a(this.getCurrencyIso4217Code, aFb1gSDK.getCurrencyIso4217Code);
    }

    public final int hashCode() {
        return (this.getRevenue * 31) + this.getCurrencyIso4217Code.hashCode();
    }

    @NotNull
    public final String toString() {
        return "AppSetIdModel(scope=" + this.getRevenue + ", id=" + this.getCurrencyIso4217Code + ")";
    }
}
