package t2;

/* renamed from: t2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3260a {

    /* renamed from: d, reason: collision with root package name */
    public static final t2.C3260a.C0383a f30791d = new t2.C3260a.C0383a(null);

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f30792a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f30793b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Long f30794c;

    /* renamed from: t2.a$a, reason: collision with other inner class name */
    public static final class C0383a {
        public /* synthetic */ C0383a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0383a() {
        }
    }

    public C3260a(java.lang.String str) {
        this.f30794c = java.lang.Long.valueOf(java.lang.System.currentTimeMillis() / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        this.f30793b = str;
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("error_log_");
        java.lang.Long l9 = this.f30794c;
        kotlin.jvm.internal.Intrinsics.d(l9, "null cannot be cast to non-null type kotlin.Long");
        stringBuffer.append(l9.longValue());
        stringBuffer.append(".json");
        java.lang.String stringBuffer2 = stringBuffer.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        this.f30792a = stringBuffer2;
    }

    public final void a() {
        p2.C3113k.d(this.f30792a);
    }

    public final int b(t2.C3260a data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        java.lang.Long l9 = this.f30794c;
        if (l9 == null) {
            return -1;
        }
        long longValue = l9.longValue();
        java.lang.Long l10 = data.f30794c;
        if (l10 != null) {
            return kotlin.jvm.internal.Intrinsics.g(l10.longValue(), longValue);
        }
        return 1;
    }

    public final org.json.JSONObject c() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            java.lang.Long l9 = this.f30794c;
            if (l9 != null) {
                jSONObject.put("timestamp", l9);
            }
            jSONObject.put("error_message", this.f30793b);
            return jSONObject;
        } catch (org.json.JSONException unused) {
            return null;
        }
    }

    public final boolean d() {
        return (this.f30793b == null || this.f30794c == null) ? false : true;
    }

    public final void e() {
        if (d()) {
            p2.C3113k.t(this.f30792a, toString());
        }
    }

    public java.lang.String toString() {
        org.json.JSONObject c9 = c();
        if (c9 == null) {
            return super.toString();
        }
        java.lang.String jSONObject = c9.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    public C3260a(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        java.lang.String name = file.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.f30792a = name;
        org.json.JSONObject r9 = p2.C3113k.r(name, true);
        if (r9 != null) {
            this.f30794c = java.lang.Long.valueOf(r9.optLong("timestamp", 0L));
            this.f30793b = r9.optString("error_message", null);
        }
    }
}
