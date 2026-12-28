package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1016p {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f12819a;

    /* renamed from: b, reason: collision with root package name */
    private final org.json.JSONObject f12820b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f12821c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f12822d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f12823e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f12824f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f12825g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f12826h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f12827i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.List f12828j;

    /* renamed from: k, reason: collision with root package name */
    private final java.util.List f12829k;

    /* renamed from: com.android.billingclient.api.p$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f12830a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12831b;

        a(org.json.JSONObject jSONObject) {
            this.f12830a = jSONObject.getInt("commitmentPaymentsCount");
            this.f12831b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    /* renamed from: com.android.billingclient.api.p$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f12832a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12833b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f12834c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f12835d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f12836e;

        /* renamed from: f, reason: collision with root package name */
        private final java.lang.String f12837f;

        /* renamed from: g, reason: collision with root package name */
        private final java.util.List f12838g;

        /* renamed from: h, reason: collision with root package name */
        private final java.lang.Long f12839h;

        /* renamed from: i, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.b.a f12840i;

        /* renamed from: j, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.b.d f12841j;

        /* renamed from: k, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.b.C0219b f12842k;

        /* renamed from: l, reason: collision with root package name */
        private final java.lang.String f12843l;

        /* renamed from: m, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.b.c f12844m;

        /* renamed from: n, reason: collision with root package name */
        private final com.android.billingclient.api.t0 f12845n;

        /* renamed from: com.android.billingclient.api.p$b$a */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private final java.lang.Integer f12846a;

            /* renamed from: b, reason: collision with root package name */
            private final com.android.billingclient.api.C1016p.b.a.C0218a f12847b;

            /* renamed from: com.android.billingclient.api.p$b$a$a, reason: collision with other inner class name */
            public static final class C0218a {

                /* renamed from: a, reason: collision with root package name */
                private final java.lang.String f12848a;

                /* renamed from: b, reason: collision with root package name */
                private final long f12849b;

                /* renamed from: c, reason: collision with root package name */
                private final java.lang.String f12850c;

                C0218a(org.json.JSONObject jSONObject) {
                    this.f12848a = jSONObject.optString("formattedDiscountAmount");
                    this.f12849b = jSONObject.optLong("discountAmountMicros");
                    this.f12850c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            a(org.json.JSONObject jSONObject) {
                this.f12846a = jSONObject.has("percentageDiscount") ? java.lang.Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                org.json.JSONObject optJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f12847b = optJSONObject != null ? new com.android.billingclient.api.C1016p.b.a.C0218a(optJSONObject) : null;
            }
        }

        /* renamed from: com.android.billingclient.api.p$b$b, reason: collision with other inner class name */
        public static final class C0219b {

            /* renamed from: a, reason: collision with root package name */
            private final int f12851a;

            /* renamed from: b, reason: collision with root package name */
            private final int f12852b;

            C0219b(org.json.JSONObject jSONObject) {
                this.f12851a = jSONObject.getInt("maximumQuantity");
                this.f12852b = jSONObject.getInt("remainingQuantity");
            }
        }

        /* renamed from: com.android.billingclient.api.p$b$c */
        public static final class c {

            /* renamed from: a, reason: collision with root package name */
            private final java.lang.String f12853a;

            /* renamed from: b, reason: collision with root package name */
            private final java.lang.String f12854b;

            c(org.json.JSONObject jSONObject) {
                this.f12853a = jSONObject.getString("rentalPeriod");
                java.lang.String optString = jSONObject.optString("rentalExpirationPeriod");
                this.f12854b = true == optString.isEmpty() ? null : optString;
            }
        }

        /* renamed from: com.android.billingclient.api.p$b$d */
        public static final class d {

            /* renamed from: a, reason: collision with root package name */
            private final java.lang.Long f12855a;

            /* renamed from: b, reason: collision with root package name */
            private final java.lang.Long f12856b;

            d(org.json.JSONObject jSONObject) {
                this.f12855a = jSONObject.has("startTimeMillis") ? java.lang.Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f12856b = jSONObject.has("endTimeMillis") ? java.lang.Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        b(org.json.JSONObject jSONObject) {
            this.f12832a = jSONObject.optString("formattedPrice");
            this.f12833b = jSONObject.optLong("priceAmountMicros");
            this.f12834c = jSONObject.optString("priceCurrencyCode");
            java.lang.String optString = jSONObject.optString("offerIdToken");
            this.f12835d = true == optString.isEmpty() ? null : optString;
            java.lang.String optString2 = jSONObject.optString("offerId");
            this.f12836e = true == optString2.isEmpty() ? null : optString2;
            java.lang.String optString3 = jSONObject.optString("purchaseOptionId");
            this.f12837f = true == optString3.isEmpty() ? null : optString3;
            jSONObject.optInt("offerType");
            org.json.JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            this.f12838g = new java.util.ArrayList();
            if (optJSONArray != null) {
                for (int i9 = 0; i9 < optJSONArray.length(); i9++) {
                    this.f12838g.add(optJSONArray.getString(i9));
                }
            }
            this.f12839h = jSONObject.has("fullPriceMicros") ? java.lang.Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            org.json.JSONObject optJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f12840i = optJSONObject == null ? null : new com.android.billingclient.api.C1016p.b.a(optJSONObject);
            org.json.JSONObject optJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f12841j = optJSONObject2 == null ? null : new com.android.billingclient.api.C1016p.b.d(optJSONObject2);
            org.json.JSONObject optJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f12842k = optJSONObject3 == null ? null : new com.android.billingclient.api.C1016p.b.C0219b(optJSONObject3);
            this.f12843l = jSONObject.optString("serializedDocid");
            org.json.JSONObject optJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (optJSONObject4 != null) {
                optJSONObject4.getLong("preorderReleaseTimeMillis");
                optJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            org.json.JSONObject optJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f12844m = optJSONObject5 == null ? null : new com.android.billingclient.api.C1016p.b.c(optJSONObject5);
            org.json.JSONObject optJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f12845n = optJSONObject6 != null ? new com.android.billingclient.api.t0(optJSONObject6) : null;
            org.json.JSONArray optJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (optJSONArray2 == null) {
                return;
            }
            new com.android.billingclient.api.C1016p.d(optJSONArray2);
        }

        public java.lang.String a() {
            return this.f12832a;
        }

        public java.lang.String b() {
            return this.f12835d;
        }

        public long c() {
            return this.f12833b;
        }

        public java.lang.String d() {
            return this.f12834c;
        }

        public final com.android.billingclient.api.t0 e() {
            return this.f12845n;
        }

        final java.lang.String f() {
            return this.f12843l;
        }
    }

    /* renamed from: com.android.billingclient.api.p$c */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f12857a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12858b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f12859c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f12860d;

        /* renamed from: e, reason: collision with root package name */
        private final int f12861e;

        /* renamed from: f, reason: collision with root package name */
        private final int f12862f;

        c(org.json.JSONObject jSONObject) {
            this.f12860d = jSONObject.optString("billingPeriod");
            this.f12859c = jSONObject.optString("priceCurrencyCode");
            this.f12857a = jSONObject.optString("formattedPrice");
            this.f12858b = jSONObject.optLong("priceAmountMicros");
            this.f12862f = jSONObject.optInt("recurrenceMode");
            this.f12861e = jSONObject.optInt("billingCycleCount");
        }

        public int a() {
            return this.f12861e;
        }

        public java.lang.String b() {
            return this.f12860d;
        }

        public java.lang.String c() {
            return this.f12857a;
        }

        public long d() {
            return this.f12858b;
        }

        public java.lang.String e() {
            return this.f12859c;
        }

        public int f() {
            return this.f12862f;
        }
    }

    /* renamed from: com.android.billingclient.api.p$d */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f12863a;

        d(org.json.JSONArray jSONArray) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (jSONArray != null) {
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    org.json.JSONObject optJSONObject = jSONArray.optJSONObject(i9);
                    if (optJSONObject != null) {
                        arrayList.add(new com.android.billingclient.api.C1016p.c(optJSONObject));
                    }
                }
            }
            this.f12863a = arrayList;
        }

        public java.util.List a() {
            return this.f12863a;
        }
    }

    /* renamed from: com.android.billingclient.api.p$e */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f12864a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f12865b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f12866c;

        /* renamed from: d, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.d f12867d;

        /* renamed from: e, reason: collision with root package name */
        private final java.util.List f12868e;

        /* renamed from: f, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p.a f12869f;

        e(org.json.JSONObject jSONObject) {
            this.f12864a = jSONObject.optString("basePlanId");
            java.lang.String optString = jSONObject.optString("offerId");
            this.f12865b = true == optString.isEmpty() ? null : optString;
            this.f12866c = jSONObject.getString("offerIdToken");
            this.f12867d = new com.android.billingclient.api.C1016p.d(jSONObject.getJSONArray("pricingPhases"));
            org.json.JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f12869f = optJSONObject != null ? new com.android.billingclient.api.C1016p.a(optJSONObject) : null;
            org.json.JSONObject optJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (optJSONObject2 != null) {
                optJSONObject2.getString("productId");
                optJSONObject2.optString("title");
                optJSONObject2.optString("name");
                optJSONObject2.optString("description");
                optJSONObject2.optString("basePlanId");
                org.json.JSONObject optJSONObject3 = optJSONObject2.optJSONObject("pricingPhase");
                if (optJSONObject3 != null) {
                    new com.android.billingclient.api.C1016p.c(optJSONObject3);
                }
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            org.json.JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            if (optJSONArray != null) {
                for (int i9 = 0; i9 < optJSONArray.length(); i9++) {
                    arrayList.add(optJSONArray.getString(i9));
                }
            }
            this.f12868e = arrayList;
        }

        public java.lang.String a() {
            return this.f12864a;
        }

        public java.lang.String b() {
            return this.f12865b;
        }

        public java.util.List c() {
            return this.f12868e;
        }

        public java.lang.String d() {
            return this.f12866c;
        }

        public com.android.billingclient.api.C1016p.d e() {
            return this.f12867d;
        }
    }

    C1016p(java.lang.String str) {
        this.f12819a = str;
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        this.f12820b = jSONObject;
        java.lang.String optString = jSONObject.optString("productId");
        this.f12821c = optString;
        java.lang.String optString2 = jSONObject.optString("type");
        this.f12822d = optString2;
        if (android.text.TextUtils.isEmpty(optString)) {
            throw new java.lang.IllegalArgumentException("Product id cannot be empty.");
        }
        if (android.text.TextUtils.isEmpty(optString2)) {
            throw new java.lang.IllegalArgumentException("Product type cannot be empty.");
        }
        this.f12823e = jSONObject.optString("title");
        this.f12824f = jSONObject.optString("name");
        this.f12825g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f12826h = jSONObject.optString("skuDetailsToken");
        this.f12827i = jSONObject.optString("serializedDocid");
        org.json.JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (optJSONArray != null) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < optJSONArray.length(); i9++) {
                arrayList.add(new com.android.billingclient.api.C1016p.e(optJSONArray.getJSONObject(i9)));
            }
            this.f12828j = arrayList;
        } else {
            this.f12828j = (optString2.equals("subs") || optString2.equals("play_pass_subs")) ? new java.util.ArrayList() : null;
        }
        org.json.JSONObject optJSONObject = this.f12820b.optJSONObject("oneTimePurchaseOfferDetails");
        org.json.JSONArray optJSONArray2 = this.f12820b.optJSONArray("oneTimePurchaseOfferDetailsList");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        if (optJSONArray2 != null) {
            for (int i10 = 0; i10 < optJSONArray2.length(); i10++) {
                arrayList2.add(new com.android.billingclient.api.C1016p.b(optJSONArray2.getJSONObject(i10)));
            }
            this.f12829k = arrayList2;
            return;
        }
        if (optJSONObject == null) {
            this.f12829k = null;
        } else {
            arrayList2.add(new com.android.billingclient.api.C1016p.b(optJSONObject));
            this.f12829k = arrayList2;
        }
    }

    public java.lang.String a() {
        return this.f12825g;
    }

    public java.lang.String b() {
        return this.f12824f;
    }

    public com.android.billingclient.api.C1016p.b c() {
        java.util.List list = this.f12829k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (com.android.billingclient.api.C1016p.b) list.get(0);
    }

    public java.util.List d() {
        return this.f12829k;
    }

    public java.lang.String e() {
        return this.f12821c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.android.billingclient.api.C1016p) {
            return android.text.TextUtils.equals(this.f12819a, ((com.android.billingclient.api.C1016p) obj).f12819a);
        }
        return false;
    }

    public java.lang.String f() {
        return this.f12822d;
    }

    public java.util.List g() {
        return this.f12828j;
    }

    public java.lang.String h() {
        return this.f12823e;
    }

    public int hashCode() {
        return this.f12819a.hashCode();
    }

    public final java.lang.String i() {
        return this.f12820b.optString("packageName");
    }

    final java.lang.String j() {
        return this.f12826h;
    }

    public java.lang.String k() {
        return this.f12827i;
    }

    final java.util.List l() {
        return this.f12829k;
    }

    public java.lang.String toString() {
        java.util.List list = this.f12828j;
        return "ProductDetails{jsonString='" + this.f12819a + "', parsedJson=" + this.f12820b.toString() + ", productId='" + this.f12821c + "', productType='" + this.f12822d + "', title='" + this.f12823e + "', productDetailsToken='" + this.f12826h + "', subscriptionOfferDetails=" + java.lang.String.valueOf(list) + "}";
    }
}
