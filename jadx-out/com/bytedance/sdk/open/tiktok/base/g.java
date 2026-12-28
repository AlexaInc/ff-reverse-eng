package com.bytedance.sdk.open.tiktok.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g {

    @com.google.gson.annotations.SerializedName("appId")
    private java.lang.String appId;

    @com.google.gson.annotations.SerializedName("appTitle")
    private java.lang.String appTitle;

    @com.google.gson.annotations.SerializedName("appUrl")
    private java.lang.String appUrl;

    @com.google.gson.annotations.SerializedName("description")
    private java.lang.String description;

    public static com.bytedance.sdk.open.tiktok.base.g b(android.os.Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        java.lang.String string = bundle.getString("_aweme_open_sdk_params_micro_app_info");
        try {
            if (!android.text.TextUtils.isEmpty(string)) {
                return (com.bytedance.sdk.open.tiktok.base.g) new com.google.gson.Gson().fromJson(string, com.bytedance.sdk.open.tiktok.base.g.class);
            }
        } catch (com.google.gson.JsonSyntaxException e9) {
            e9.printStackTrace();
        }
        return null;
    }

    public void a(android.os.Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putString("_aweme_open_sdk_params_micro_app_info", new com.google.gson.Gson().toJson(this));
    }
}
