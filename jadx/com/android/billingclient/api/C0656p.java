package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.android.billingclient.api.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0656p {

    /* renamed from: a, reason: collision with root package name */
    private final String f9736a;

    /* renamed from: b, reason: collision with root package name */
    private final JSONObject f9737b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9738c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9739d;

    /* renamed from: e, reason: collision with root package name */
    private final String f9740e;

    /* renamed from: f, reason: collision with root package name */
    private final String f9741f;

    /* renamed from: g, reason: collision with root package name */
    private final String f9742g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9743h;

    /* renamed from: i, reason: collision with root package name */
    private final String f9744i;

    /* renamed from: j, reason: collision with root package name */
    private final List f9745j;

    /* renamed from: k, reason: collision with root package name */
    private final List f9746k;

    /* renamed from: com.android.billingclient.api.p$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f9747a;

        /* renamed from: b, reason: collision with root package name */
        private final int f9748b;

        a(JSONObject jSONObject) {
            this.f9747a = jSONObject.getInt("commitmentPaymentsCount");
            this.f9748b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }
    }

    /* renamed from: com.android.billingclient.api.p$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f9749a;

        /* renamed from: b, reason: collision with root package name */
        private final long f9750b;

        /* renamed from: c, reason: collision with root package name */
        private final String f9751c;

        /* renamed from: d, reason: collision with root package name */
        private final String f9752d;

        /* renamed from: e, reason: collision with root package name */
        private final String f9753e;

        /* renamed from: f, reason: collision with root package name */
        private final String f9754f;

        /* renamed from: g, reason: collision with root package name */
        private final List f9755g;

        /* renamed from: h, reason: collision with root package name */
        private final Long f9756h;

        /* renamed from: i, reason: collision with root package name */
        private final a f9757i;

        /* renamed from: j, reason: collision with root package name */
        private final d f9758j;

        /* renamed from: k, reason: collision with root package name */
        private final C0151b f9759k;

        /* renamed from: l, reason: collision with root package name */
        private final String f9760l;

        /* renamed from: m, reason: collision with root package name */
        private final c f9761m;

        /* renamed from: n, reason: collision with root package name */
        private final t0 f9762n;

        /* renamed from: com.android.billingclient.api.p$b$a */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private final Integer f9763a;

            /* renamed from: b, reason: collision with root package name */
            private final C0150a f9764b;

            /* renamed from: com.android.billingclient.api.p$b$a$a, reason: collision with other inner class name */
            public static final class C0150a {

                /* renamed from: a, reason: collision with root package name */
                private final String f9765a;

                /* renamed from: b, reason: collision with root package name */
                private final long f9766b;

                /* renamed from: c, reason: collision with root package name */
                private final String f9767c;

                C0150a(JSONObject jSONObject) {
                    this.f9765a = jSONObject.optString("formattedDiscountAmount");
                    this.f9766b = jSONObject.optLong("discountAmountMicros");
                    this.f9767c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            a(JSONObject jSONObject) {
                this.f9763a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject optJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f9764b = optJSONObject != null ? new C0150a(optJSONObject) : null;
            }
        }

        /* renamed from: com.android.billingclient.api.p$b$b, reason: collision with other inner class name */
        public static final class C0151b {

            /* renamed from: a, reason: collision with root package name */
            private final int f9768a;

            /* renamed from: b, reason: collision with root package name */
            private final int f9769b;

            C0151b(JSONObject jSONObject) {
                this.f9768a = jSONObject.getInt("maximumQuantity");
                this.f9769b = jSONObject.getInt("remainingQuantity");
            }
        }

        /* renamed from: com.android.billingclient.api.p$b$c */
        public static final class c {

            /* renamed from: a, reason: collision with root package name */
            private final String f9770a;

            /* renamed from: b, reason: collision with root package name */
            private final String f9771b;

            c(JSONObject jSONObject) {
                this.f9770a = jSONObject.getString("rentalPeriod");
                String optString = jSONObject.optString("rentalExpirationPeriod");
                this.f9771b = true == optString.isEmpty() ? null : optString;
            }
        }

        /* renamed from: com.android.billingclient.api.p$b$d */
        public static final class d {

            /* renamed from: a, reason: collision with root package name */
            private final Long f9772a;

            /* renamed from: b, reason: collision with root package name */
            private final Long f9773b;

            d(JSONObject jSONObject) {
                this.f9772a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f9773b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        b(JSONObject jSONObject) {
            this.f9749a = jSONObject.optString("formattedPrice");
            this.f9750b = jSONObject.optLong("priceAmountMicros");
            this.f9751c = jSONObject.optString("priceCurrencyCode");
            String optString = jSONObject.optString("offerIdToken");
            this.f9752d = true == optString.isEmpty() ? null : optString;
            String optString2 = jSONObject.optString("offerId");
            this.f9753e = true == optString2.isEmpty() ? null : optString2;
            String optString3 = jSONObject.optString("purchaseOptionId");
            this.f9754f = true == optString3.isEmpty() ? null : optString3;
            jSONObject.optInt("offerType");
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            this.f9755g = new ArrayList();
            if (optJSONArray != null) {
                for (int i5 = 0; i5 < optJSONArray.length(); i5++) {
                    this.f9755g.add(optJSONArray.getString(i5));
                }
            }
            this.f9756h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject optJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f9757i = optJSONObject == null ? null : new a(optJSONObject);
            JSONObject optJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f9758j = optJSONObject2 == null ? null : new d(optJSONObject2);
            JSONObject optJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f9759k = optJSONObject3 == null ? null : new C0151b(optJSONObject3);
            this.f9760l = jSONObject.optString("serializedDocid");
            JSONObject optJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (optJSONObject4 != null) {
                optJSONObject4.getLong("preorderReleaseTimeMillis");
                optJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject optJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f9761m = optJSONObject5 == null ? null : new c(optJSONObject5);
            JSONObject optJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f9762n = optJSONObject6 != null ? new t0(optJSONObject6) : null;
            JSONArray optJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (optJSONArray2 == null) {
                return;
            }
            new d(optJSONArray2);
        }

        public String a() {
            return this.f9749a;
        }

        public String b() {
            return this.f9752d;
        }

        public long c() {
            return this.f9750b;
        }

        public String d() {
            return this.f9751c;
        }

        public final t0 e() {
            return this.f9762n;
        }

        final String f() {
            return this.f9760l;
        }
    }

    /* renamed from: com.android.billingclient.api.p$c */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f9774a;

        /* renamed from: b, reason: collision with root package name */
        private final long f9775b;

        /* renamed from: c, reason: collision with root package name */
        private final String f9776c;

        /* renamed from: d, reason: collision with root package name */
        private final String f9777d;

        /* renamed from: e, reason: collision with root package name */
        private final int f9778e;

        /* renamed from: f, reason: collision with root package name */
        private final int f9779f;

        c(JSONObject jSONObject) {
            this.f9777d = jSONObject.optString("billingPeriod");
            this.f9776c = jSONObject.optString("priceCurrencyCode");
            this.f9774a = jSONObject.optString("formattedPrice");
            this.f9775b = jSONObject.optLong("priceAmountMicros");
            this.f9779f = jSONObject.optInt("recurrenceMode");
            this.f9778e = jSONObject.optInt("billingCycleCount");
        }

        public int a() {
            return this.f9778e;
        }

        public String b() {
            return this.f9777d;
        }

        public String c() {
            return this.f9774a;
        }

        public long d() {
            return this.f9775b;
        }

        public String e() {
            return this.f9776c;
        }

        public int f() {
            return this.f9779f;
        }
    }

    /* renamed from: com.android.billingclient.api.p$d */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final List f9780a;

        d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i5);
                    if (optJSONObject != null) {
                        arrayList.add(new c(optJSONObject));
                    }
                }
            }
            this.f9780a = arrayList;
        }

        public List a() {
            return this.f9780a;
        }
    }

    /* renamed from: com.android.billingclient.api.p$e */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final String f9781a;

        /* renamed from: b, reason: collision with root package name */
        private final String f9782b;

        /* renamed from: c, reason: collision with root package name */
        private final String f9783c;

        /* renamed from: d, reason: collision with root package name */
        private final d f9784d;

        /* renamed from: e, reason: collision with root package name */
        private final List f9785e;

        /* renamed from: f, reason: collision with root package name */
        private final a f9786f;

        e(JSONObject jSONObject) {
            this.f9781a = jSONObject.optString("basePlanId");
            String optString = jSONObject.optString("offerId");
            this.f9782b = true == optString.isEmpty() ? null : optString;
            this.f9783c = jSONObject.getString("offerIdToken");
            this.f9784d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f9786f = optJSONObject != null ? new a(optJSONObject) : null;
            JSONObject optJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (optJSONObject2 != null) {
                optJSONObject2.getString("productId");
                optJSONObject2.optString("title");
                optJSONObject2.optString("name");
                optJSONObject2.optString("description");
                optJSONObject2.optString("basePlanId");
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("pricingPhase");
                if (optJSONObject3 != null) {
                    new c(optJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            if (optJSONArray != null) {
                for (int i5 = 0; i5 < optJSONArray.length(); i5++) {
                    arrayList.add(optJSONArray.getString(i5));
                }
            }
            this.f9785e = arrayList;
        }

        public String a() {
            return this.f9781a;
        }

        public String b() {
            return this.f9782b;
        }

        public List c() {
            return this.f9785e;
        }

        public String d() {
            return this.f9783c;
        }

        public d e() {
            return this.f9784d;
        }
    }

    C0656p(String str) {
        this.f9736a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f9737b = jSONObject;
        String optString = jSONObject.optString("productId");
        this.f9738c = optString;
        String optString2 = jSONObject.optString("type");
        this.f9739d = optString2;
        if (TextUtils.isEmpty(optString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(optString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f9740e = jSONObject.optString("title");
        this.f9741f = jSONObject.optString("name");
        this.f9742g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f9743h = jSONObject.optString("skuDetailsToken");
        this.f9744i = jSONObject.optString("serializedDocid");
        JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < optJSONArray.length(); i5++) {
                arrayList.add(new e(optJSONArray.getJSONObject(i5)));
            }
            this.f9745j = arrayList;
        } else {
            this.f9745j = (optString2.equals("subs") || optString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject optJSONObject = this.f9737b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray optJSONArray2 = this.f9737b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray2 != null) {
            for (int i6 = 0; i6 < optJSONArray2.length(); i6++) {
                arrayList2.add(new b(optJSONArray2.getJSONObject(i6)));
            }
            this.f9746k = arrayList2;
            return;
        }
        if (optJSONObject == null) {
            this.f9746k = null;
        } else {
            arrayList2.add(new b(optJSONObject));
            this.f9746k = arrayList2;
        }
    }

    public String a() {
        return this.f9742g;
    }

    public String b() {
        return this.f9741f;
    }

    public b c() {
        List list = this.f9746k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    public List d() {
        return this.f9746k;
    }

    public String e() {
        return this.f9738c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0656p) {
            return TextUtils.equals(this.f9736a, ((C0656p) obj).f9736a);
        }
        return false;
    }

    public String f() {
        return this.f9739d;
    }

    public List g() {
        return this.f9745j;
    }

    public String h() {
        return this.f9740e;
    }

    public int hashCode() {
        return this.f9736a.hashCode();
    }

    public final String i() {
        return this.f9737b.optString("packageName");
    }

    final String j() {
        return this.f9743h;
    }

    public String k() {
        return this.f9744i;
    }

    final List l() {
        return this.f9746k;
    }

    public String toString() {
        List list = this.f9745j;
        return "ProductDetails{jsonString='" + this.f9736a + "', parsedJson=" + this.f9737b.toString() + ", productId='" + this.f9738c + "', productType='" + this.f9739d + "', title='" + this.f9740e + "', productDetailsToken='" + this.f9743h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
