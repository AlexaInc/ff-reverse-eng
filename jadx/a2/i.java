package a2;

import S1.F;
import S1.p;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2234v;
import n2.C2235w;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3760a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final String f3761b = i.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static final F f3762c = new F(com.facebook.e.l());

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private BigDecimal f3763a;

        /* renamed from: b, reason: collision with root package name */
        private Currency f3764b;

        /* renamed from: c, reason: collision with root package name */
        private Bundle f3765c;

        public a(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bigDecimal, "purchaseAmount");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(bundle, "param");
            this.f3763a = bigDecimal;
            this.f3764b = currency;
            this.f3765c = bundle;
        }

        public final Currency a() {
            return this.f3764b;
        }

        public final Bundle b() {
            return this.f3765c;
        }

        public final BigDecimal c() {
            return this.f3763a;
        }
    }

    private i() {
    }

    private final a a(String str, String str2) {
        return b(str, str2, new HashMap());
    }

    private final a b(String str, String str2, Map map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
            bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
            bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
            bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
            bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
            bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
            String optString = jSONObject2.optString("type");
            bundle.putCharSequence("fb_iap_product_type", optString);
            if (Intrinsics.a(optString, "subs")) {
                bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                String optString2 = jSONObject2.optString("introductoryPriceCycles");
                Intrinsics.c(optString2);
                if (optString2.length() != 0) {
                    bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                    bundle.putCharSequence("fb_intro_price_cycles", optString2);
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                bundle.putCharSequence((String) entry.getKey(), (String) entry.getValue());
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
            Intrinsics.checkNotNullExpressionValue(currency, "getInstance(...)");
            return new a(bigDecimal, currency, bundle);
        } catch (JSONException e5) {
            Log.e(f3761b, "Error parsing in-app subscription data.", e5);
            return null;
        }
    }

    public static final boolean c() {
        C2235w f5 = C2200A.f(com.facebook.e.m());
        return f5 != null && com.facebook.e.p() && f5.f();
    }

    public static final void d() {
        Context l5 = com.facebook.e.l();
        String m5 = com.facebook.e.m();
        if (com.facebook.e.p()) {
            if (l5 instanceof Application) {
                p.f2439b.a((Application) l5, m5);
            } else {
                Log.w(f3761b, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
            }
        }
    }

    public static final void e(String str, long j5) {
        Context l5 = com.facebook.e.l();
        C2235w o5 = C2200A.o(com.facebook.e.m(), false);
        if (o5 == null || !o5.a() || j5 <= 0) {
            return;
        }
        F f5 = new F(l5);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
        f5.c("fb_aa_time_spent_on_view", j5, bundle);
    }

    public static final void f(String str, String str2, boolean z5) {
        a a5;
        Intrinsics.checkNotNullParameter(str, "purchase");
        Intrinsics.checkNotNullParameter(str2, "skuDetails");
        if (c() && (a5 = f3760a.a(str, str2)) != null) {
            if (z5 && C2234v.d("app_events_if_auto_log_subs", com.facebook.e.m(), false)) {
                f3762c.i(Y1.i.f3561a.m(str2) ? "StartTrial" : "Subscribe", a5.c(), a5.a(), a5.b());
            } else {
                f3762c.j(a5.c(), a5.a(), a5.b());
            }
        }
    }
}
