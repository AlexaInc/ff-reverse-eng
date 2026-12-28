package com.appsflyer.deeplink;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DeepLink {
    public final org.json.JSONObject getCurrencyIso4217Code;

    private DeepLink(org.json.JSONObject jSONObject) {
        this.getCurrencyIso4217Code = jSONObject;
    }

    public static com.appsflyer.deeplink.DeepLink getMediationNetwork(java.util.Map<java.lang.String, java.lang.String> map) throws org.json.JSONException {
        java.util.Set<java.lang.String> keySet = map.keySet();
        keySet.removeAll(java.util.Arrays.asList("install_time", "pid", "c", "af_prt", "af_mp", "clickid", "af_siteid", "af_sub_siteid", "af_click_lookback", "af_viewthrough_lookback", "af_keywords", "af_cost_model", "af_cost_currency", "af_cost_value", "af_r", "af_web_dp", "af_force_deeplink", "af_ref", "is_incentivized", "af_param_forwarding", "is_retargeting", "af_reengagement_window", "is_branded_link", "is_universal_link", "af_generated_clk", "transaction_id", "af_fp_lookback_window", "af_vt_fp_lookback_window", "af_fp_priority", "af_generate_clk", "af_inactivity_window", "af_ol_red", "af_attr", "af_ol_lp", "af_blank_red", "af_source", "af_lp_src", "af_src_browser", "af_tranid", "af_wrt_clk", "af_ua", "af_ip", "af_lang", "advertising_id", "sha1_advertising_id", "md5_advertising_id", "android_id", "sha1_android_id", "md5_android_id", "imei", "sha1_imei", "md5_imei", "oaid", "sha1_oaid", "md5_oaid", "af_android_url", "sha1_el", "fire_advertising_id", "sha1_fire_advertising_id", "idfa", "md5_idfa", "af_ios_url", "af_ios_fallback", "sha1_idfa", "mac", "sha1_mac", "af_banner", "af_slk_web_endpoint", "af_chrome_lp", "af_android_custom_url", "af_ios_custom_url", "af_enc_data", "engmnt_source", "redirect_response_data", "shortlink", "advertiserId", "sha1_advertiserId", "advertiser_id", "sha1_advertiser_id", "muid", "idfv", "md5_idfv", "sha1_idfv", "af_installpostback", "http_referrer", "af_model", "af_os", "md5_advertiserId", "af_video_total_length", "af_video_played_length", "af_playable_played_length", "af_ad_time_viewed", "af_ad_displayed_percent", "af_audio_total_length", "af_audio_played_length", "af_status", "af_web_id", "af_deeplink"));
        java.util.HashMap hashMap = new java.util.HashMap();
        for (java.lang.String str : keySet) {
            hashMap.put(str, map.get(str));
        }
        return getMonetizationNetwork(new org.json.JSONObject(hashMap));
    }

    public static com.appsflyer.deeplink.DeepLink getMonetizationNetwork(org.json.JSONObject jSONObject) throws org.json.JSONException {
        org.json.JSONObject optJSONObject = jSONObject.optJSONObject("custom_params");
        if (optJSONObject != null) {
            jSONObject.remove("custom_params");
            java.util.Iterator<java.lang.String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                java.lang.String next = keys.next();
                jSONObject.put(next, optJSONObject.opt(next));
            }
        }
        return new com.appsflyer.deeplink.DeepLink(jSONObject);
    }

    public java.lang.String getAfSub1() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("af_sub1");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getAfSub2() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("af_sub2");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getAfSub3() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("af_sub3");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getAfSub4() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("af_sub4");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getAfSub5() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("af_sub5");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getCampaign() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("campaign");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getCampaignId() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("campaign_id");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public org.json.JSONObject getClickEvent() {
        return this.getCurrencyIso4217Code;
    }

    public java.lang.String getClickHttpReferrer() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("click_http_referrer");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getDeepLinkValue() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("deep_link_value");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getMatchType() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("match_type");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getMediaSource() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("media_source");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.String) opt;
    }

    public java.lang.String getStringValue(java.lang.String str) {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt(str);
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        if (opt == null) {
            return null;
        }
        return java.lang.String.valueOf(opt);
    }

    public java.lang.Boolean isDeferred() {
        java.lang.Object opt = this.getCurrencyIso4217Code.opt("is_deferred");
        if (opt == org.json.JSONObject.NULL) {
            opt = null;
        }
        return (java.lang.Boolean) opt;
    }

    public java.lang.String toString() {
        return this.getCurrencyIso4217Code.toString();
    }
}
