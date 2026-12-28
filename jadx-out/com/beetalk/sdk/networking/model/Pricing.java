package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Pricing implements java.io.Serializable {
    private com.beetalk.sdk.networking.model.Pricing.App app;
    private java.util.List<com.garena.pay.android.data.GGPaymentAppItem> appItems;
    private java.util.List<com.beetalk.sdk.networking.model.Pricing.Channel> channels;
    private java.util.List<com.beetalk.sdk.networking.model.Pricing.Promo> promoList;
    private java.util.List<com.garena.pay.android.ndk.RebateOptionItem> rebates;
    private com.beetalk.sdk.networking.model.Pricing.Subscription subscription;

    private static class App implements java.io.Serializable {
        private java.lang.String pointIcon;
        private java.lang.String pointName;

        private App() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.beetalk.sdk.networking.model.Pricing.App d(org.json.JSONObject jSONObject) {
            com.beetalk.sdk.networking.model.Pricing.App app = new com.beetalk.sdk.networking.model.Pricing.App();
            if (jSONObject == null) {
                return app;
            }
            app.pointIcon = jSONObject.optString("point_icon", "");
            app.pointName = jSONObject.optString("point_name", "");
            return app;
        }
    }

    private static class Channel implements java.io.Serializable {
        private java.lang.String id;
        private com.beetalk.sdk.networking.model.Pricing.Channel.Info info;
        private java.util.List<com.beetalk.sdk.networking.model.Pricing.Channel.Sku> items;

        private static class Info implements java.io.Serializable {
            private long channelId;
            private java.lang.String description;
            private int flag;
            private java.lang.String icon;
            private java.lang.String name;
            private int priority;

            private Info() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static com.beetalk.sdk.networking.model.Pricing.Channel.Info f(org.json.JSONObject jSONObject) {
                com.beetalk.sdk.networking.model.Pricing.Channel.Info info = new com.beetalk.sdk.networking.model.Pricing.Channel.Info();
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

        private static class Sku implements java.io.Serializable {
            private long appItemId;
            private int appPointAmount;
            private java.lang.String currency;
            private float currencyAmount;
            private java.lang.String id;
            private java.lang.String name;
            private java.lang.String price;
            private long rebateCardId;
            private com.beetalk.sdk.networking.model.Pricing.Channel.Sku.Sub subscription;

            private static class Sub implements java.io.Serializable {
                private double introCurrencyAmount;
                private int introCycle;
                private java.lang.String introPrice;
                private int period;

                private Sub() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static com.beetalk.sdk.networking.model.Pricing.Channel.Sku.Sub f(org.json.JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return null;
                    }
                    com.beetalk.sdk.networking.model.Pricing.Channel.Sku.Sub sub = new com.beetalk.sdk.networking.model.Pricing.Channel.Sku.Sub();
                    sub.period = jSONObject.optInt("period", 0);
                    sub.introPrice = jSONObject.optString("intro_price", "");
                    sub.introCurrencyAmount = jSONObject.optDouble("intro_currency_amount", 0.0d);
                    sub.introCycle = jSONObject.optInt("intro_cycle", 0);
                    return sub;
                }
            }

            private Sku() {
            }

            private static com.beetalk.sdk.networking.model.Pricing.Channel.Sku i(org.json.JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                com.beetalk.sdk.networking.model.Pricing.Channel.Sku sku = new com.beetalk.sdk.networking.model.Pricing.Channel.Sku();
                sku.id = jSONObject.optString("id");
                sku.name = jSONObject.optString("name");
                sku.appPointAmount = jSONObject.optInt("app_point_amount");
                sku.price = jSONObject.optString("price");
                sku.currencyAmount = (float) jSONObject.optDouble("currency_amount");
                sku.currency = jSONObject.optString("currency");
                sku.rebateCardId = jSONObject.optLong("rebate_card_id", 0L);
                sku.appItemId = jSONObject.optLong("app_item_id", 0L);
                sku.subscription = com.beetalk.sdk.networking.model.Pricing.Channel.Sku.Sub.f(jSONObject.optJSONObject("subscription"));
                return sku;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static java.util.List j(org.json.JSONArray jSONArray) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                if (jSONArray != null) {
                    for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                        com.beetalk.sdk.networking.model.Pricing.Channel.Sku i10 = i(jSONArray.optJSONObject(i9));
                        if (i10 != null) {
                            arrayList.add(i10);
                        }
                    }
                }
                return arrayList;
            }
        }

        private Channel() {
        }

        private static com.beetalk.sdk.networking.model.Pricing.Channel e(org.json.JSONObject jSONObject) {
            com.beetalk.sdk.networking.model.Pricing.Channel channel = new com.beetalk.sdk.networking.model.Pricing.Channel();
            if (jSONObject == null) {
                return channel;
            }
            channel.id = jSONObject.optString("id");
            channel.info = com.beetalk.sdk.networking.model.Pricing.Channel.Info.f(jSONObject.optJSONObject("info"));
            channel.items = com.beetalk.sdk.networking.model.Pricing.Channel.Sku.j(jSONObject.optJSONArray("items"));
            return channel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static java.util.List f(org.json.JSONArray jSONArray) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (jSONArray != null) {
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    arrayList.add(e(jSONArray.optJSONObject(i9)));
                }
            }
            return arrayList;
        }
    }

    private static class Promo implements java.io.Serializable {
        private float appPointBonus;
        private long id;
        private boolean isOnAllItems;
        private boolean isOneTimePromo;
        private java.util.Map<java.lang.String, java.util.Set<java.lang.String>> targetItems = new java.util.HashMap();

        private Promo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f(java.lang.String str, java.lang.String str2) {
            java.util.Set<java.lang.String> set;
            if (this.targetItems.containsKey(str) && (set = this.targetItems.get(str)) != null) {
                return set.contains(str2);
            }
            return false;
        }

        private static com.beetalk.sdk.networking.model.Pricing.Promo g(org.json.JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            com.beetalk.sdk.networking.model.Pricing.Promo promo = new com.beetalk.sdk.networking.model.Pricing.Promo();
            promo.id = jSONObject.optLong("id");
            promo.appPointBonus = (float) jSONObject.optDouble("app_point_bonus");
            promo.isOnAllItems = jSONObject.optBoolean("is_on_all_items");
            promo.isOneTimePromo = jSONObject.optBoolean("is_one_time_promo");
            org.json.JSONObject optJSONObject = jSONObject.optJSONObject("target_items");
            java.util.Iterator<java.lang.String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                java.lang.String next = keys.next();
                java.lang.Object opt = optJSONObject.opt(next);
                if (opt instanceof org.json.JSONArray) {
                    java.util.HashSet hashSet = new java.util.HashSet();
                    promo.targetItems.put(next, hashSet);
                    org.json.JSONArray jSONArray = (org.json.JSONArray) opt;
                    for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                        hashSet.add(jSONArray.optString(i9));
                    }
                }
            }
            return promo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static java.util.List h(org.json.JSONArray jSONArray) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (jSONArray != null) {
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    com.beetalk.sdk.networking.model.Pricing.Promo g9 = g(jSONArray.optJSONObject(i9));
                    if (g9 != null) {
                        arrayList.add(g9);
                    }
                }
            }
            return arrayList;
        }
    }

    private static class Subscription implements java.io.Serializable {
        private java.util.Map<java.lang.String, com.beetalk.sdk.networking.model.Pricing.Subscription.Item> channels;

        private static class Item implements java.io.Serializable {
            private java.util.Map<java.lang.String, com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info> info;

            private static class Info implements java.io.Serializable {
                private long gracePeriodExpire;
                private long lastPaymentTime;
                private long onHoldSince;
                private int status;

                private Info() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info f(org.json.JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return null;
                    }
                    com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info info = new com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info();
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
            public static com.beetalk.sdk.networking.model.Pricing.Subscription.Item c(org.json.JSONObject jSONObject) {
                com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info f9;
                if (jSONObject == null) {
                    return null;
                }
                com.beetalk.sdk.networking.model.Pricing.Subscription.Item item = new com.beetalk.sdk.networking.model.Pricing.Subscription.Item();
                item.info = new java.util.HashMap();
                java.util.Iterator<java.lang.String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    java.lang.String next = keys.next();
                    java.lang.Object opt = jSONObject.opt(next);
                    if ((opt instanceof org.json.JSONObject) && (f9 = com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info.f((org.json.JSONObject) opt)) != null) {
                        item.info.put(next, f9);
                    }
                }
                return item;
            }
        }

        private Subscription() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info c(java.lang.String str, java.lang.String str2) {
            com.beetalk.sdk.networking.model.Pricing.Subscription.Item item;
            java.util.Map<java.lang.String, com.beetalk.sdk.networking.model.Pricing.Subscription.Item> map = this.channels;
            if (map == null || !map.containsKey(str) || (item = this.channels.get(str)) == null || item.info == null || !item.info.containsKey(str2)) {
                return null;
            }
            return (com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info) item.info.get(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.beetalk.sdk.networking.model.Pricing.Subscription d(org.json.JSONObject jSONObject) {
            com.beetalk.sdk.networking.model.Pricing.Subscription.Item c9;
            if (jSONObject == null) {
                return null;
            }
            com.beetalk.sdk.networking.model.Pricing.Subscription subscription = new com.beetalk.sdk.networking.model.Pricing.Subscription();
            subscription.channels = new java.util.HashMap();
            java.util.Iterator<java.lang.String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                java.lang.String next = keys.next();
                java.lang.Object opt = jSONObject.opt(next);
                if ((opt instanceof org.json.JSONObject) && (c9 = com.beetalk.sdk.networking.model.Pricing.Subscription.Item.c((org.json.JSONObject) opt)) != null) {
                    subscription.channels.put(next, c9);
                }
            }
            return subscription;
        }
    }

    public static com.beetalk.sdk.networking.model.Pricing a(org.json.JSONObject jSONObject) {
        com.beetalk.sdk.networking.model.Pricing pricing = new com.beetalk.sdk.networking.model.Pricing();
        if (jSONObject == null) {
            return pricing;
        }
        com.beetalk.sdk.networking.model.Pricing.App d9 = com.beetalk.sdk.networking.model.Pricing.App.d(jSONObject.optJSONObject("app"));
        java.util.List<com.beetalk.sdk.networking.model.Pricing.Promo> h9 = com.beetalk.sdk.networking.model.Pricing.Promo.h(jSONObject.optJSONArray("promos"));
        com.beetalk.sdk.networking.model.Pricing.Subscription d10 = com.beetalk.sdk.networking.model.Pricing.Subscription.d(jSONObject.optJSONObject("subscriptions"));
        java.util.List<com.beetalk.sdk.networking.model.Pricing.Channel> f9 = com.beetalk.sdk.networking.model.Pricing.Channel.f(jSONObject.optJSONArray("channels"));
        java.util.List<com.garena.pay.android.ndk.RebateOptionItem> b9 = com.garena.pay.android.ndk.RebateOptionItem.b(jSONObject.optJSONArray("rebates"));
        java.util.List<com.garena.pay.android.data.GGPaymentAppItem> b10 = com.garena.pay.android.data.GGPaymentAppItem.b(jSONObject.optJSONArray("app_items"));
        pricing.app = d9;
        pricing.promoList = h9;
        pricing.subscription = d10;
        pricing.channels = f9;
        pricing.rebates = b9;
        pricing.appItems = b10;
        return pricing;
    }

    static java.util.List b(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return c(new org.json.JSONObject(str));
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }

    private static java.util.List c(org.json.JSONObject jSONObject) {
        long j9;
        long j10;
        long j11;
        int i9;
        com.beetalk.sdk.networking.model.Pricing.Subscription.Item.Info c9;
        if (jSONObject == null) {
            return null;
        }
        com.beetalk.sdk.networking.model.Pricing a9 = a(jSONObject);
        com.beetalk.sdk.networking.model.Pricing.App app = a9.app;
        java.util.List<com.beetalk.sdk.networking.model.Pricing.Promo> list = a9.promoList;
        com.beetalk.sdk.networking.model.Pricing.Subscription subscription = a9.subscription;
        java.util.List<com.beetalk.sdk.networking.model.Pricing.Channel> list2 = a9.channels;
        y.f fVar = new y.f();
        java.util.List<com.garena.pay.android.ndk.RebateOptionItem> list3 = a9.rebates;
        if (list3 != null) {
            for (com.garena.pay.android.ndk.RebateOptionItem rebateOptionItem : list3) {
                fVar.a(rebateOptionItem.rebateId, rebateOptionItem);
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<com.beetalk.sdk.networking.model.Pricing.Channel> it = list2.iterator();
        while (it.hasNext()) {
            com.beetalk.sdk.networking.model.Pricing.Channel next = it.next();
            com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel = new com.garena.pay.android.data.GGPayment.PaymentChannel();
            paymentChannel.i(next.id);
            paymentChannel.n(next.info.name);
            paymentChannel.l(next.info.icon);
            paymentChannel.j(next.info.description);
            paymentChannel.k(next.info.flag);
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            java.util.Iterator it2 = next.items.iterator();
            while (it2.hasNext()) {
                com.beetalk.sdk.networking.model.Pricing.Channel.Sku sku = (com.beetalk.sdk.networking.model.Pricing.Channel.Sku) it2.next();
                java.lang.String str = sku.name;
                java.lang.String str2 = app.pointIcon;
                java.lang.String str3 = sku.id;
                int i10 = sku.appPointAmount;
                java.lang.String str4 = sku.price;
                com.beetalk.sdk.networking.model.Pricing.App app2 = app;
                java.util.List<com.beetalk.sdk.networking.model.Pricing.Promo> list4 = list;
                long j12 = sku.rebateCardId;
                java.util.Iterator it3 = it2;
                long j13 = sku.appItemId;
                java.util.Iterator<com.beetalk.sdk.networking.model.Pricing.Promo> it4 = list4.iterator();
                int i11 = 0;
                int i12 = 0;
                while (it4.hasNext()) {
                    java.util.Iterator<com.beetalk.sdk.networking.model.Pricing.Channel> it5 = it;
                    com.beetalk.sdk.networking.model.Pricing.Promo next2 = it4.next();
                    com.beetalk.sdk.networking.model.Pricing.Channel channel = next;
                    java.util.Iterator<com.beetalk.sdk.networking.model.Pricing.Promo> it6 = it4;
                    if (next2.f(channel.id, sku.id) || next2.isOnAllItems) {
                        java.lang.String str5 = str;
                        int ceil = (int) java.lang.Math.ceil((sku.appPointAmount * next2.appPointBonus) / 100.0f);
                        i11 += ceil;
                        if (next2.isOneTimePromo) {
                            i12 += ceil;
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
                java.util.Iterator<com.beetalk.sdk.networking.model.Pricing.Channel> it7 = it;
                com.beetalk.sdk.networking.model.Pricing.Channel channel2 = next;
                com.garena.pay.android.data.GGPayment.Denomination denomination = new com.garena.pay.android.data.GGPayment.Denomination(str, str3, i10, str2, str4, i11 > 0, i11, i12);
                denomination.s(j12);
                denomination.l(j13);
                denomination.o(app2.pointName);
                if (sku.subscription != null) {
                    if (subscription == null || (c9 = subscription.c(channel2.id, sku.id)) == null) {
                        j9 = 0;
                        j10 = 0;
                        j11 = 0;
                        i9 = -1;
                    } else {
                        i9 = c9.status;
                        j9 = c9.lastPaymentTime;
                        j10 = c9.gracePeriodExpire;
                        j11 = c9.onHoldSince;
                    }
                    denomination.t(new com.garena.pay.android.data.GGPayment.Denomination.Subscription(sku.subscription.period, i9, j9, j10, sku.subscription.introPrice, sku.subscription.introCycle, sku.subscription.introCurrencyAmount, j11));
                }
                com.garena.pay.android.ndk.RebateOptionItem rebateOptionItem2 = (com.garena.pay.android.ndk.RebateOptionItem) fVar.d(j12);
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
