package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GGRedeemRequest {
    private final java.lang.String accessToken;
    private final long rebateCardId;
    private final int roleId;
    private final int serverId;

    public static class GGRedeemRequestBuilder {
        private java.lang.String accessToken;
        private long rebateCardId = 0;
        private int roleId;
        private int serverId;
    }

    public GGRedeemRequest(java.lang.String str, int i9, int i10, long j9) {
        this.accessToken = str;
        this.serverId = i9;
        this.roleId = i10;
        this.rebateCardId = j9;
    }

    public java.util.Map a() {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put("access_token", this.accessToken);
        hashMap.put("client_type", java.lang.String.valueOf(2));
        hashMap.put("app_server_id", java.lang.String.valueOf(this.serverId));
        hashMap.put("app_role_id", java.lang.String.valueOf(this.roleId));
        long j9 = this.rebateCardId;
        if (j9 > 0) {
            hashMap.put("rebate_card_id", java.lang.String.valueOf(j9));
        }
        return hashMap;
    }

    public long b() {
        return this.rebateCardId;
    }
}
