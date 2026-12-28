package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GoogleIapItemInfo {
    private final int mAppPointAmount;
    private final boolean mIsPromotion;
    private final java.lang.String mItemIconUrl;
    private final java.lang.String mItemName;
    private final java.lang.String mItemSku;

    public static class Builder {
        private int appPointAmount;
        private boolean isPromotion;
        private java.lang.String itemIconUrl;
        private java.lang.String itemName;
        private java.lang.String itemSku;

        public com.garena.pay.android.data.GoogleIapItemInfo.Builder f(int i9) {
            this.appPointAmount = i9;
            return this;
        }

        public com.garena.pay.android.data.GoogleIapItemInfo g() {
            return new com.garena.pay.android.data.GoogleIapItemInfo(this);
        }

        public com.garena.pay.android.data.GoogleIapItemInfo.Builder h(boolean z9) {
            this.isPromotion = z9;
            return this;
        }

        public com.garena.pay.android.data.GoogleIapItemInfo.Builder i(java.lang.String str) {
            this.itemIconUrl = str;
            return this;
        }

        public com.garena.pay.android.data.GoogleIapItemInfo.Builder j(java.lang.String str) {
            this.itemName = str;
            return this;
        }

        public com.garena.pay.android.data.GoogleIapItemInfo.Builder k(java.lang.String str) {
            this.itemSku = str;
            return this;
        }
    }

    public int a() {
        return this.mAppPointAmount;
    }

    public java.lang.String b() {
        return this.mItemName;
    }

    public java.lang.String c() {
        return this.mItemSku;
    }

    public boolean d() {
        return this.mIsPromotion;
    }

    private GoogleIapItemInfo(com.garena.pay.android.data.GoogleIapItemInfo.Builder builder) {
        this.mItemSku = builder.itemSku;
        this.mItemName = builder.itemName;
        this.mItemIconUrl = builder.itemIconUrl;
        this.mAppPointAmount = builder.appPointAmount;
        this.mIsPromotion = builder.isPromotion;
    }
}
