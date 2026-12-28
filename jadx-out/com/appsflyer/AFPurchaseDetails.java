package com.appsflyer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFPurchaseDetails {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String productId;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String purchaseToken;

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.AFPurchaseType purchaseType;

    public AFPurchaseDetails(@org.jetbrains.annotations.NotNull com.appsflyer.AFPurchaseType aFPurchaseType, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFPurchaseType, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        this.purchaseType = aFPurchaseType;
        this.purchaseToken = str;
        this.productId = str2;
    }

    public static /* synthetic */ com.appsflyer.AFPurchaseDetails copy$default(com.appsflyer.AFPurchaseDetails aFPurchaseDetails, com.appsflyer.AFPurchaseType aFPurchaseType, java.lang.String str, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            aFPurchaseType = aFPurchaseDetails.purchaseType;
        }
        if ((i9 & 2) != 0) {
            str = aFPurchaseDetails.purchaseToken;
        }
        if ((i9 & 4) != 0) {
            str2 = aFPurchaseDetails.productId;
        }
        return aFPurchaseDetails.copy(aFPurchaseType, str, str2);
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.AFPurchaseType component1() {
        return this.purchaseType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return this.purchaseToken;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return this.productId;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.AFPurchaseDetails copy(@org.jetbrains.annotations.NotNull com.appsflyer.AFPurchaseType aFPurchaseType, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFPurchaseType, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        return new com.appsflyer.AFPurchaseDetails(aFPurchaseType, str, str2);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.AFPurchaseDetails)) {
            return false;
        }
        com.appsflyer.AFPurchaseDetails aFPurchaseDetails = (com.appsflyer.AFPurchaseDetails) obj;
        return this.purchaseType == aFPurchaseDetails.purchaseType && kotlin.jvm.internal.Intrinsics.a(this.purchaseToken, aFPurchaseDetails.purchaseToken) && kotlin.jvm.internal.Intrinsics.a(this.productId, aFPurchaseDetails.productId);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getProductId() {
        return this.productId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getPurchaseToken() {
        return this.purchaseToken;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.AFPurchaseType getPurchaseType() {
        return this.purchaseType;
    }

    public final int hashCode() {
        return (((this.purchaseType.hashCode() * 31) + this.purchaseToken.hashCode()) * 31) + this.productId.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "AFPurchaseDetails(purchaseType=" + this.purchaseType + ", purchaseToken=" + this.purchaseToken + ", productId=" + this.productId + ")";
    }
}
