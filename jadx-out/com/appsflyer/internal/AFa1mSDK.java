package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFa1mSDK {
    public final com.appsflyer.deeplink.DeepLink getCurrencyIso4217Code;
    private final boolean getRevenue;

    public AFa1mSDK(boolean z9, com.appsflyer.deeplink.DeepLink deepLink) {
        this.getRevenue = z9;
        this.getCurrencyIso4217Code = deepLink;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFa1mSDK)) {
            return false;
        }
        com.appsflyer.internal.AFa1mSDK aFa1mSDK = (com.appsflyer.internal.AFa1mSDK) obj;
        return this.getRevenue == aFa1mSDK.getRevenue && kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, aFa1mSDK.getCurrencyIso4217Code);
    }

    public final boolean getCurrencyIso4217Code() {
        return this.getRevenue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final int hashCode() {
        boolean z9 = this.getRevenue;
        ?? r02 = z9;
        if (z9) {
            r02 = 1;
        }
        int i9 = r02 * 31;
        com.appsflyer.deeplink.DeepLink deepLink = this.getCurrencyIso4217Code;
        return i9 + (deepLink == null ? 0 : deepLink.hashCode());
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "DdlResponse(secondPing=" + this.getRevenue + ", deepLink=" + this.getCurrencyIso4217Code + ")";
    }

    public /* synthetic */ AFa1mSDK(boolean z9, com.appsflyer.deeplink.DeepLink deepLink, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? true : z9, (i9 & 2) != 0 ? null : deepLink);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AFa1mSDK() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}
