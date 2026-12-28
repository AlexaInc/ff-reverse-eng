package com.garena.sdkunity;

import com.garena.pay.android.u;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ScanGoogleInAppPurchaseInventoryResult {

    @SerializedName("pendingResults")
    public Result[] pendingResults;

    @SerializedName("results")
    public Result[] results;

    public static class Result {

        @SerializedName("consumeResult")
        public int consumeResult;

        @SerializedName("error")
        public String error;

        @SerializedName("item")
        public ItemInfo item;

        public static class ItemInfo {

            @SerializedName("amount")
            public int amount;

            @SerializedName("isPromotion")
            public boolean isPromotion;

            @SerializedName("itemName")
            public String itemName;

            @SerializedName("itemSku")
            public String itemSku;
        }

        public void Copy(u.b bVar) {
            this.error = bVar.f12164b;
            this.consumeResult = bVar.f12166d.ordinal();
            if (bVar.f12165c != null) {
                ItemInfo itemInfo = new ItemInfo();
                this.item = itemInfo;
                itemInfo.isPromotion = bVar.f12165c.d();
                this.item.itemName = bVar.f12165c.b();
                this.item.amount = bVar.f12165c.a();
                this.item.itemSku = bVar.f12165c.c();
            }
        }
    }

    public void Copy(u.b[] bVarArr) {
        if (bVarArr == null) {
            this.results = null;
            this.pendingResults = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (u.b bVar : bVarArr) {
            if (bVar.f12166d == u.a.SKIPPED) {
                Result result = new Result();
                result.Copy(bVar);
                arrayList2.add(result);
            } else {
                Result result2 = new Result();
                result2.Copy(bVar);
                arrayList.add(result2);
            }
        }
        this.results = (Result[]) arrayList.toArray(new Result[0]);
        this.pendingResults = (Result[]) arrayList2.toArray(new Result[0]);
    }
}
