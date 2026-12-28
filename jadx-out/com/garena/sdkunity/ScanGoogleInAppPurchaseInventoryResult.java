package com.garena.sdkunity;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ScanGoogleInAppPurchaseInventoryResult {

    @com.google.gson.annotations.SerializedName("pendingResults")
    public com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result[] pendingResults;

    @com.google.gson.annotations.SerializedName("results")
    public com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result[] results;

    public static class Result {

        @com.google.gson.annotations.SerializedName("consumeResult")
        public int consumeResult;

        @com.google.gson.annotations.SerializedName("error")
        public java.lang.String error;

        @com.google.gson.annotations.SerializedName("item")
        public com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result.ItemInfo item;

        public static class ItemInfo {

            @com.google.gson.annotations.SerializedName("amount")
            public int amount;

            @com.google.gson.annotations.SerializedName("isPromotion")
            public boolean isPromotion;

            @com.google.gson.annotations.SerializedName("itemName")
            public java.lang.String itemName;

            @com.google.gson.annotations.SerializedName("itemSku")
            public java.lang.String itemSku;
        }

        public void Copy(com.garena.pay.android.u.b bVar) {
            this.error = bVar.f15247b;
            this.consumeResult = bVar.f15249d.ordinal();
            if (bVar.f15248c != null) {
                com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result.ItemInfo itemInfo = new com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result.ItemInfo();
                this.item = itemInfo;
                itemInfo.isPromotion = bVar.f15248c.d();
                this.item.itemName = bVar.f15248c.b();
                this.item.amount = bVar.f15248c.a();
                this.item.itemSku = bVar.f15248c.c();
            }
        }
    }

    public void Copy(com.garena.pay.android.u.b[] bVarArr) {
        if (bVarArr == null) {
            this.results = null;
            this.pendingResults = null;
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (com.garena.pay.android.u.b bVar : bVarArr) {
            if (bVar.f15249d == com.garena.pay.android.u.a.SKIPPED) {
                com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result result = new com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result();
                result.Copy(bVar);
                arrayList2.add(result);
            } else {
                com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result result2 = new com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result();
                result2.Copy(bVar);
                arrayList.add(result2);
            }
        }
        this.results = (com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result[]) arrayList.toArray(new com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result[0]);
        this.pendingResults = (com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result[]) arrayList2.toArray(new com.garena.sdkunity.ScanGoogleInAppPurchaseInventoryResult.Result[0]);
    }
}
