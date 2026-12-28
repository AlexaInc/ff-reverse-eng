package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1wSDK extends com.appsflyer.internal.AFh1ySDK {

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.internal.AFc1bSDK getCurrencyIso4217Code;
    private final boolean getRevenue;

    public AFh1wSDK(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1bSDK aFc1bSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFc1bSDK, "");
        this.getCurrencyIso4217Code = aFc1bSDK;
        this.getRevenue = true;
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void d(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (z9) {
            this.getCurrencyIso4217Code.equals().getRevenue("D", getRevenue(str, aFg1cSDK));
        }
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        if (z12) {
            this.getCurrencyIso4217Code.equals().getRevenue("E", getRevenue(str, aFg1cSDK));
        }
        if (z12) {
            this.getCurrencyIso4217Code.equals().getMonetizationNetwork(th);
        }
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void force(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.getCurrencyIso4217Code.equals().getRevenue("F", getRevenue(str, aFg1cSDK));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final boolean getShouldExtendMsg() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void i(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (z9) {
            this.getCurrencyIso4217Code.equals().getRevenue("I", getRevenue(str, aFg1cSDK));
        }
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void v(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (z9) {
            this.getCurrencyIso4217Code.equals().getRevenue("V", getRevenue(str, aFg1cSDK));
        }
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void w(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (z9) {
            this.getCurrencyIso4217Code.equals().getRevenue("W", getRevenue(str, aFg1cSDK));
        }
    }
}
