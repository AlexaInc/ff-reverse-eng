package com.beetalk.sdk.networking.model;

import android.text.TextUtils;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.data.GGPaymentAppItem;
import com.garena.pay.android.ndk.RebateOptionItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y.f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Pricing implements Serializable {
    private App app;
    private List<GGPaymentAppItem> appItems;
    private List<Channel> channels;
    private List<Promo> promoList;
    private List<RebateOptionItem> rebates;
    private Subscription subscription;

    private static class App implements Serializable {
        private String pointIcon;
        private String pointName;

        private App() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static App d(JSONObject jSONObject) {
            App app = new App();
            if (jSONObject == null) {
                return app;
            }
            app.pointIcon = jSONObject.optString("point_icon", "");
            app.pointName = jSONObject.optString("point_name", "");
            return app;
        }
    }

    private static class Channel implements Serializable {
        private String id;
        private Info info;
        private List<Sku> items;

        private static class Info implements Serializable {
            private long channelId;
            private String description;
            private int flag;
            private String icon;
            private String name;
            private int priority;

            private Info() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Info f(JSONObject jSONObject) {
                Info info = new Info();
                if (jSONObject == null) {
                    return info;
                }
                info.channelId = jSONObject.optLong("channel_id", 0L);
                info.name = jSONObject.optString("name");
                info.description = jSONObject.optString("description");
                info.priority = jSONObject.optInt("priority");
                info.icon = jSONObject.optString("icon");
                info.flag = jSONObject.optInt("flag");
                return info;
            }
        }

        private static class Sku implements Serializable {
            private long appItemId;
            private int appPointAmount;
            private String currency;
            private float currencyAmount;
            private String id;
            private String name;
            private String price;
            private long rebateCardId;
            private Sub subscription;

            private static class Sub implements Serializable {
                private double introCurrencyAmount;
                private int introCycle;
                private String introPrice;
                private int period;

                private Sub() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static Sub f(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return null;
                    }
                    Sub sub = new Sub();
                    sub.period = jSONObject.optInt("period", 0);
                    sub.introPrice = jSONObject.optString("intro_price", "");
                    sub.introCurrencyAmount = jSONObject.optDouble("intro_currency_amount", 0.0d);
                    sub.introCycle = jSONObject.optInt("intro_cycle", 0);
                    return sub;
                }
            }

            private Sku() {
            }

            private static Sku i(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                Sku sku = new Sku();
                sku.id = jSONObject.optString("id");
                sku.name = jSONObject.optString("name");
                sku.appPointAmount = jSONObject.optInt("app_point_amount");
                sku.price = jSONObject.optString("price");
                sku.currencyAmount = (float) jSONObject.optDouble("currency_amount");
                sku.currency = jSONObject.optString("currency");
                sku.rebateCardId = jSONObject.optLong("rebate_card_id", 0L);
                sku.appItemId = jSONObject.optLong("app_item_id", 0L);
                sku.subscription = Sub.f(jSONObject.optJSONObject("subscription"));
                return sku;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static List j(JSONArray jSONArray) {
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null) {
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        Sku i6 = i(jSONArray.optJSONObject(i5));
                        if (i6 != null) {
                            arrayList.add(i6);
                        }
                    }
                }
                return arrayList;
            }
        }

        private Channel() {
        }

        private static Channel e(JSONObject jSONObject) {
            Channel channel = new Channel();
            if (jSONObject == null) {
                return channel;
            }
            channel.id = jSONObject.optString("id");
            channel.info = Info.f(jSONObject.optJSONObject("info"));
            channel.items = Sku.j(jSONObject.optJSONArray("items"));
            return channel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static List f(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    arrayList.add(e(jSONArray.optJSONObject(i5)));
                }
            }
            return arrayList;
        }
    }

    private static class Promo implements Serializable {
        private float appPointBonus;
        private long id;
        private boolean isOnAllItems;
        private boolean isOneTimePromo;
        private Map<String, Set<String>> targetItems = new HashMap();

        private Promo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f(String str, String str2) {
            Set<String> set;
            if (this.targetItems.containsKey(str) && (set = this.targetItems.get(str)) != null) {
                return set.contains(str2);
            }
            return false;
        }

        private static Promo g(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            Promo promo = new Promo();
            promo.id = jSONObject.optLong("id");
            promo.appPointBonus = (float) jSONObject.optDouble("app_point_bonus");
            promo.isOnAllItems = jSONObject.optBoolean("is_on_all_items");
            promo.isOneTimePromo = jSONObject.optBoolean("is_one_time_promo");
            JSONObject optJSONObject = jSONObject.optJSONObject("target_items");
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = optJSONObject.opt(next);
                if (opt instanceof JSONArray) {
                    HashSet hashSet = new HashSet();
                    promo.targetItems.put(next, hashSet);
                    JSONArray jSONArray = (JSONArray) opt;
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        hashSet.add(jSONArray.optString(i5));
                    }
                }
            }
            return promo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static List h(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    Promo g5 = g(jSONArray.optJSONObject(i5));
                    if (g5 != null) {
                        arrayList.add(g5);
                    }
                }
            }
            return arrayList;
        }
    }

    private static class Subscription implements Serializable {
        private Map<String, Item> channels;

        private static class Item implements Serializable {
            private Map<String, Info> info;

            private static class Info implements Serializable {
                private long gracePeriodExpire;
                private long lastPaymentTime;
                private long onHoldSince;
                private int status;

                private Info() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static Info f(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return null;
                    }
                    Info info = new Info();
                    info.status = jSONObject.optInt("status", -1);
                    info.lastPaymentTime = jSONObject.optLong("last_payment_time", 0L);
                    info.gracePeriodExpire = jSONObject.optLong("grace_period_expire", 0L);
                    info.onHoldSince = jSONObject.optLong("on_hold_since", 0L);
                    return info;
                }
            }

            private Item() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static Item c(JSONObject jSONObject) {
                Info f5;
                if (jSONObject == null) {
                    return null;
                }
                Item item = new Item();
                item.info = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    if ((opt instanceof JSONObject) && (f5 = Info.f((JSONObject) opt)) != null) {
                        item.info.put(next, f5);
                    }
                }
                return item;
            }
        }

        private Subscription() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Item.Info c(String str, String str2) {
            Item item;
            Map<String, Item> map = this.channels;
            if (map == null || !map.containsKey(str) || (item = this.channels.get(str)) == null || item.info == null || !item.info.containsKey(str2)) {
                return null;
            }
            return (Item.Info) item.info.get(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Subscription d(JSONObject jSONObject) {
            Item c5;
            if (jSONObject == null) {
                return null;
            }
            Subscription subscription = new Subscription();
            subscription.channels = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if ((opt instanceof JSONObject) && (c5 = Item.c((JSONObject) opt)) != null) {
                    subscription.channels.put(next, c5);
                }
            }
            return subscription;
        }
    }

    public static Pricing a(JSONObject jSONObject) {
        Pricing pricing = new Pricing();
        if (jSONObject == null) {
            return pricing;
        }
        App d5 = App.d(jSONObject.optJSONObject("app"));
        List<Promo> h5 = Promo.h(jSONObject.optJSONArray("promos"));
        Subscription d6 = Subscription.d(jSONObject.optJSONObject("subscriptions"));
        List<Channel> f5 = Channel.f(jSONObject.optJSONArray("channels"));
        List<RebateOptionItem> b5 = RebateOptionItem.b(jSONObject.optJSONArray("rebates"));
        List<GGPaymentAppItem> b6 = GGPaymentAppItem.b(jSONObject.optJSONArray("app_items"));
        pricing.app = d5;
        pricing.promoList = h5;
        pricing.subscription = d6;
        pricing.channels = f5;
        pricing.rebates = b5;
        pricing.appItems = b6;
        return pricing;
    }

    static List b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return c(new JSONObject(str));
        } catch (JSONException e5) {
            C0713k.b(e5);
            return null;
        }
    }

    private static List c(JSONObject jSONObject) {
        long j5;
        long j6;
        long j7;
        int i5;
        Subscription.Item.Info c5;
        if (jSONObject == null) {
            return null;
        }
        Pricing a5 = a(jSONObject);
        App app = a5.app;
        List<Promo> list = a5.promoList;
        Subscription subscription = a5.subscription;
        List<Channel> list2 = a5.channels;
        f fVar = new f();
        List<RebateOptionItem> list3 = a5.rebates;
        if (list3 != null) {
            for (RebateOptionItem rebateOptionItem : list3) {
                fVar.a(rebateOptionItem.rebateId, rebateOptionItem);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Channel> it = list2.iterator();
        while (it.hasNext()) {
            Channel next = it.next();
            GGPayment.PaymentChannel paymentChannel = new GGPayment.PaymentChannel();
            paymentChannel.i(next.id);
            paymentChannel.n(next.info.name);
            paymentChannel.l(next.info.icon);
            paymentChannel.j(next.info.description);
            paymentChannel.k(next.info.flag);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = next.items.iterator();
            while (it2.hasNext()) {
                Channel.Sku sku = (Channel.Sku) it2.next();
                String str = sku.name;
                String str2 = app.pointIcon;
                String str3 = sku.id;
                int i6 = sku.appPointAmount;
                String str4 = sku.price;
                App app2 = app;
                List<Promo> list4 = list;
                long j8 = sku.rebateCardId;
                Iterator it3 = it2;
                long j9 = sku.appItemId;
                Iterator<Promo> it4 = list4.iterator();
                int i7 = 0;
                int i8 = 0;
                while (it4.hasNext()) {
                    Iterator<Channel> it5 = it;
                    Promo next2 = it4.next();
                    Channel channel = next;
                    Iterator<Promo> it6 = it4;
                    if (next2.f(channel.id, sku.id) || next2.isOnAllItems) {
                        String str5 = str;
                        int ceil = (int) Math.ceil((sku.appPointAmount * next2.appPointBonus) / 100.0f);
                        i7 += ceil;
                        if (next2.isOneTimePromo) {
                            i8 += ceil;
                        }
                        next = channel;
                        it = it5;
                        it4 = it6;
                        str = str5;
                    } else {
                        next = channel;
                        it = it5;
                        it4 = it6;
                    }
                }
                Iterator<Channel> it7 = it;
                Channel channel2 = next;
                GGPayment.Denomination denomination = new GGPayment.Denomination(str, str3, i6, str2, str4, i7 > 0, i7, i8);
                denomination.s(j8);
                denomination.l(j9);
                denomination.o(app2.pointName);
                if (sku.subscription != null) {
                    if (subscription == null || (c5 = subscription.c(channel2.id, sku.id)) == null) {
                        j5 = 0;
                        j6 = 0;
                        j7 = 0;
                        i5 = -1;
                    } else {
                        i5 = c5.status;
                        j5 = c5.lastPaymentTime;
                        j6 = c5.gracePeriodExpire;
                        j7 = c5.onHoldSince;
                    }
                    denomination.t(new GGPayment.Denomination.Subscription(sku.subscription.period, i5, j5, j6, sku.subscription.introPrice, sku.subscription.introCycle, sku.subscription.introCurrencyAmount, j7));
                }
                RebateOptionItem rebateOptionItem2 = (RebateOptionItem) fVar.d(j8);
                if (rebateOptionItem2 != null) {
                    if (rebateOptionItem2.validToPurchase) {
                        denomination.n(rebateOptionItem2.name);
                    } else {
                        app = app2;
                        list = list4;
                        it2 = it3;
                        next = channel2;
                        it = it7;
                    }
                }
                arrayList2.add(denomination);
                app = app2;
                list = list4;
                it2 = it3;
                next = channel2;
                it = it7;
            }
            paymentChannel.m(arrayList2);
            arrayList.add(paymentChannel);
        }
        return arrayList;
    }
}
