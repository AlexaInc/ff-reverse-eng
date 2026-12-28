package com.beetalk.sdk.networking.model;

import androidx.annotation.NonNull;
import com.garena.pay.android.E;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PaymentEligibility extends BaseResp {
    public static final String ERROR_REASON_CURRENCY_BAN = "local_currency_ban";
    public static final String ERROR_REASON_TOPUP_EXCEEDED = "topup_limit_exceeded";
    public final boolean eligible;
    public final String localCurrencyCode;

    @NonNull
    public final String reason;
    public final double remainingAmountInLocalCurrency;
    public final double totalLimitInLocalCurrency;

    public PaymentEligibility(JSONObject jSONObject, E e5) {
        this.eligible = jSONObject.optBoolean("eligibility", false);
        this.reason = jSONObject.optString("eligibility_reason", "");
        this.totalLimitInLocalCurrency = jSONObject.optDouble("total_limit_in_local_currency", 0.0d);
        this.remainingAmountInLocalCurrency = jSONObject.optDouble("remaining_amount_in_local_currency", 0.0d);
        this.localCurrencyCode = e5.d();
    }
}
