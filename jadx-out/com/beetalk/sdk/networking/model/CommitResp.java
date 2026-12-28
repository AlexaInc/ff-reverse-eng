package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class CommitResp extends com.beetalk.sdk.networking.model.BaseResp {
    private java.lang.String itemName = "";
    private java.lang.String itemIconUrl = "";
    private long rebateCardId = 0;
    private java.lang.String currentCommitTxnId = "";
    private int remainingDays = 0;
    private int appPointAmount = 0;
    private boolean isFreeItem = false;

    public static com.beetalk.sdk.networking.model.CommitResp s(java.lang.String str) {
        com.beetalk.sdk.networking.model.CommitResp commitResp = new com.beetalk.sdk.networking.model.CommitResp();
        if (str == null) {
            commitResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            commitResp.resultCode = com.beetalk.sdk.networking.s.ERR_PARSE.b();
            return commitResp;
        }
        int f9 = commitResp.f(str);
        commitResp.errorCode = f9;
        if (f9 != com.garena.pay.android.l.SUCCESS.b().intValue()) {
            commitResp.resultCode = com.beetalk.sdk.networking.s.ERR_PARSE.b();
            return commitResp;
        }
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            commitResp.resultCode = commitResp.g(jSONObject);
            commitResp.itemName = jSONObject.optString("item_name", "");
            commitResp.itemIconUrl = jSONObject.optString("item_icon", "");
            commitResp.currentCommitTxnId = jSONObject.optString("txn_id", "");
            commitResp.appPointAmount = jSONObject.optInt("app_point_amount", 0);
            commitResp.isFreeItem = jSONObject.optBoolean("is_free_item", false);
            org.json.JSONObject optJSONObject = jSONObject.optJSONObject("rebate_card");
            if (optJSONObject != null) {
                commitResp.rebateCardId = optJSONObject.optLong("rebate_card_id", 0L);
                commitResp.remainingDays = optJSONObject.optInt("remaining_days", 0);
            }
            return commitResp;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            commitResp.resultCode = com.beetalk.sdk.networking.s.ERR_PARSE.b();
            return commitResp;
        }
    }

    public int j() {
        return this.appPointAmount;
    }

    public java.lang.String k() {
        return this.currentCommitTxnId;
    }

    public java.lang.String l() {
        return this.itemIconUrl;
    }

    public java.lang.String m() {
        return this.itemName;
    }

    public java.lang.String n() {
        return com.beetalk.sdk.networking.s.d(this.resultCode);
    }

    public long o() {
        return this.rebateCardId;
    }

    public int p() {
        return this.remainingDays;
    }

    public boolean q() {
        return this.resultCode != com.beetalk.sdk.networking.s.SUCCESS.b();
    }

    public boolean r() {
        return this.isFreeItem;
    }
}
