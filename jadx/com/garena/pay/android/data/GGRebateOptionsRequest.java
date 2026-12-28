package com.garena.pay.android.data;

import D2.a;
import android.content.Context;
import android.text.TextUtils;
import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.helper.C0713k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGRebateOptionsRequest {
    private final String appId;
    private Locale locale;
    private final String openId;
    private final int platform;
    private List<Long> rebateIds;
    private final int roleId;
    private final int serverId;
    private final String token;

    public static class GGRebateOptionsRequestBuilder {
        private String appId;
        private Locale locale;
        private String openId;
        private int platform;
        private String token;
        private int serverId = 0;
        private int roleId = 0;
        private List<Long> rebateIds = new ArrayList();

        public GGRebateOptionsRequest a() {
            Locale locale = this.locale;
            return locale == null ? new GGRebateOptionsRequest(this.appId, this.platform, this.openId, this.token, this.serverId, this.roleId, this.rebateIds) : new GGRebateOptionsRequest(this.appId, this.platform, this.openId, this.token, this.serverId, this.roleId, locale, this.rebateIds);
        }

        public GGRebateOptionsRequestBuilder b(String str) {
            this.appId = str;
            return this;
        }

        public GGRebateOptionsRequestBuilder c(Locale locale) {
            this.locale = locale;
            return this;
        }

        public GGRebateOptionsRequestBuilder d(String str) {
            this.openId = str;
            return this;
        }

        public GGRebateOptionsRequestBuilder e(int i5) {
            this.platform = i5;
            return this;
        }

        public GGRebateOptionsRequestBuilder f(List list) {
            if (list != null) {
                this.rebateIds = new ArrayList(list);
                return this;
            }
            this.rebateIds = new ArrayList();
            return this;
        }

        public GGRebateOptionsRequestBuilder g(int i5) {
            this.roleId = i5;
            return this;
        }

        public GGRebateOptionsRequestBuilder h(int i5) {
            this.serverId = i5;
            return this;
        }

        public GGRebateOptionsRequestBuilder i(String str) {
            this.token = str;
            return this;
        }
    }

    public GGRebateOptionsRequest(String str, int i5, String str2, String str3, int i6, int i7, Locale locale, List<Long> list) {
        A.d();
        this.appId = str;
        this.platform = i5;
        this.openId = str2;
        this.token = str3;
        this.serverId = i6;
        this.roleId = i7;
        this.locale = locale;
        this.rebateIds = list;
    }

    public Map a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", this.token);
        hashMap.put("app_id", this.appId);
        hashMap.put("open_id", this.openId);
        hashMap.put("platform", String.valueOf(this.platform));
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(this.serverId));
        hashMap.put("app_role_id", String.valueOf(this.roleId));
        Locale locale = this.locale;
        if (locale != null) {
            hashMap.put("locale", A.f(locale));
        } else {
            hashMap.put("locale", A.f(A.e(context)));
        }
        List<Long> list = this.rebateIds;
        if (list != null && !list.isEmpty()) {
            hashMap.put("for_rebate_ids", TextUtils.join(",", this.rebateIds));
        }
        if (a.f344a.d()) {
            hashMap.put("for_channel_id", String.valueOf(999999));
        }
        C0713k.a("Rebate Options Get Request Data %s", hashMap.toString());
        return hashMap;
    }

    public GGRebateOptionsRequest(String str, int i5, String str2, String str3, int i6, int i7, List<Long> list) {
        this.locale = A.d();
        this.appId = str;
        this.platform = i5;
        this.openId = str2;
        this.token = str3;
        this.serverId = i6;
        this.roleId = i7;
        this.rebateIds = list;
    }
}
