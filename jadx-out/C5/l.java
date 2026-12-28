package C5;

/* loaded from: /home/user/ff_apk/classes3.dex */
class l implements C5.i {
    l() {
    }

    private static C5.d.a b(org.json.JSONObject jSONObject) {
        return new C5.d.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    private static C5.d.b c(org.json.JSONObject jSONObject) {
        return new C5.d.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    private static long d(com.google.firebase.crashlytics.internal.common.C c9, long j9, org.json.JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : c9.a() + (j9 * 1000);
    }

    @Override // C5.i
    public C5.d a(com.google.firebase.crashlytics.internal.common.C c9, org.json.JSONObject jSONObject) {
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        return new C5.d(d(c9, optInt2, jSONObject), jSONObject.has("session") ? c(jSONObject.getJSONObject("session")) : c(new org.json.JSONObject()), b(jSONObject.getJSONObject("features")), optInt, optInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
