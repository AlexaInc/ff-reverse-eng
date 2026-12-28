package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1vSDK implements com.appsflyer.internal.AFd1wSDK {

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.internal.AFd1zSDK getRevenue;

    public AFd1vSDK(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFd1zSDK aFd1zSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFd1zSDK, "");
        this.getRevenue = aFd1zSDK;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final void getRevenue(@org.jetbrains.annotations.NotNull byte[] bArr, java.util.Map<java.lang.String, java.lang.String> map, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "");
        if (new com.appsflyer.internal.AFd1qSDK(bArr, map, 2000).getRevenue()) {
            this.getRevenue.getCurrencyIso4217Code();
        }
    }
}
