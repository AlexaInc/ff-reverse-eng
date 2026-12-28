package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VkAuthSilentAuthProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int getInt(org.json.JSONObject jSONObject, java.lang.String str, int i9) throws org.json.JSONException {
        return jSONObject.has(str) ? jSONObject.getInt(str) : i9;
    }
}
