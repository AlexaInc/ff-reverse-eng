package com.garena.pay.android.data;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGRedeemRequest {
    private final String accessToken;
    private final long rebateCardId;
    private final int roleId;
    private final int serverId;

    public static class GGRedeemRequestBuilder {
        private String accessToken;
        private long rebateCardId = 0;
        private int roleId;
        private int serverId;
    }

    public GGRedeemRequest(String str, int i5, int i6, long j5) {
        this.accessToken = str;
        this.serverId = i5;
        this.roleId = i6;
        this.rebateCardId = j5;
    }

    public Map a() {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", this.accessToken);
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(this.serverId));
        hashMap.put("app_role_id", String.valueOf(this.roleId));
        long j5 = this.rebateCardId;
        if (j5 > 0) {
            hashMap.put("rebate_card_id", String.valueOf(j5));
        }
        return hashMap;
    }

    public long b() {
        return this.rebateCardId;
    }
}
