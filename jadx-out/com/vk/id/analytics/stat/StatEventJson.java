package com.vk.id.analytics.stat;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class StatEventJson {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.analytics.stat.StatEventJson.Companion Companion = new com.vk.id.analytics.stat.StatEventJson.Companion(null);

    @org.jetbrains.annotations.NotNull
    private static final java.util.List<java.lang.String> specialParams = kotlin.collections.CollectionsKt.n("screen_current", "screen_to", "error", "wrapper_sdk_type", "app_id", "external_device_id");

    @org.jetbrains.annotations.NotNull
    private static final java.util.Set<java.lang.String> techEvents = kotlin.collections.L.d("vkid_sdk_init");

    @org.jetbrains.annotations.NotNull
    private final org.json.JSONObject json;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public StatEventJson(@org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam[] params, int i9, int i10) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.lang.String str2 = "nowhere";
        for (com.vk.id.analytics.VKIDAnalytics.EventParam eventParam : params) {
            java.lang.String name2 = eventParam.getName();
            str = "";
            if (kotlin.jvm.internal.Intrinsics.a(name2, "screen")) {
                java.lang.String strValue = eventParam.getStrValue();
                str2 = strValue != null ? strValue : "";
            } else if (specialParams.contains(name2)) {
                java.lang.String name3 = eventParam.getName();
                java.lang.String strValue2 = eventParam.getStrValue();
                if (strValue2 == null) {
                    java.lang.Integer intValue = eventParam.getIntValue();
                    if (intValue != null) {
                        str = intValue;
                    }
                } else {
                    str = strValue2;
                }
                linkedHashMap.put(name3, str);
            } else {
                arrayList.add(eventParam);
            }
        }
        this.json = actionJson(actionForEvent(name), str2, techEvents.contains(name) ? techEventJson(name, arrayList, linkedHashMap) : eventJson(name, arrayList, linkedHashMap), i9, i10);
    }

    private final java.lang.String actionForEvent(java.lang.String str) {
        return techEvents.contains(str) ? "type_sak_sessions_event_item" : "type_registration_item";
    }

    private final org.json.JSONObject actionJson(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject, int i9, int i10) {
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        jSONObject2.put("id", i9);
        jSONObject2.put("prev_event_id", i10);
        jSONObject2.put("prev_nav_id", 0);
        jSONObject2.put("screen", str2);
        jSONObject2.put("timestamp", java.lang.String.valueOf(java.lang.System.currentTimeMillis()));
        jSONObject2.put("type", "type_action");
        org.json.JSONObject jSONObject3 = new org.json.JSONObject();
        jSONObject3.put("type", str);
        jSONObject3.put(str, jSONObject);
        kotlin.Unit unit = kotlin.Unit.f27331a;
        jSONObject2.put("type_action", jSONObject3);
        return jSONObject2;
    }

    private final org.json.JSONObject eventJson(java.lang.String str, java.util.List<com.vk.id.analytics.VKIDAnalytics.EventParam> list, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("event_type", str);
        putFields(jSONObject, list);
        for (java.util.Map.Entry<java.lang.String, ? extends java.lang.Object> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    private final void putFields(org.json.JSONObject jSONObject, java.util.List<com.vk.id.analytics.VKIDAnalytics.EventParam> list) {
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        for (com.vk.id.analytics.VKIDAnalytics.EventParam eventParam : list) {
            org.json.JSONObject jSONObject2 = new org.json.JSONObject();
            jSONObject2.put("name", eventParam.getName());
            if (eventParam.getStrValue() != null) {
                jSONObject2.put("value", eventParam.getStrValue());
            } else if (eventParam.getIntValue() != null) {
                jSONObject2.put("value", eventParam.getIntValue().intValue());
            }
            jSONArray.put(jSONObject2);
        }
        kotlin.Unit unit = kotlin.Unit.f27331a;
        jSONObject.put("fields", jSONArray);
    }

    private final org.json.JSONObject techEventJson(java.lang.String str, java.util.List<com.vk.id.analytics.VKIDAnalytics.EventParam> list, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("step", str);
        putFields(jSONObject, list);
        for (java.util.Map.Entry<java.lang.String, ? extends java.lang.Object> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    @org.jetbrains.annotations.NotNull
    public final org.json.JSONObject getJson() {
        return this.json;
    }
}
