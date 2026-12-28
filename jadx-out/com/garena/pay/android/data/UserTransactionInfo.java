package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class UserTransactionInfo implements com.beetalk.sdk.p0 {
    public static final long DEFAULT_PRICE_AMOUNT = -1;

    @com.google.gson.annotations.SerializedName("key")
    public final java.lang.String accountId;

    @com.google.gson.annotations.SerializedName("currency")
    public final java.lang.String currency;

    @com.google.gson.annotations.SerializedName("ip_country")
    public final java.lang.String ipCountry;

    @com.google.gson.annotations.SerializedName("price_amount_micros")
    public final long priceAmount;

    @com.google.gson.annotations.SerializedName("region")
    public final java.lang.String region;

    public UserTransactionInfo() {
        this("", "", "", "", -1L);
    }

    public boolean a() {
        return !android.text.TextUtils.isEmpty(this.currency) && this.priceAmount >= 0;
    }

    public /* synthetic */ java.lang.String b() {
        return com.beetalk.sdk.o0.a(this);
    }

    public UserTransactionInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, long j9) {
        this(str, str2, "", str3, j9);
    }

    public UserTransactionInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9) {
        this.accountId = str;
        this.region = str2;
        this.ipCountry = str3;
        this.currency = str4;
        this.priceAmount = j9;
    }
}
