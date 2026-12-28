package P6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements P6.b {
    @Override // P6.b
    public org.json.JSONObject a(java.io.InputStream responseBodyStream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseBodyStream, "responseBodyStream");
        java.lang.Object nextValue = new org.json.JSONTokener(L6.b.b(responseBodyStream, null, 1, null)).nextValue();
        if (nextValue instanceof org.json.JSONObject) {
            return (org.json.JSONObject) nextValue;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("root_response", nextValue);
        return jSONObject;
    }

    @Override // P6.b
    public boolean b(java.lang.String contentType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentType, "contentType");
        return kotlin.text.StringsKt.N(contentType, "application/json", true) || kotlin.text.StringsKt.N(contentType, "text/javascript", true);
    }
}
