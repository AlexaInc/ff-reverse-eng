package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GGRebateOptionsRequest {
    private final java.lang.String appId;
    private java.util.Locale locale;
    private final java.lang.String openId;
    private final int platform;
    private java.util.List<java.lang.Long> rebateIds;
    private final int roleId;
    private final int serverId;
    private final java.lang.String token;

    public static class GGRebateOptionsRequestBuilder {
        private java.lang.String appId;
        private java.util.Locale locale;
        private java.lang.String openId;
        private int platform;
        private java.lang.String token;
        private int serverId = 0;
        private int roleId = 0;
        private java.util.List<java.lang.Long> rebateIds = new java.util.ArrayList();

        public com.garena.pay.android.data.GGRebateOptionsRequest a() {
            java.util.Locale locale = this.locale;
            return locale == null ? new com.garena.pay.android.data.GGRebateOptionsRequest(this.appId, this.platform, this.openId, this.token, this.serverId, this.roleId, this.rebateIds) : new com.garena.pay.android.data.GGRebateOptionsRequest(this.appId, this.platform, this.openId, this.token, this.serverId, this.roleId, locale, this.rebateIds);
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder b(java.lang.String str) {
            this.appId = str;
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder c(java.util.Locale locale) {
            this.locale = locale;
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder d(java.lang.String str) {
            this.openId = str;
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder e(int i9) {
            this.platform = i9;
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder f(java.util.List list) {
            if (list != null) {
                this.rebateIds = new java.util.ArrayList(list);
                return this;
            }
            this.rebateIds = new java.util.ArrayList();
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder g(int i9) {
            this.roleId = i9;
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder h(int i9) {
            this.serverId = i9;
            return this;
        }

        public com.garena.pay.android.data.GGRebateOptionsRequest.GGRebateOptionsRequestBuilder i(java.lang.String str) {
            this.token = str;
            return this;
        }
    }

    public GGRebateOptionsRequest(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, int i10, int i11, java.util.Locale locale, java.util.List<java.lang.Long> list) {
        com.beetalk.sdk.helper.A.d();
        this.appId = str;
        this.platform = i9;
        this.openId = str2;
        this.token = str3;
        this.serverId = i10;
        this.roleId = i11;
        this.locale = locale;
        this.rebateIds = list;
    }

    public java.util.Map a(android.content.Context context) {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put("access_token", this.token);
        hashMap.put("app_id", this.appId);
        hashMap.put("open_id", this.openId);
        hashMap.put("platform", java.lang.String.valueOf(this.platform));
        hashMap.put("client_type", java.lang.String.valueOf(2));
        hashMap.put("app_server_id", java.lang.String.valueOf(this.serverId));
        hashMap.put("app_role_id", java.lang.String.valueOf(this.roleId));
        java.util.Locale locale = this.locale;
        if (locale != null) {
            hashMap.put("locale", com.beetalk.sdk.helper.A.f(locale));
        } else {
            hashMap.put("locale", com.beetalk.sdk.helper.A.f(com.beetalk.sdk.helper.A.e(context)));
        }
        java.util.List<java.lang.Long> list = this.rebateIds;
        if (list != null && !list.isEmpty()) {
            hashMap.put("for_rebate_ids", android.text.TextUtils.join(",", this.rebateIds));
        }
        if (D2.a.f540a.d()) {
            hashMap.put("for_channel_id", java.lang.String.valueOf(999999));
        }
        com.beetalk.sdk.helper.C1073k.a("Rebate Options Get Request Data %s", hashMap.toString());
        return hashMap;
    }

    public GGRebateOptionsRequest(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, int i10, int i11, java.util.List<java.lang.Long> list) {
        this.locale = com.beetalk.sdk.helper.A.d();
        this.appId = str;
        this.platform = i9;
        this.openId = str2;
        this.token = str3;
        this.serverId = i10;
        this.roleId = i11;
        this.rebateIds = list;
    }
}
