package com.garena.pay.android.helper;

import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.data.GGRebateItem;
import com.garena.pay.android.data.GGRedeemResponse;
import com.garena.pay.android.data.GGRedeemResultItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {
    public static List a(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GGPayment.PaymentChannel paymentChannel = (GGPayment.PaymentChannel) it.next();
                if (c(paymentChannel)) {
                    arrayList.add(paymentChannel);
                }
            }
        }
        return arrayList;
    }

    public static List b(List list) {
        List<GGPayment.PaymentChannel> a5 = a(list);
        ArrayList arrayList = new ArrayList();
        for (GGPayment.PaymentChannel paymentChannel : a5) {
            if (c(paymentChannel)) {
                List<GGPayment.Denomination> d5 = paymentChannel.d();
                ArrayList arrayList2 = new ArrayList();
                for (GGPayment.Denomination denomination : d5) {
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

    private static boolean c(GGPayment.PaymentChannel paymentChannel) {
        return paymentChannel != null && paymentChannel.f();
    }

    private static boolean d(long j5, List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GGRebateItem gGRebateItem = (GGRebateItem) it.next();
            if (gGRebateItem.a() == j5 && gGRebateItem.b()) {
                return true;
            }
        }
        return false;
    }

    public static List e(List list, List list2, Long l5) {
        if (l5 == null || l5.longValue() == 0) {
            return b(list);
        }
        if (l5.longValue() == -1) {
            return a(list);
        }
        List<GGPayment.PaymentChannel> a5 = a(list);
        ArrayList arrayList = new ArrayList();
        for (GGPayment.PaymentChannel paymentChannel : a5) {
            List<GGPayment.Denomination> d5 = paymentChannel.d();
            ArrayList arrayList2 = new ArrayList();
            if (d5 != null) {
                for (GGPayment.Denomination denomination : d5) {
                    if (denomination.g() > 0 && denomination.g() == l5.longValue() && d(denomination.g(), list2)) {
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

    public static GGRedeemResponse f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            GGRedeemResponse gGRedeemResponse = new GGRedeemResponse();
            int i5 = jSONObject.getInt("result");
            gGRedeemResponse.result = i5;
            if (i5 != 0) {
                return null;
            }
            gGRedeemResponse.redeemList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("redeemed");
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                gGRedeemResponse.redeemList.add(new GGRedeemResultItem(jSONObject2.getLong("rebate_card_id"), jSONObject2.getInt("app_point_amount"), jSONObject2.getInt("remaining_days")));
            }
            gGRedeemResponse.totalRedeemed = jSONObject.getInt("total_redeemed");
            return gGRedeemResponse;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public static JSONObject g(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }
}
