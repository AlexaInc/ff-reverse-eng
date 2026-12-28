package t2;

import com.FF.voiceengine.FFVoiceConst;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2279k;

/* renamed from: t2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2371a {

    /* renamed from: d, reason: collision with root package name */
    public static final C0253a f23082d = new C0253a(null);

    /* renamed from: a, reason: collision with root package name */
    private String f23083a;

    /* renamed from: b, reason: collision with root package name */
    private String f23084b;

    /* renamed from: c, reason: collision with root package name */
    private Long f23085c;

    /* renamed from: t2.a$a, reason: collision with other inner class name */
    public static final class C0253a {
        public /* synthetic */ C0253a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0253a() {
        }
    }

    public C2371a(String str) {
        this.f23085c = Long.valueOf(System.currentTimeMillis() / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        this.f23084b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l5 = this.f23085c;
        Intrinsics.d(l5, "null cannot be cast to non-null type kotlin.Long");
        stringBuffer.append(l5.longValue());
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        this.f23083a = stringBuffer2;
    }

    public final void a() {
        C2279k.d(this.f23083a);
    }

    public final int b(C2371a c2371a) {
        Intrinsics.checkNotNullParameter(c2371a, "data");
        Long l5 = this.f23085c;
        if (l5 == null) {
            return -1;
        }
        long longValue = l5.longValue();
        Long l6 = c2371a.f23085c;
        if (l6 != null) {
            return Intrinsics.g(l6.longValue(), longValue);
        }
        return 1;
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l5 = this.f23085c;
            if (l5 != null) {
                jSONObject.put("timestamp", l5);
            }
            jSONObject.put("error_message", this.f23084b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean d() {
        return (this.f23084b == null || this.f23085c == null) ? false : true;
    }

    public final void e() {
        if (d()) {
            C2279k.t(this.f23083a, toString());
        }
    }

    public String toString() {
        JSONObject c5 = c();
        if (c5 == null) {
            return super.toString();
        }
        String jSONObject = c5.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    public C2371a(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.f23083a = name;
        JSONObject r5 = C2279k.r(name, true);
        if (r5 != null) {
            this.f23085c = Long.valueOf(r5.optLong("timestamp", 0L));
            this.f23084b = r5.optString("error_message", null);
        }
    }
}
