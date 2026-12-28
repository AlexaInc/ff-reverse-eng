package com.garena.pay.android.data;

import android.text.TextUtils;
import com.beetalk.sdk.o0;
import com.beetalk.sdk.p0;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UserTransactionInfo implements p0 {
    public static final long DEFAULT_PRICE_AMOUNT = -1;

    @SerializedName("key")
    public final String accountId;

    @SerializedName("currency")
    public final String currency;

    @SerializedName("ip_country")
    public final String ipCountry;

    @SerializedName("price_amount_micros")
    public final long priceAmount;

    @SerializedName("region")
    public final String region;

    public UserTransactionInfo() {
        this("", "", "", "", -1L);
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.currency) && this.priceAmount >= 0;
    }

    public /* synthetic */ String b() {
        return o0.a(this);
    }

    public UserTransactionInfo(String str, String str2, String str3, long j5) {
        this(str, str2, "", str3, j5);
    }

    public UserTransactionInfo(String str, String str2, String str3, String str4, long j5) {
        this.accountId = str;
        this.region = str2;
        this.ipCountry = str3;
        this.currency = str4;
        this.priceAmount = j5;
    }
}
