package com.appsflyer.deeplink;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DeepLinkResult {
    private final com.appsflyer.deeplink.DeepLink deepLink;
    private final com.appsflyer.deeplink.DeepLinkResult.Error error;

    @androidx.annotation.NonNull
    private final com.appsflyer.deeplink.DeepLinkResult.Status status;

    public enum Error {
        TIMEOUT,
        NETWORK,
        HTTP_STATUS_CODE,
        UNEXPECTED,
        DEVELOPER_ERROR
    }

    public enum Status {
        FOUND,
        NOT_FOUND,
        ERROR
    }

    public DeepLinkResult(com.appsflyer.deeplink.DeepLink deepLink, com.appsflyer.deeplink.DeepLinkResult.Error error) {
        this.deepLink = deepLink;
        this.error = error;
        if (error != null) {
            this.status = com.appsflyer.deeplink.DeepLinkResult.Status.ERROR;
        } else if (deepLink != null) {
            this.status = com.appsflyer.deeplink.DeepLinkResult.Status.FOUND;
        } else {
            this.status = com.appsflyer.deeplink.DeepLinkResult.Status.NOT_FOUND;
        }
    }

    public com.appsflyer.deeplink.DeepLink getDeepLink() {
        return this.deepLink;
    }

    public com.appsflyer.deeplink.DeepLinkResult.Error getError() {
        return this.error;
    }

    @androidx.annotation.NonNull
    public com.appsflyer.deeplink.DeepLinkResult.Status getStatus() {
        return this.status;
    }

    public java.lang.String toString() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put("deepLink", this.deepLink);
            jSONObject.put("error", this.error);
            jSONObject.put("status", this.status);
        } catch (org.json.JSONException e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("error while creating deep link json", e9);
        }
        return jSONObject.toString();
    }
}
