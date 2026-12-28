package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final int f18485a = java.lang.Runtime.getRuntime().availableProcessors();

    public static int a(android.content.Intent intent, java.lang.String str) {
        if (intent != null) {
            return o(intent.getExtras(), "ProxyBillingActivity");
        }
        m("ProxyBillingActivity", "Got null intent!");
        return 0;
    }

    public static int b(android.os.Bundle bundle, java.lang.String str) {
        if (bundle == null) {
            m(str, "Unexpected null bundle received!");
            return 6;
        }
        java.lang.Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            l(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof java.lang.Integer) {
            return ((java.lang.Integer) obj).intValue();
        }
        m(str, "Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
        return 6;
    }

    public static android.os.Bundle c(android.os.Bundle bundle, java.lang.String str, java.lang.String str2, long j9) {
        bundle.putString("playBillingLibraryVersion", str);
        if (str2 != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str2);
        }
        bundle.putLong("billingClientSessionId", j9);
        return bundle;
    }

    public static android.os.Bundle d(com.android.billingclient.api.C1010j c1010j, com.google.android.gms.internal.play_billing.N2 n22) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("RESPONSE_CODE", c1010j.c());
        bundle.putString("DEBUG_MESSAGE", c1010j.a());
        bundle.putInt("LOG_REASON", n22.a());
        return bundle;
    }

    public static android.os.Bundle e(com.android.billingclient.api.C1010j c1010j, com.google.android.gms.internal.play_billing.N2 n22, java.lang.String str) {
        android.os.Bundle d9 = d(c1010j, n22);
        if (str != null) {
            d9.putString("ADDITIONAL_LOG_DETAILS", str);
        }
        return d9;
    }

    public static android.os.Bundle f(java.lang.String str, java.lang.String str2, java.util.ArrayList arrayList, java.lang.String str3, java.lang.String str4, com.google.android.gms.internal.play_billing.C1486a c1486a, long j9) {
        boolean z9;
        android.os.Bundle bundle = new android.os.Bundle();
        c(bundle, str, str2, j9);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new java.util.ArrayList<>(com.google.android.gms.internal.play_billing.J.n("subs", "inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new java.util.ArrayList<>(com.google.android.gms.internal.play_billing.J.m("inapp")));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        z9 = c1486a.f18526a;
        if (z9) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        java.util.ArrayList<java.lang.String> arrayList2 = new java.util.ArrayList<>();
        java.util.ArrayList<java.lang.String> arrayList3 = new java.util.ArrayList<>();
        java.util.ArrayList<java.lang.String> arrayList4 = new java.util.ArrayList<>();
        int size = arrayList.size();
        boolean z10 = false;
        boolean z11 = false;
        for (int i9 = 0; i9 < size; i9++) {
            com.android.billingclient.api.C1019t.b bVar = (com.android.billingclient.api.C1019t.b) arrayList.get(i9);
            arrayList2.add(null);
            z10 |= !android.text.TextUtils.isEmpty(null);
            arrayList4.add(null);
            z11 |= !android.text.TextUtils.isEmpty(null);
            if (bVar.c().equals("first_party")) {
                com.google.android.gms.internal.play_billing.AbstractC1590w.c(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                arrayList3.add(null);
            }
        }
        if (z10) {
            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
        }
        if (!android.text.TextUtils.isEmpty(null)) {
            bundle.putString("accountName", null);
        }
        if (z11) {
            bundle.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", arrayList4);
        }
        return bundle;
    }

    public static com.android.billingclient.api.C1010j g(android.content.Intent intent, java.lang.String str) {
        if (intent != null) {
            com.android.billingclient.api.C1010j.a d9 = com.android.billingclient.api.C1010j.d();
            d9.d(b(intent.getExtras(), str));
            d9.b(i(intent.getExtras(), str));
            return d9.a();
        }
        m("BillingHelper", "Got null intent!");
        com.android.billingclient.api.C1010j.a d10 = com.android.billingclient.api.C1010j.d();
        d10.d(6);
        d10.b("An internal error occurred.");
        return d10.a();
    }

    public static com.android.billingclient.api.C1014n h(android.os.Bundle bundle, java.lang.String str) {
        return bundle == null ? new com.android.billingclient.api.C1014n(0, null) : new com.android.billingclient.api.C1014n(o(bundle, "BillingClient"), bundle.getString("IN_APP_MESSAGE_PURCHASE_TOKEN"));
    }

    public static java.lang.String i(android.os.Bundle bundle, java.lang.String str) {
        if (bundle == null) {
            m(str, "Unexpected null bundle received!");
            return "";
        }
        java.lang.Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            l(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        m(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
        return "";
    }

    public static java.lang.String j(int i9) {
        return com.google.android.gms.internal.play_billing.EnumC1561p.a(i9).toString();
    }

    public static java.util.List k(android.os.Bundle bundle) {
        java.util.ArrayList<java.lang.String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        java.util.ArrayList<java.lang.String> stringArrayList2 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            com.android.billingclient.api.Purchase p9 = p(bundle.getString("INAPP_PURCHASE_DATA"), bundle.getString("INAPP_DATA_SIGNATURE"));
            if (p9 == null) {
                l("BillingHelper", "Couldn't find single purchase data as well.");
                return null;
            }
            arrayList.add(p9);
            return arrayList;
        }
        l("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
        for (int i9 = 0; i9 < stringArrayList.size() && i9 < stringArrayList2.size(); i9++) {
            com.android.billingclient.api.Purchase p10 = p(stringArrayList.get(i9), stringArrayList2.get(i9));
            if (p10 != null) {
                arrayList.add(p10);
            }
        }
        return arrayList;
    }

    public static void l(java.lang.String str, java.lang.String str2) {
        if (android.util.Log.isLoggable(str, 2)) {
            if (str2.isEmpty()) {
                android.util.Log.v(str, str2);
                return;
            }
            int i9 = 40000;
            while (!str2.isEmpty() && i9 > 0) {
                int min = java.lang.Math.min(str2.length(), java.lang.Math.min(4000, i9));
                android.util.Log.v(str, str2.substring(0, min));
                str2 = str2.substring(min);
                i9 -= min;
            }
        }
    }

    public static void m(java.lang.String str, java.lang.String str2) {
        if (android.util.Log.isLoggable(str, 5)) {
            android.util.Log.w(str, str2);
        }
    }

    public static void n(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        try {
            if (android.util.Log.isLoggable(str, 5)) {
                if (th == null) {
                    android.util.Log.w(str, str2);
                } else {
                    android.util.Log.w(str, str2, th);
                }
            }
        } catch (java.lang.Throwable unused) {
        }
    }

    private static int o(android.os.Bundle bundle, java.lang.String str) {
        if (bundle != null) {
            return bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
        }
        m(str, "Unexpected null bundle received!");
        return 0;
    }

    private static com.android.billingclient.api.Purchase p(java.lang.String str, java.lang.String str2) {
        if (str == null || str2 == null) {
            l("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            return new com.android.billingclient.api.Purchase(str, str2);
        } catch (org.json.JSONException e9) {
            m("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e9.toString()));
            return null;
        }
    }
}
