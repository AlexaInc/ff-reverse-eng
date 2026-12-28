package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PaymentEligibility extends com.beetalk.sdk.networking.model.BaseResp {
    public static final java.lang.String ERROR_REASON_CURRENCY_BAN = "local_currency_ban";
    public static final java.lang.String ERROR_REASON_TOPUP_EXCEEDED = "topup_limit_exceeded";
    public final boolean eligible;
    public final java.lang.String localCurrencyCode;

    @androidx.annotation.NonNull
    public final java.lang.String reason;
    public final double remainingAmountInLocalCurrency;
    public final double totalLimitInLocalCurrency;

    public PaymentEligibility(org.json.JSONObject jSONObject, com.garena.pay.android.E e9) {
        this.eligible = jSONObject.optBoolean("eligibility", false);
        this.reason = jSONObject.optString("eligibility_reason", "");
        this.totalLimitInLocalCurrency = jSONObject.optDouble("total_limit_in_local_currency", 0.0d);
        this.remainingAmountInLocalCurrency = jSONObject.optDouble("remaining_amount_in_local_currency", 0.0d);
        this.localCurrencyCode = e9.d();
    }
}
