package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.s;
import com.garena.pay.android.l;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CommitResp extends BaseResp {
    private String itemName = "";
    private String itemIconUrl = "";
    private long rebateCardId = 0;
    private String currentCommitTxnId = "";
    private int remainingDays = 0;
    private int appPointAmount = 0;
    private boolean isFreeItem = false;

    public static CommitResp s(String str) {
        CommitResp commitResp = new CommitResp();
        if (str == null) {
            commitResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            commitResp.resultCode = s.ERR_PARSE.b();
            return commitResp;
        }
        int f5 = commitResp.f(str);
        commitResp.errorCode = f5;
        if (f5 != l.SUCCESS.b().intValue()) {
            commitResp.resultCode = s.ERR_PARSE.b();
            return commitResp;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            commitResp.resultCode = commitResp.g(jSONObject);
            commitResp.itemName = jSONObject.optString("item_name", "");
            commitResp.itemIconUrl = jSONObject.optString("item_icon", "");
            commitResp.currentCommitTxnId = jSONObject.optString("txn_id", "");
            commitResp.appPointAmount = jSONObject.optInt("app_point_amount", 0);
            commitResp.isFreeItem = jSONObject.optBoolean("is_free_item", false);
            JSONObject optJSONObject = jSONObject.optJSONObject("rebate_card");
            if (optJSONObject != null) {
                commitResp.rebateCardId = optJSONObject.optLong("rebate_card_id", 0L);
                commitResp.remainingDays = optJSONObject.optInt("remaining_days", 0);
            }
            return commitResp;
        } catch (JSONException e5) {
            C0713k.b(e5);
            commitResp.resultCode = s.ERR_PARSE.b();
            return commitResp;
        }
    }

    public int j() {
        return this.appPointAmount;
    }

    public String k() {
        return this.currentCommitTxnId;
    }

    public String l() {
        return this.itemIconUrl;
    }

    public String m() {
        return this.itemName;
    }

    public String n() {
        return s.d(this.resultCode);
    }

    public long o() {
        return this.rebateCardId;
    }

    public int p() {
        return this.remainingDays;
    }

    public boolean q() {
        return this.resultCode != s.SUCCESS.b();
    }

    public boolean r() {
        return this.isFreeItem;
    }
}
