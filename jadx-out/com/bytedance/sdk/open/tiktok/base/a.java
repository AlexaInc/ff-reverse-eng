package com.bytedance.sdk.open.tiktok.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    @com.google.gson.annotations.SerializedName("anchor_business_type")
    int mAnchorBusinessType;

    @com.google.gson.annotations.SerializedName("anchor_content")
    java.lang.String mAnchorContent;

    @com.google.gson.annotations.SerializedName("anchor_title")
    java.lang.String mAnchorTitle;

    public static com.bytedance.sdk.open.tiktok.base.a c(android.os.Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        java.lang.String string = bundle.getString("_aweme_open_sdk_params_anchor_info");
        try {
            if (!android.text.TextUtils.isEmpty(string)) {
                return (com.bytedance.sdk.open.tiktok.base.a) new com.google.gson.Gson().fromJson(string, com.bytedance.sdk.open.tiktok.base.a.class);
            }
        } catch (com.google.gson.JsonSyntaxException e9) {
            e9.printStackTrace();
        }
        return null;
    }

    public int a() {
        return this.mAnchorBusinessType;
    }

    public void b(android.os.Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putString("_aweme_open_sdk_params_anchor_info", new com.google.gson.Gson().toJson(this));
    }
}
