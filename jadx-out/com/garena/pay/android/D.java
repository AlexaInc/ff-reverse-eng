package com.garena.pay.android;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class D extends com.garena.pay.android.E {

    /* renamed from: g, reason: collision with root package name */
    private final long f15019g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f15020h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f15021i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(@org.jetbrains.annotations.NotNull com.android.billingclient.api.C1016p productDetails, @org.jetbrains.annotations.NotNull com.android.billingclient.api.C1016p.b oneTimePurchaseOfferDetails) {
        super(productDetails, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(oneTimePurchaseOfferDetails, "oneTimePurchaseOfferDetails");
        this.f15019g = oneTimePurchaseOfferDetails.c();
        java.lang.String a9 = oneTimePurchaseOfferDetails.a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "getFormattedPrice(...)");
        this.f15020h = a9;
        java.lang.String d9 = oneTimePurchaseOfferDetails.d();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(d9, "getPriceCurrencyCode(...)");
        this.f15021i = d9;
    }

    public final java.lang.String g() {
        return this.f15021i;
    }

    public final java.lang.String h() {
        return this.f15020h;
    }

    public final long i() {
        return this.f15019g;
    }
}
