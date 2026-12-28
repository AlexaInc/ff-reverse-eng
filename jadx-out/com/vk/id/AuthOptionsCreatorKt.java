package com.vk.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AuthOptionsCreatorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOAuthParams(org.json.JSONObject jSONObject, java.util.Set<java.lang.String> set) {
        jSONObject.put("scope", kotlin.collections.CollectionsKt.V(set, " ", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addStatParams(org.json.JSONObject jSONObject, org.json.JSONObject jSONObject2) {
        jSONObject.put("stats_info", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final org.json.JSONObject createStatsInfo(com.vk.id.StatParams statParams) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        if (statParams != null) {
            jSONObject.put("flow_source", statParams.getFlowSource());
            jSONObject.put("session_id", statParams.getSessionId());
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String toBase64(org.json.JSONObject jSONObject) {
        java.lang.String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        java.lang.String encodeToString = android.util.Base64.encodeToString(kotlin.text.StringsKt.v(jSONObject2), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = encodeToString.length();
        for (int i9 = 0; i9 < length; i9++) {
            char charAt = encodeToString.charAt(i9);
            if (charAt != '\n') {
                sb.append(charAt);
            }
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
