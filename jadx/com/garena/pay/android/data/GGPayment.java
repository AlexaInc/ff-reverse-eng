package com.garena.pay.android.data;

import androidx.annotation.NonNull;
import com.appsflyer.AppsFlyerProperties;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.helper.A;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGPayment implements Serializable {
    public static final long ALL_ITEMS = -1;
    public static final long NON_REBATE_ITEMS = 0;
    public static final long SPECIFIED_ITEMS = -2;
    private static final long serialVersionUID = 240433208245069548L;
    private int apiVersion;
    private final String appId;
    private List<String> appItemIds;
    private int appServerId;
    private final String buyerId;
    private final float conversionRatio;
    private List<Denomination> denominations;
    private final String description;
    private final boolean isOfferPersonalized;
    private List<String> itemIds;
    private Locale locale;
    private final int platform;
    private List<String> rebateIds;
    private int roleId;
    private final String token;
    private String transactionId;
    private final String virtualCurrencyName;
    private long rebateId = 0;
    private boolean convertGooglePlayPrices = false;

    @NonNull
    private String region = "";

    @NonNull
    private String ipCountry = "";
    private Integer topupLimit = null;

    public static class Denomination implements Serializable {
        private static final long serialVersionUID = 1;
        private final int appPoints;
        private String eventId;
        private final String iconUrl;
        private final boolean isPromo;
        private String itemId;
        private String name;
        private final int oneTimePromoPoints;
        private String pointName;
        private final String price;
        public String priceCode;
        private final int promoPoints;
        private long rebateId = 0;
        private long appItemId = 0;
        private Subscription subscription = null;
        private String localizedPrice = null;
        private long priceAmountMicros = 0;

        public static class Subscription implements Serializable {
            private long gracePeriodExpiryTime;
            private double introCurrencyAmount;
            private int introCycle;
            private String introPrice;
            private final long lastPaymentTime;
            private long onHoldSince;
            private final int period;
            private final int status;

            public Subscription(int i5, int i6, long j5, long j6, String str, int i7, double d5, long j7) {
                this.period = i5;
                this.status = i6;
                this.lastPaymentTime = j5;
                this.gracePeriodExpiryTime = j6;
                this.introPrice = str;
                this.introCycle = i7;
                this.introCurrencyAmount = d5;
                this.onHoldSince = j7;
            }

            public static Subscription a(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                return new Subscription(jSONObject.optInt("period", 0), jSONObject.optInt("status", -1), jSONObject.optInt("last_payment_time", 0), jSONObject.optLong("grace_period_expire", 0L), jSONObject.optString("intro_price", ""), jSONObject.optInt("intro_cycle", 0), jSONObject.optDouble("intro_currency_amount", 0.0d), jSONObject.optLong("on_hold_since", 0L));
            }
        }

        public Denomination(String str, String str2, int i5, String str3, String str4, boolean z5, int i6, int i7) {
            this.name = str;
            this.itemId = str2;
            this.appPoints = i5;
            this.iconUrl = str3;
            this.price = str4;
            this.isPromo = z5;
            this.promoPoints = i6;
            this.oneTimePromoPoints = i7;
        }

        public static Denomination j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String optString = jSONObject.optString("name");
            String optString2 = jSONObject.optString("icon");
            String optString3 = jSONObject.optString("id");
            int optInt = jSONObject.optInt("app_point_amount");
            String optString4 = jSONObject.optString("price");
            boolean optBoolean = jSONObject.optBoolean("promo", false);
            long optLong = jSONObject.optLong("rebate_card_id", 0L);
            long optLong2 = jSONObject.optLong("app_item_id", 0L);
            Denomination denomination = new Denomination(optString, optString3, optInt, optString2, optString4, optBoolean, jSONObject.optInt("promo_amount"), 0);
            denomination.s(optLong);
            denomination.l(optLong2);
            denomination.t(Subscription.a(jSONObject.optJSONObject("subscription")));
            return denomination;
        }

        public static List k(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                Denomination j5 = j(jSONArray.optJSONObject(i5));
                if (j5 != null) {
                    arrayList.add(j5);
                }
            }
            return arrayList;
        }

        public String a() {
            return this.eventId;
        }

        public String b() {
            return this.iconUrl;
        }

        public String c() {
            return this.itemId;
        }

        public String d() {
            return this.name;
        }

        public String e() {
            String str = this.localizedPrice;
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

        public void l(long j5) {
            this.appItemId = j5;
        }

        public void m(String str) {
            this.eventId = str;
        }

        public void n(String str) {
            this.name = str;
        }

        public void o(String str) {
            this.pointName = str;
        }

        public void p(String str) {
            this.localizedPrice = str;
        }

        public void q(long j5) {
            this.priceAmountMicros = j5;
        }

        public void r(String str) {
            this.priceCode = str;
        }

        public void s(long j5) {
            this.rebateId = j5;
        }

        public void t(Subscription subscription) {
            this.subscription = subscription;
        }
    }

    public static class GGPaymentBuilder {
        private String appId;
        private String buyerId;
        private float conversionRatio;
        private String description;
        private String token;
        private String transactionId;
        private String virtualCurrencyName;
        private List<Denomination> denominations = new ArrayList();
        private Locale locale = A.d();
        private int serverId = 0;
        private int roleId = 0;
        private int platform = 2;
        private Long rebateId = 0L;
        private boolean convertGooglePlayPrices = false;
        private List<String> itemIds = new ArrayList();
        private List<String> rebateIds = new ArrayList();
        private List<String> appItemIds = new ArrayList();
        private int apiVersion = 2;
        private boolean isOfferPersonalized = false;
        private String region = "";
        private String ipCountry = "";
        private Integer topupLimit = null;

        public GGPayment a() {
            GGPayment gGPayment = new GGPayment(this.denominations, this.locale, this.conversionRatio, this.token, this.virtualCurrencyName, this.appId, this.buyerId, this.description, this.transactionId, this.serverId, this.roleId, this.platform, this.isOfferPersonalized);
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

        public GGPaymentBuilder b(String str) {
            this.appId = str;
            return this;
        }

        public GGPaymentBuilder c(String str) {
            this.buyerId = str;
            return this;
        }

        public GGPaymentBuilder d(boolean z5) {
            this.convertGooglePlayPrices = z5;
            return this;
        }

        public GGPaymentBuilder e(String str) {
            if (str == null) {
                str = "";
            }
            this.ipCountry = str;
            return this;
        }

        public GGPaymentBuilder f(boolean z5) {
            this.isOfferPersonalized = z5;
            return this;
        }

        public GGPaymentBuilder g(List list) {
            this.itemIds = new ArrayList(list);
            return this;
        }

        public GGPaymentBuilder h(Locale locale) {
            this.locale = locale;
            return this;
        }

        public GGPaymentBuilder i(int i5) {
            this.platform = i5;
            return this;
        }

        public GGPaymentBuilder j(long j5) {
            this.rebateId = Long.valueOf(j5);
            return this;
        }

        public GGPaymentBuilder k(List list) {
            this.rebateIds = new ArrayList(list);
            return this;
        }

        public GGPaymentBuilder l(String str) {
            if (str == null) {
                str = "";
            }
            this.region = str;
            return this;
        }

        public GGPaymentBuilder m(int i5) {
            this.roleId = i5;
            return this;
        }

        public GGPaymentBuilder n(int i5) {
            this.serverId = i5;
            return this;
        }

        public GGPaymentBuilder o(String str) {
            this.token = str;
            return this;
        }

        public GGPaymentBuilder p(Integer num) {
            this.topupLimit = num;
            return this;
        }

        public GGPaymentBuilder q(String str) {
            this.virtualCurrencyName = str;
            return this;
        }
    }

    public static class PaymentChannel implements Serializable {
        private String channelId;
        private String description;
        private int flag;
        private String iconUrl;
        private List<Denomination> items;
        private String name;

        public static PaymentChannel g(JSONObject jSONObject) {
            JSONArray jSONArray = null;
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt(AppsFlyerProperties.CHANNEL);
            String optString = jSONObject.optString("name");
            String optString2 = jSONObject.optString("icon");
            String optString3 = jSONObject.optString("description");
            int optInt2 = jSONObject.optInt("flag");
            try {
                jSONArray = jSONObject.getJSONArray("items");
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
            List k5 = Denomination.k(jSONArray);
            PaymentChannel paymentChannel = new PaymentChannel();
            paymentChannel.i(String.valueOf(optInt));
            paymentChannel.n(optString);
            paymentChannel.l(optString2);
            paymentChannel.j(optString3);
            paymentChannel.m(k5);
            paymentChannel.k(optInt2);
            return paymentChannel;
        }

        public static List h(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                PaymentChannel g5 = g(jSONArray.optJSONObject(i5));
                if (g5 != null) {
                    arrayList.add(g5);
                }
            }
            return arrayList;
        }

        public String a() {
            return this.channelId;
        }

        public Denomination b(String str) {
            List<Denomination> list = this.items;
            if (list == null) {
                return null;
            }
            for (Denomination denomination : list) {
                if (denomination.c().equalsIgnoreCase(str)) {
                    return denomination;
                }
            }
            return null;
        }

        public int c() {
            return this.flag;
        }

        public List d() {
            return this.items;
        }

        public boolean e() {
            List<Denomination> list = this.items;
            return list == null || list.size() == 0;
        }

        public boolean f() {
            return String.valueOf(A0.k.a()).equalsIgnoreCase(this.channelId);
        }

        public void i(String str) {
            this.channelId = str;
        }

        public void j(String str) {
            this.description = str;
        }

        public void k(int i5) {
            this.flag = i5;
        }

        public void l(String str) {
            this.iconUrl = str;
        }

        public void m(List list) {
            this.items = list;
        }

        public void n(String str) {
            this.name = str;
        }
    }

    public GGPayment(List<Denomination> list, Locale locale, float f5, String str, String str2, String str3, String str4, String str5, String str6, int i5, int i6, int i7, boolean z5) {
        this.locale = A.d();
        this.denominations = list;
        this.conversionRatio = f5;
        this.token = str;
        this.virtualCurrencyName = str2;
        this.appId = str3;
        this.buyerId = str4;
        this.description = str5;
        this.transactionId = str6;
        this.appServerId = i5;
        this.roleId = i6;
        this.platform = i7;
        if (locale != null) {
            this.locale = locale;
        }
        this.isOfferPersonalized = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(String str) {
        this.region = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(String str) {
        this.ipCountry = str;
    }

    public void A(long j5) {
        this.rebateId = j5;
    }

    public void B(List list) {
        this.rebateIds = list;
    }

    public void D(Integer num) {
        this.topupLimit = num;
    }

    public int c() {
        return this.apiVersion;
    }

    public String d() {
        return this.appId;
    }

    public List e() {
        return this.appItemIds;
    }

    public int f() {
        return this.appServerId;
    }

    public String g() {
        return this.buyerId;
    }

    public List h() {
        return this.denominations;
    }

    public String i() {
        return this.ipCountry;
    }

    public List j() {
        return this.itemIds;
    }

    public Locale k() {
        return this.locale;
    }

    public int l() {
        return this.platform;
    }

    public long m() {
        List<String> list = this.rebateIds;
        if (list == null || list.isEmpty()) {
            return this.rebateId;
        }
        return -2L;
    }

    public List n() {
        if (this.rebateIds.isEmpty()) {
            long j5 = this.rebateId;
            if (j5 != 0 && j5 != -1) {
                return Collections.singletonList(String.valueOf(j5));
            }
        }
        return this.rebateIds;
    }

    public String o() {
        return this.region;
    }

    public int p() {
        return this.roleId;
    }

    public String q() {
        return this.token;
    }

    public Integer r() {
        return this.topupLimit;
    }

    public String s() {
        return this.virtualCurrencyName;
    }

    public boolean t() {
        return this.convertGooglePlayPrices;
    }

    public boolean u() {
        return this.isOfferPersonalized;
    }

    public void v(int i5) {
        this.apiVersion = i5;
    }

    public void w(List list) {
        this.appItemIds = list;
    }

    public void x(boolean z5) {
        this.convertGooglePlayPrices = z5;
    }

    public void z(List list) {
        this.itemIds = list;
    }
}
