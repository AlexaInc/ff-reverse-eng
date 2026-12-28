package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GGPayment implements java.io.Serializable {
    public static final long ALL_ITEMS = -1;
    public static final long NON_REBATE_ITEMS = 0;
    public static final long SPECIFIED_ITEMS = -2;
    private static final long serialVersionUID = 240433208245069548L;
    private int apiVersion;
    private final java.lang.String appId;
    private java.util.List<java.lang.String> appItemIds;
    private int appServerId;
    private final java.lang.String buyerId;
    private final float conversionRatio;
    private java.util.List<com.garena.pay.android.data.GGPayment.Denomination> denominations;
    private final java.lang.String description;
    private final boolean isOfferPersonalized;
    private java.util.List<java.lang.String> itemIds;
    private java.util.Locale locale;
    private final int platform;
    private java.util.List<java.lang.String> rebateIds;
    private int roleId;
    private final java.lang.String token;
    private java.lang.String transactionId;
    private final java.lang.String virtualCurrencyName;
    private long rebateId = 0;
    private boolean convertGooglePlayPrices = false;

    @androidx.annotation.NonNull
    private java.lang.String region = "";

    @androidx.annotation.NonNull
    private java.lang.String ipCountry = "";
    private java.lang.Integer topupLimit = null;

    public static class Denomination implements java.io.Serializable {
        private static final long serialVersionUID = 1;
        private final int appPoints;
        private java.lang.String eventId;
        private final java.lang.String iconUrl;
        private final boolean isPromo;
        private java.lang.String itemId;
        private java.lang.String name;
        private final int oneTimePromoPoints;
        private java.lang.String pointName;
        private final java.lang.String price;
        public java.lang.String priceCode;
        private final int promoPoints;
        private long rebateId = 0;
        private long appItemId = 0;
        private com.garena.pay.android.data.GGPayment.Denomination.Subscription subscription = null;
        private java.lang.String localizedPrice = null;
        private long priceAmountMicros = 0;

        public static class Subscription implements java.io.Serializable {
            private long gracePeriodExpiryTime;
            private double introCurrencyAmount;
            private int introCycle;
            private java.lang.String introPrice;
            private final long lastPaymentTime;
            private long onHoldSince;
            private final int period;
            private final int status;

            public Subscription(int i9, int i10, long j9, long j10, java.lang.String str, int i11, double d9, long j11) {
                this.period = i9;
                this.status = i10;
                this.lastPaymentTime = j9;
                this.gracePeriodExpiryTime = j10;
                this.introPrice = str;
                this.introCycle = i11;
                this.introCurrencyAmount = d9;
                this.onHoldSince = j11;
            }

            public static com.garena.pay.android.data.GGPayment.Denomination.Subscription a(org.json.JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                return new com.garena.pay.android.data.GGPayment.Denomination.Subscription(jSONObject.optInt("period", 0), jSONObject.optInt("status", -1), jSONObject.optInt("last_payment_time", 0), jSONObject.optLong("grace_period_expire", 0L), jSONObject.optString("intro_price", ""), jSONObject.optInt("intro_cycle", 0), jSONObject.optDouble("intro_currency_amount", 0.0d), jSONObject.optLong("on_hold_since", 0L));
            }
        }

        public Denomination(java.lang.String str, java.lang.String str2, int i9, java.lang.String str3, java.lang.String str4, boolean z9, int i10, int i11) {
            this.name = str;
            this.itemId = str2;
            this.appPoints = i9;
            this.iconUrl = str3;
            this.price = str4;
            this.isPromo = z9;
            this.promoPoints = i10;
            this.oneTimePromoPoints = i11;
        }

        public static com.garena.pay.android.data.GGPayment.Denomination j(org.json.JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            java.lang.String optString = jSONObject.optString("name");
            java.lang.String optString2 = jSONObject.optString("icon");
            java.lang.String optString3 = jSONObject.optString("id");
            int optInt = jSONObject.optInt("app_point_amount");
            java.lang.String optString4 = jSONObject.optString("price");
            boolean optBoolean = jSONObject.optBoolean("promo", false);
            long optLong = jSONObject.optLong("rebate_card_id", 0L);
            long optLong2 = jSONObject.optLong("app_item_id", 0L);
            com.garena.pay.android.data.GGPayment.Denomination denomination = new com.garena.pay.android.data.GGPayment.Denomination(optString, optString3, optInt, optString2, optString4, optBoolean, jSONObject.optInt("promo_amount"), 0);
            denomination.s(optLong);
            denomination.l(optLong2);
            denomination.t(com.garena.pay.android.data.GGPayment.Denomination.Subscription.a(jSONObject.optJSONObject("subscription")));
            return denomination;
        }

        public static java.util.List k(org.json.JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                com.garena.pay.android.data.GGPayment.Denomination j9 = j(jSONArray.optJSONObject(i9));
                if (j9 != null) {
                    arrayList.add(j9);
                }
            }
            return arrayList;
        }

        public java.lang.String a() {
            return this.eventId;
        }

        public java.lang.String b() {
            return this.iconUrl;
        }

        public java.lang.String c() {
            return this.itemId;
        }

        public java.lang.String d() {
            return this.name;
        }

        public java.lang.String e() {
            java.lang.String str = this.localizedPrice;
            return str != null ? str : this.price;
        }

        public int f() {
            return this.promoPoints;
        }

        public long g() {
            return this.rebateId;
        }

        public boolean h() {
            return this.isPromo;
        }

        public boolean i() {
            return this.subscription != null;
        }

        public void l(long j9) {
            this.appItemId = j9;
        }

        public void m(java.lang.String str) {
            this.eventId = str;
        }

        public void n(java.lang.String str) {
            this.name = str;
        }

        public void o(java.lang.String str) {
            this.pointName = str;
        }

        public void p(java.lang.String str) {
            this.localizedPrice = str;
        }

        public void q(long j9) {
            this.priceAmountMicros = j9;
        }

        public void r(java.lang.String str) {
            this.priceCode = str;
        }

        public void s(long j9) {
            this.rebateId = j9;
        }

        public void t(com.garena.pay.android.data.GGPayment.Denomination.Subscription subscription) {
            this.subscription = subscription;
        }
    }

    public static class GGPaymentBuilder {
        private java.lang.String appId;
        private java.lang.String buyerId;
        private float conversionRatio;
        private java.lang.String description;
        private java.lang.String token;
        private java.lang.String transactionId;
        private java.lang.String virtualCurrencyName;
        private java.util.List<com.garena.pay.android.data.GGPayment.Denomination> denominations = new java.util.ArrayList();
        private java.util.Locale locale = com.beetalk.sdk.helper.A.d();
        private int serverId = 0;
        private int roleId = 0;
        private int platform = 2;
        private java.lang.Long rebateId = 0L;
        private boolean convertGooglePlayPrices = false;
        private java.util.List<java.lang.String> itemIds = new java.util.ArrayList();
        private java.util.List<java.lang.String> rebateIds = new java.util.ArrayList();
        private java.util.List<java.lang.String> appItemIds = new java.util.ArrayList();
        private int apiVersion = 2;
        private boolean isOfferPersonalized = false;
        private java.lang.String region = "";
        private java.lang.String ipCountry = "";
        private java.lang.Integer topupLimit = null;

        public com.garena.pay.android.data.GGPayment a() {
            com.garena.pay.android.data.GGPayment gGPayment = new com.garena.pay.android.data.GGPayment(this.denominations, this.locale, this.conversionRatio, this.token, this.virtualCurrencyName, this.appId, this.buyerId, this.description, this.transactionId, this.serverId, this.roleId, this.platform, this.isOfferPersonalized);
            gGPayment.z(this.itemIds);
            gGPayment.B(this.rebateIds);
            gGPayment.A(this.rebateId.longValue());
            gGPayment.w(this.appItemIds);
            gGPayment.v(this.apiVersion);
            gGPayment.C(this.region.toUpperCase());
            gGPayment.y(this.ipCountry.toUpperCase());
            gGPayment.D(this.topupLimit);
            gGPayment.x(this.convertGooglePlayPrices);
            return gGPayment;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder b(java.lang.String str) {
            this.appId = str;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder c(java.lang.String str) {
            this.buyerId = str;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder d(boolean z9) {
            this.convertGooglePlayPrices = z9;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder e(java.lang.String str) {
            if (str == null) {
                str = "";
            }
            this.ipCountry = str;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder f(boolean z9) {
            this.isOfferPersonalized = z9;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder g(java.util.List list) {
            this.itemIds = new java.util.ArrayList(list);
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder h(java.util.Locale locale) {
            this.locale = locale;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder i(int i9) {
            this.platform = i9;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder j(long j9) {
            this.rebateId = java.lang.Long.valueOf(j9);
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder k(java.util.List list) {
            this.rebateIds = new java.util.ArrayList(list);
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder l(java.lang.String str) {
            if (str == null) {
                str = "";
            }
            this.region = str;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder m(int i9) {
            this.roleId = i9;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder n(int i9) {
            this.serverId = i9;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder o(java.lang.String str) {
            this.token = str;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder p(java.lang.Integer num) {
            this.topupLimit = num;
            return this;
        }

        public com.garena.pay.android.data.GGPayment.GGPaymentBuilder q(java.lang.String str) {
            this.virtualCurrencyName = str;
            return this;
        }
    }

    public static class PaymentChannel implements java.io.Serializable {
        private java.lang.String channelId;
        private java.lang.String description;
        private int flag;
        private java.lang.String iconUrl;
        private java.util.List<com.garena.pay.android.data.GGPayment.Denomination> items;
        private java.lang.String name;

        public static com.garena.pay.android.data.GGPayment.PaymentChannel g(org.json.JSONObject jSONObject) {
            org.json.JSONArray jSONArray = null;
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt(com.appsflyer.AppsFlyerProperties.CHANNEL);
            java.lang.String optString = jSONObject.optString("name");
            java.lang.String optString2 = jSONObject.optString("icon");
            java.lang.String optString3 = jSONObject.optString("description");
            int optInt2 = jSONObject.optInt("flag");
            try {
                jSONArray = jSONObject.getJSONArray("items");
            } catch (org.json.JSONException e9) {
                e9.printStackTrace();
            }
            java.util.List k9 = com.garena.pay.android.data.GGPayment.Denomination.k(jSONArray);
            com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel = new com.garena.pay.android.data.GGPayment.PaymentChannel();
            paymentChannel.i(java.lang.String.valueOf(optInt));
            paymentChannel.n(optString);
            paymentChannel.l(optString2);
            paymentChannel.j(optString3);
            paymentChannel.m(k9);
            paymentChannel.k(optInt2);
            return paymentChannel;
        }

        public static java.util.List h(org.json.JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                com.garena.pay.android.data.GGPayment.PaymentChannel g9 = g(jSONArray.optJSONObject(i9));
                if (g9 != null) {
                    arrayList.add(g9);
                }
            }
            return arrayList;
        }

        public java.lang.String a() {
            return this.channelId;
        }

        public com.garena.pay.android.data.GGPayment.Denomination b(java.lang.String str) {
            java.util.List<com.garena.pay.android.data.GGPayment.Denomination> list = this.items;
            if (list == null) {
                return null;
            }
            for (com.garena.pay.android.data.GGPayment.Denomination denomination : list) {
                if (denomination.c().equalsIgnoreCase(str)) {
                    return denomination;
                }
            }
            return null;
        }

        public int c() {
            return this.flag;
        }

        public java.util.List d() {
            return this.items;
        }

        public boolean e() {
            java.util.List<com.garena.pay.android.data.GGPayment.Denomination> list = this.items;
            return list == null || list.size() == 0;
        }

        public boolean f() {
            return java.lang.String.valueOf(com.beetalk.sdk.A0.k.a()).equalsIgnoreCase(this.channelId);
        }

        public void i(java.lang.String str) {
            this.channelId = str;
        }

        public void j(java.lang.String str) {
            this.description = str;
        }

        public void k(int i9) {
            this.flag = i9;
        }

        public void l(java.lang.String str) {
            this.iconUrl = str;
        }

        public void m(java.util.List list) {
            this.items = list;
        }

        public void n(java.lang.String str) {
            this.name = str;
        }
    }

    public GGPayment(java.util.List<com.garena.pay.android.data.GGPayment.Denomination> list, java.util.Locale locale, float f9, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i9, int i10, int i11, boolean z9) {
        this.locale = com.beetalk.sdk.helper.A.d();
        this.denominations = list;
        this.conversionRatio = f9;
        this.token = str;
        this.virtualCurrencyName = str2;
        this.appId = str3;
        this.buyerId = str4;
        this.description = str5;
        this.transactionId = str6;
        this.appServerId = i9;
        this.roleId = i10;
        this.platform = i11;
        if (locale != null) {
            this.locale = locale;
        }
        this.isOfferPersonalized = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(java.lang.String str) {
        this.region = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(java.lang.String str) {
        this.ipCountry = str;
    }

    public void A(long j9) {
        this.rebateId = j9;
    }

    public void B(java.util.List list) {
        this.rebateIds = list;
    }

    public void D(java.lang.Integer num) {
        this.topupLimit = num;
    }

    public int c() {
        return this.apiVersion;
    }

    public java.lang.String d() {
        return this.appId;
    }

    public java.util.List e() {
        return this.appItemIds;
    }

    public int f() {
        return this.appServerId;
    }

    public java.lang.String g() {
        return this.buyerId;
    }

    public java.util.List h() {
        return this.denominations;
    }

    public java.lang.String i() {
        return this.ipCountry;
    }

    public java.util.List j() {
        return this.itemIds;
    }

    public java.util.Locale k() {
        return this.locale;
    }

    public int l() {
        return this.platform;
    }

    public long m() {
        java.util.List<java.lang.String> list = this.rebateIds;
        if (list == null || list.isEmpty()) {
            return this.rebateId;
        }
        return -2L;
    }

    public java.util.List n() {
        if (this.rebateIds.isEmpty()) {
            long j9 = this.rebateId;
            if (j9 != 0 && j9 != -1) {
                return java.util.Collections.singletonList(java.lang.String.valueOf(j9));
            }
        }
        return this.rebateIds;
    }

    public java.lang.String o() {
        return this.region;
    }

    public int p() {
        return this.roleId;
    }

    public java.lang.String q() {
        return this.token;
    }

    public java.lang.Integer r() {
        return this.topupLimit;
    }

    public java.lang.String s() {
        return this.virtualCurrencyName;
    }

    public boolean t() {
        return this.convertGooglePlayPrices;
    }

    public boolean u() {
        return this.isOfferPersonalized;
    }

    public void v(int i9) {
        this.apiVersion = i9;
    }

    public void w(java.util.List list) {
        this.appItemIds = list;
    }

    public void x(boolean z9) {
        this.convertGooglePlayPrices = z9;
    }

    public void z(java.util.List list) {
        this.itemIds = list;
    }
}
