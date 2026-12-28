package com.android.billingclient.api;

import com.android.billingclient.api.C0650j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class m0 {

    /* renamed from: A, reason: collision with root package name */
    static final C0650j f9696A;

    /* renamed from: B, reason: collision with root package name */
    static final C0650j f9697B;

    /* renamed from: C, reason: collision with root package name */
    static final C0650j f9698C;

    /* renamed from: D, reason: collision with root package name */
    static final C0650j f9699D;

    /* renamed from: E, reason: collision with root package name */
    static final C0650j f9700E;

    /* renamed from: F, reason: collision with root package name */
    static final C0650j f9701F;

    /* renamed from: a, reason: collision with root package name */
    static final C0650j f9702a;

    /* renamed from: b, reason: collision with root package name */
    static final C0650j f9703b;

    /* renamed from: c, reason: collision with root package name */
    static final C0650j f9704c;

    /* renamed from: d, reason: collision with root package name */
    static final C0650j f9705d;

    /* renamed from: e, reason: collision with root package name */
    static final C0650j f9706e;

    /* renamed from: f, reason: collision with root package name */
    static final C0650j f9707f;

    /* renamed from: g, reason: collision with root package name */
    static final C0650j f9708g;

    /* renamed from: h, reason: collision with root package name */
    static final C0650j f9709h;

    /* renamed from: i, reason: collision with root package name */
    static final C0650j f9710i;

    /* renamed from: j, reason: collision with root package name */
    static final C0650j f9711j;

    /* renamed from: k, reason: collision with root package name */
    static final C0650j f9712k;

    /* renamed from: l, reason: collision with root package name */
    static final C0650j f9713l;

    /* renamed from: m, reason: collision with root package name */
    static final C0650j f9714m;

    /* renamed from: n, reason: collision with root package name */
    static final C0650j f9715n;

    /* renamed from: o, reason: collision with root package name */
    static final C0650j f9716o;

    /* renamed from: p, reason: collision with root package name */
    static final C0650j f9717p;

    /* renamed from: q, reason: collision with root package name */
    static final C0650j f9718q;

    /* renamed from: r, reason: collision with root package name */
    static final C0650j f9719r;

    /* renamed from: s, reason: collision with root package name */
    static final C0650j f9720s;

    /* renamed from: t, reason: collision with root package name */
    static final C0650j f9721t;

    /* renamed from: u, reason: collision with root package name */
    static final C0650j f9722u;

    /* renamed from: v, reason: collision with root package name */
    static final C0650j f9723v;

    /* renamed from: w, reason: collision with root package name */
    static final C0650j f9724w;

    /* renamed from: x, reason: collision with root package name */
    static final C0650j f9725x;

    /* renamed from: y, reason: collision with root package name */
    static final C0650j f9726y;

    /* renamed from: z, reason: collision with root package name */
    static final C0650j f9727z;

    static {
        C0650j.a d5 = C0650j.d();
        d5.d(3);
        d5.b("Google Play In-app Billing API version is less than 3");
        d5.a();
        C0650j.a d6 = C0650j.d();
        d6.d(3);
        d6.b("Google Play In-app Billing API version is less than 9");
        f9702a = d6.a();
        C0650j.a d7 = C0650j.d();
        d7.d(3);
        d7.b("Billing service unavailable on device.");
        f9703b = d7.a();
        C0650j.a d8 = C0650j.d();
        d8.d(2);
        d8.b("Billing service unavailable on device.");
        f9704c = d8.a();
        C0650j.a d9 = C0650j.d();
        d9.d(5);
        d9.b("Client is already in the process of connecting to billing service.");
        f9705d = d9.a();
        C0650j.a d10 = C0650j.d();
        d10.d(5);
        d10.b("The list of SKUs can't be empty.");
        d10.a();
        C0650j.a d11 = C0650j.d();
        d11.d(5);
        d11.b("SKU type can't be empty.");
        d11.a();
        C0650j.a d12 = C0650j.d();
        d12.d(5);
        d12.b("Product type can't be empty.");
        f9706e = d12.a();
        C0650j.a d13 = C0650j.d();
        d13.d(-2);
        d13.b("Client does not support extra params.");
        f9707f = d13.a();
        C0650j.a d14 = C0650j.d();
        d14.d(5);
        d14.b("Invalid purchase token.");
        f9708g = d14.a();
        C0650j.a d15 = C0650j.d();
        d15.d(6);
        d15.b("An internal error occurred.");
        f9709h = d15.a();
        C0650j.a d16 = C0650j.d();
        d16.d(5);
        d16.b("SKU can't be null.");
        d16.a();
        C0650j.a d17 = C0650j.d();
        d17.d(0);
        f9710i = d17.a();
        C0650j.a d18 = C0650j.d();
        d18.d(-1);
        d18.b("Service connection is disconnected.");
        f9711j = d18.a();
        C0650j.a d19 = C0650j.d();
        d19.d(2);
        d19.b("Timeout communicating with service.");
        f9712k = d19.a();
        C0650j.a d20 = C0650j.d();
        d20.d(-2);
        d20.b("Client does not support subscriptions.");
        f9713l = d20.a();
        C0650j.a d21 = C0650j.d();
        d21.d(-2);
        d21.b("Client does not support subscriptions update.");
        f9714m = d21.a();
        C0650j.a d22 = C0650j.d();
        d22.d(-2);
        d22.b("Client does not support get purchase history.");
        d22.a();
        C0650j.a d23 = C0650j.d();
        d23.d(-2);
        d23.b("Client does not support price change confirmation.");
        f9715n = d23.a();
        C0650j.a d24 = C0650j.d();
        d24.d(-2);
        d24.b("Play Store version installed does not support cross selling products.");
        f9716o = d24.a();
        C0650j.a d25 = C0650j.d();
        d25.d(-2);
        d25.b("Client does not support multi-item purchases.");
        f9717p = d25.a();
        C0650j.a d26 = C0650j.d();
        d26.d(-2);
        d26.b("Client does not support offer_id_token.");
        f9718q = d26.a();
        C0650j.a d27 = C0650j.d();
        d27.d(-2);
        d27.b("Client does not support ProductDetails.");
        f9719r = d27.a();
        C0650j.a d28 = C0650j.d();
        d28.d(-2);
        d28.b("Client does not support in-app messages.");
        f9720s = d28.a();
        C0650j.a d29 = C0650j.d();
        d29.d(-2);
        d29.b("Client does not support user choice billing.");
        d29.a();
        C0650j.a d30 = C0650j.d();
        d30.d(-2);
        d30.b("Play Store version installed does not support external offer.");
        f9721t = d30.a();
        C0650j.a d31 = C0650j.d();
        d31.d(-2);
        d31.b("Play Store version installed does not support multi-item purchases with season pass in one cart.");
        f9722u = d31.a();
        C0650j.a d32 = C0650j.d();
        d32.d(-2);
        d32.b("Play Store version installed does not support querying AutoPay plan purchase.");
        f9723v = d32.a();
        C0650j.a d33 = C0650j.d();
        d33.d(-2);
        d33.b("Play Store version installed does not support including suspended subscriptions.");
        f9724w = d33.a();
        C0650j.a d34 = C0650j.d();
        d34.d(5);
        d34.b("Unknown feature");
        f9725x = d34.a();
        C0650j.a d35 = C0650j.d();
        d35.d(-2);
        d35.b("Play Store version installed does not support get billing config.");
        f9726y = d35.a();
        C0650j.a d36 = C0650j.d();
        d36.d(-2);
        d36.b("Query product details with serialized docid is not supported.");
        f9727z = d36.a();
        C0650j.a d37 = C0650j.d();
        d37.d(-2);
        d37.b("Play Store version installed does not support launching external offer flow.");
        f9696A = d37.a();
        C0650j.a d38 = C0650j.d();
        d38.d(4);
        d38.b("Item is unavailable for purchase.");
        f9697B = d38.a();
        C0650j.a d39 = C0650j.d();
        d39.d(-2);
        d39.b("Query product details with developer specified account is not supported.");
        f9698C = d39.a();
        C0650j.a d40 = C0650j.d();
        d40.d(-2);
        d40.b("Play Store version installed does not support alternative billing only.");
        f9699D = d40.a();
        C0650j.a d41 = C0650j.d();
        d41.d(5);
        d41.b("To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        f9700E = d41.a();
        C0650j.a d42 = C0650j.d();
        d42.d(6);
        d42.b("An error occurred while retrieving billing override.");
        f9701F = d42.a();
        C0650j.a d43 = C0650j.d();
        d43.d(-2);
        d43.b("Play Store version installed does not support the provided billing program.");
        d43.a();
    }

    static C0650j a(int i5, String str) {
        C0650j.a d5 = C0650j.d();
        d5.d(i5);
        d5.b(str);
        return d5.a();
    }
}
