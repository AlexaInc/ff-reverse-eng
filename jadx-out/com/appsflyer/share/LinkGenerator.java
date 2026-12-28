package com.appsflyer.share;

import com.appsflyer.internal.AFe1nSDK.AnonymousClass3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LinkGenerator {
    java.lang.String AFAdRevenueData;
    private java.lang.String areAllFieldsValid;
    private java.lang.String component1;
    private java.lang.String component2;
    private java.lang.String component3;
    private java.lang.String component4;
    private java.lang.String equals;
    private java.lang.String getCurrencyIso4217Code;
    private java.lang.String getMediationNetwork;
    java.lang.String getMonetizationNetwork;
    private final java.lang.String getRevenue;
    private final java.util.Map<java.lang.String, java.lang.String> hashCode = new java.util.HashMap();
    private java.lang.String toString;

    public interface ResponseListener {
        void onResponse(java.lang.String str);

        void onResponseError(java.lang.String str);
    }

    public LinkGenerator(java.lang.String str) {
        this.getRevenue = str;
    }

    private java.util.Map<java.lang.String, java.lang.String> AFAdRevenueData() {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put("pid", this.getRevenue);
        java.lang.String str = this.component3;
        if (str != null) {
            hashMap.put("af_referrer_uid", str);
        }
        java.lang.String str2 = this.getMediationNetwork;
        if (str2 != null) {
            hashMap.put(com.appsflyer.AFInAppEventParameterName.AF_CHANNEL, str2);
        }
        java.lang.String str3 = this.component1;
        if (str3 != null) {
            hashMap.put("af_referrer_customer_id", str3);
        }
        java.lang.String str4 = this.getCurrencyIso4217Code;
        if (str4 != null) {
            hashMap.put("c", str4);
        }
        java.lang.String str5 = this.component4;
        if (str5 != null) {
            hashMap.put("af_referrer_name", str5);
        }
        java.lang.String str6 = this.areAllFieldsValid;
        if (str6 != null) {
            hashMap.put("af_referrer_image_url", str6);
        }
        if (this.equals != null) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(this.equals);
            java.lang.String str7 = this.component2;
            if (str7 != null) {
                this.component2 = str7.replaceFirst("^[/]", "");
                sb.append(this.equals.endsWith("/") ? "" : "/");
                sb.append(this.component2);
            }
            hashMap.put("af_dp", sb.toString());
        }
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : this.hashCode.entrySet()) {
            hashMap.put(entry.getKey(), entry.getValue());
        }
        return com.appsflyer.internal.AFj1dSDK.getMediationNetwork(hashMap);
    }

    public com.appsflyer.share.LinkGenerator addParameter(java.lang.String str, java.lang.String str2) {
        this.hashCode.put(str, str2);
        return this;
    }

    public com.appsflyer.share.LinkGenerator addParameters(java.util.Map<java.lang.String, java.lang.String> map) {
        if (map != null) {
            this.hashCode.putAll(map);
        }
        return this;
    }

    public java.lang.String generateLink() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String str = this.getMonetizationNetwork;
        if (str == null || !str.startsWith("http")) {
            sb.append(java.lang.String.format(com.appsflyer.internal.AFk1uSDK.getMediationNetwork, com.appsflyer.AppsFlyerLib.getInstance().getHostPrefix(), com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork().getHostName()));
        } else {
            sb.append(this.getMonetizationNetwork);
        }
        if (this.AFAdRevenueData != null) {
            sb.append('/');
            sb.append(this.AFAdRevenueData);
        }
        java.util.Map<java.lang.String, java.lang.String> AFAdRevenueData = AFAdRevenueData();
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : AFAdRevenueData.entrySet()) {
            if (sb2.length() == 0) {
                sb2.append('?');
            } else {
                sb2.append('&');
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public java.lang.String getBrandDomain() {
        return this.toString;
    }

    public java.lang.String getCampaign() {
        return this.getCurrencyIso4217Code;
    }

    public java.lang.String getChannel() {
        return this.getMediationNetwork;
    }

    public java.lang.String getMediaSource() {
        return this.getRevenue;
    }

    public java.util.Map<java.lang.String, java.lang.String> getUserParams() {
        return new java.util.HashMap(this.hashCode);
    }

    public com.appsflyer.share.LinkGenerator setBaseDeeplink(java.lang.String str) {
        this.equals = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setBaseURL(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (str == null || str.length() <= 0) {
            this.getMonetizationNetwork = java.lang.String.format("https://%s/%s", java.lang.String.format("%sapp.%s", com.appsflyer.AppsFlyerLib.getInstance().getHostPrefix(), com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork().getHostName()), str3);
            return this;
        }
        if (str2 == null || str2.length() < 5) {
            str2 = "go.onelink.me";
        }
        this.getMonetizationNetwork = java.lang.String.format("https://%s/%s", str2, str);
        return this;
    }

    public com.appsflyer.share.LinkGenerator setBrandDomain(java.lang.String str) {
        this.toString = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setCampaign(java.lang.String str) {
        this.getCurrencyIso4217Code = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setChannel(java.lang.String str) {
        this.getMediationNetwork = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setDeeplinkPath(java.lang.String str) {
        this.component2 = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setReferrerCustomerId(java.lang.String str) {
        this.component1 = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setReferrerImageURL(java.lang.String str) {
        this.areAllFieldsValid = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setReferrerName(java.lang.String str) {
        this.component4 = str;
        return this;
    }

    public com.appsflyer.share.LinkGenerator setReferrerUID(java.lang.String str) {
        this.component3 = str;
        return this;
    }

    public void generateLink(android.content.Context context, com.appsflyer.share.LinkGenerator.ResponseListener responseListener) {
        java.lang.String string = com.appsflyer.AppsFlyerProperties.getInstance().getString(com.appsflyer.AppsFlyerProperties.ONELINK_ID);
        java.lang.String str = this.toString;
        java.util.Map<java.lang.String, java.lang.String> AFAdRevenueData = AFAdRevenueData();
        if (com.appsflyer.AppsFlyerProperties.getInstance().getBoolean(com.appsflyer.AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            com.appsflyer.AFLogger.afInfoLog("CustomerUserId not set, generate User Invite Link is disabled", true);
            return;
        }
        com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork().getMediationNetwork(context);
        com.appsflyer.internal.AFa1uSDK monetizationNetwork = com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork();
        com.appsflyer.internal.AFc1bSDK aFc1bSDK = (com.appsflyer.internal.AFc1bSDK) com.appsflyer.internal.AFa1uSDK.getRevenue(new java.lang.Object[]{monetizationNetwork}, 389316487, -389316474, java.lang.System.identityHashCode(monetizationNetwork));
        com.appsflyer.internal.AFe1kSDK aFe1kSDK = new com.appsflyer.internal.AFe1kSDK(aFc1bSDK, java.util.UUID.randomUUID(), string, AFAdRevenueData, str, responseListener, this);
        com.appsflyer.internal.AFe1nSDK copydefault = aFc1bSDK.copydefault();
        copydefault.AFAdRevenueData.execute(copydefault.new AnonymousClass3(aFe1kSDK));
    }

    @java.lang.Deprecated
    public void generateLink(android.content.Context context, final com.appsflyer.CreateOneLinkHttpTask.ResponseListener responseListener) {
        generateLink(context, new com.appsflyer.share.LinkGenerator.ResponseListener() { // from class: com.appsflyer.share.LinkGenerator.1
            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public final void onResponse(java.lang.String str) {
                responseListener.onResponse(str);
            }

            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public final void onResponseError(java.lang.String str) {
                responseListener.onResponseError(str);
            }
        });
    }
}
