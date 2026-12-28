package com.garena.pay.android.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {
    public static java.util.List a(java.util.List list) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (list != null) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel = (com.garena.pay.android.data.GGPayment.PaymentChannel) it.next();
                if (c(paymentChannel)) {
                    arrayList.add(paymentChannel);
                }
            }
        }
        return arrayList;
    }

    public static java.util.List b(java.util.List list) {
        java.util.List<com.garena.pay.android.data.GGPayment.PaymentChannel> a9 = a(list);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel : a9) {
            if (c(paymentChannel)) {
                java.util.List<com.garena.pay.android.data.GGPayment.Denomination> d9 = paymentChannel.d();
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (com.garena.pay.android.data.GGPayment.Denomination denomination : d9) {
                    if (denomination.g() == 0) {
                        arrayList2.add(denomination);
                    }
                }
                paymentChannel.m(arrayList2);
                arrayList.add(paymentChannel);
            }
        }
        return arrayList;
    }

    private static boolean c(com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel) {
        return paymentChannel != null && paymentChannel.f();
    }

    private static boolean d(long j9, java.util.List list) {
        if (list == null) {
            return false;
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.garena.pay.android.data.GGRebateItem gGRebateItem = (com.garena.pay.android.data.GGRebateItem) it.next();
            if (gGRebateItem.a() == j9 && gGRebateItem.b()) {
                return true;
            }
        }
        return false;
    }

    public static java.util.List e(java.util.List list, java.util.List list2, java.lang.Long l9) {
        if (l9 == null || l9.longValue() == 0) {
            return b(list);
        }
        if (l9.longValue() == -1) {
            return a(list);
        }
        java.util.List<com.garena.pay.android.data.GGPayment.PaymentChannel> a9 = a(list);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel : a9) {
            java.util.List<com.garena.pay.android.data.GGPayment.Denomination> d9 = paymentChannel.d();
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            if (d9 != null) {
                for (com.garena.pay.android.data.GGPayment.Denomination denomination : d9) {
                    if (denomination.g() > 0 && denomination.g() == l9.longValue() && d(denomination.g(), list2)) {
                        arrayList2.add(denomination);
                    }
                }
            }
            if (arrayList2.size() > 0) {
                paymentChannel.m(arrayList2);
                arrayList.add(paymentChannel);
            }
        }
        return arrayList;
    }

    public static com.garena.pay.android.data.GGRedeemResponse f(org.json.JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.garena.pay.android.data.GGRedeemResponse gGRedeemResponse = new com.garena.pay.android.data.GGRedeemResponse();
            int i9 = jSONObject.getInt("result");
            gGRedeemResponse.result = i9;
            if (i9 != 0) {
                return null;
            }
            gGRedeemResponse.redeemList = new java.util.ArrayList();
            org.json.JSONArray jSONArray = jSONObject.getJSONArray("redeemed");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                org.json.JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                gGRedeemResponse.redeemList.add(new com.garena.pay.android.data.GGRedeemResultItem(jSONObject2.getLong("rebate_card_id"), jSONObject2.getInt("app_point_amount"), jSONObject2.getInt("remaining_days")));
            }
            gGRedeemResponse.totalRedeemed = jSONObject.getInt("total_redeemed");
            return gGRedeemResponse;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }

    public static org.json.JSONObject g(java.lang.String str) {
        try {
            return new org.json.JSONObject(str);
        } catch (org.json.JSONException unused) {
            return null;
        }
    }
}
