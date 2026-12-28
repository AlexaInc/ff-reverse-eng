package com.garena.pay.android;

@kotlin.Metadata
/* renamed from: com.garena.pay.android.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1159a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15036a;

    /* renamed from: b, reason: collision with root package name */
    private final com.android.billingclient.api.C1016p f15037b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f15038c;

    @kotlin.Metadata
    /* renamed from: com.garena.pay.android.a$a, reason: collision with other inner class name */
    public static final class C0247a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f15039a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f15040b;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.List f15041c;

        /* renamed from: d, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.c f15042d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f15043e;

        /* renamed from: f, reason: collision with root package name */
        private final long f15044f;

        /* renamed from: g, reason: collision with root package name */
        private final java.lang.String f15045g;

        /* renamed from: h, reason: collision with root package name */
        private final int f15046h;

        /* renamed from: i, reason: collision with root package name */
        private final java.lang.String f15047i;

        /* renamed from: j, reason: collision with root package name */
        private final int f15048j;

        public C0247a(@org.jetbrains.annotations.NotNull com.android.billingclient.api.C1016p.e subscriptionOfferDetails) {
            com.android.billingclient.api.C1016p.c b9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subscriptionOfferDetails, "subscriptionOfferDetails");
            this.f15039a = subscriptionOfferDetails.b();
            java.lang.String d9 = subscriptionOfferDetails.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(d9, "getOfferToken(...)");
            this.f15040b = d9;
            java.util.List c9 = subscriptionOfferDetails.c();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(c9, "getOfferTags(...)");
            this.f15041c = c9;
            b9 = com.garena.pay.android.F.b(subscriptionOfferDetails);
            this.f15042d = b9;
            java.lang.String c10 = b9.c();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(c10, "getFormattedPrice(...)");
            this.f15043e = c10;
            this.f15044f = b9.d();
            java.lang.String e9 = b9.e();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(e9, "getPriceCurrencyCode(...)");
            this.f15045g = e9;
            this.f15046h = b9.a();
            java.lang.String b10 = b9.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(b10, "getBillingPeriod(...)");
            this.f15047i = b10;
            this.f15048j = b9.f();
        }

        public final java.lang.String a() {
            return this.f15045g;
        }

        public final java.lang.String b() {
            return this.f15039a;
        }

        public final java.lang.String c() {
            return this.f15043e;
        }

        public final long d() {
            return this.f15044f;
        }

        public final java.lang.String e() {
            return this.f15040b;
        }
    }

    public C1159a(@org.jetbrains.annotations.NotNull java.lang.String id, @org.jetbrains.annotations.NotNull java.util.List<com.android.billingclient.api.C1016p.e> subscriptionOfferDetailsList, @org.jetbrains.annotations.NotNull com.android.billingclient.api.C1016p productDetails) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subscriptionOfferDetailsList, "subscriptionOfferDetailsList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        this.f15036a = id;
        this.f15037b = productDetails;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = subscriptionOfferDetailsList.iterator();
        while (it.hasNext()) {
            com.garena.pay.android.C1159a.C0247a a9 = a((com.android.billingclient.api.C1016p.e) it.next());
            if (a9 != null) {
                arrayList.add(a9);
            }
        }
        this.f15038c = arrayList;
    }

    private final com.garena.pay.android.C1159a.C0247a a(com.android.billingclient.api.C1016p.e eVar) {
        if (eVar.e().a().isEmpty()) {
            return null;
        }
        java.lang.String d9 = eVar.d();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(d9, "getOfferToken(...)");
        if (d9.length() == 0) {
            return null;
        }
        return new com.garena.pay.android.C1159a.C0247a(eVar);
    }

    public final java.util.List b() {
        return this.f15038c;
    }
}
