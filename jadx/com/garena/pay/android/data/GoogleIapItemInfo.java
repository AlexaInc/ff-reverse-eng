package com.garena.pay.android.data;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GoogleIapItemInfo {
    private final int mAppPointAmount;
    private final boolean mIsPromotion;
    private final String mItemIconUrl;
    private final String mItemName;
    private final String mItemSku;

    public static class Builder {
        private int appPointAmount;
        private boolean isPromotion;
        private String itemIconUrl;
        private String itemName;
        private String itemSku;

        public Builder f(int i5) {
            this.appPointAmount = i5;
            return this;
        }

        public GoogleIapItemInfo g() {
            return new GoogleIapItemInfo(this);
        }

        public Builder h(boolean z5) {
            this.isPromotion = z5;
            return this;
        }

        public Builder i(String str) {
            this.itemIconUrl = str;
            return this;
        }

        public Builder j(String str) {
            this.itemName = str;
            return this;
        }

        public Builder k(String str) {
            this.itemSku = str;
            return this;
        }
    }

    public int a() {
        return this.mAppPointAmount;
    }

    public String b() {
        return this.mItemName;
    }

    public String c() {
        return this.mItemSku;
    }

    public boolean d() {
        return this.mIsPromotion;
    }

    private GoogleIapItemInfo(Builder builder) {
        this.mItemSku = builder.itemSku;
        this.mItemName = builder.itemName;
        this.mItemIconUrl = builder.itemIconUrl;
        this.mAppPointAmount = builder.appPointAmount;
        this.mIsPromotion = builder.isPromotion;
    }
}
