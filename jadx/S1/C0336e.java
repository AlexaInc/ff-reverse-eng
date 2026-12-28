package S1;

import android.os.Bundle;
import com.FF.voiceengine.FFVoiceConst;
import d2.C1454a;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import n2.C2207H;
import n2.W;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: S1.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0336e implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public static final a f2405f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final HashSet f2406g = new HashSet();
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f2407a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2408b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f2409c;

    /* renamed from: d, reason: collision with root package name */
    private final String f2410d;

    /* renamed from: e, reason: collision with root package name */
    private final String f2411e;

    /* renamed from: S1.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(String str) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                Charset forName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(forName, "forName(charsetName)");
                byte[] bytes = str.getBytes(forName);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                messageDigest.update(bytes, 0, bytes.length);
                byte[] digest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                return a2.g.c(digest);
            } catch (UnsupportedEncodingException e5) {
                W.j0("Failed to generate checksum: ", e5);
                return "1";
            } catch (NoSuchAlgorithmException e6) {
                W.j0("Failed to generate checksum: ", e6);
                return "0";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(String str) {
            boolean contains;
            if (str == null || str.length() == 0 || str.length() > 40) {
                if (str == null) {
                    str = "<None Provided>";
                }
                G7.G g5 = G7.G.a;
                String format = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                throw new R1.j(format);
            }
            synchronized (C0336e.f2406g) {
                contains = C0336e.f2406g.contains(str);
                Unit unit = Unit.a;
            }
            if (contains) {
                return;
            }
            if (new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").h(str)) {
                synchronized (C0336e.f2406g) {
                    C0336e.f2406g.add(str);
                }
            } else {
                G7.G g6 = G7.G.a;
                String format2 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(format2, "format(format, *args)");
                throw new R1.j(format2);
            }
        }

        private a() {
        }
    }

    /* renamed from: S1.e$b */
    public static final class b implements Serializable {

        /* renamed from: e, reason: collision with root package name */
        public static final a f2412e = new a(null);
        private static final long serialVersionUID = 20160803001L;

        /* renamed from: a, reason: collision with root package name */
        private final String f2413a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f2414b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f2415c;

        /* renamed from: d, reason: collision with root package name */
        private final String f2416d;

        /* renamed from: S1.e$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(String str, boolean z5, boolean z6, String str2) {
            Intrinsics.checkNotNullParameter(str, "jsonString");
            this.f2413a = str;
            this.f2414b = z5;
            this.f2415c = z6;
            this.f2416d = str2;
        }

        private final Object readResolve() throws JSONException, ObjectStreamException {
            return new C0336e(this.f2413a, this.f2414b, this.f2415c, this.f2416d, null);
        }
    }

    public /* synthetic */ C0336e(String str, boolean z5, boolean z6, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z5, z6, str2);
    }

    private final String b() {
        a aVar = f2405f;
        String jSONObject = this.f2407a.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return aVar.c(jSONObject);
    }

    private final JSONObject d(String str, String str2, Double d5, Bundle bundle, UUID uuid) {
        a aVar = f2405f;
        aVar.d(str2);
        JSONObject jSONObject = new JSONObject();
        String e5 = C1454a.e(str2);
        jSONObject.put("_eventName", e5);
        jSONObject.put("_eventName_md5", aVar.c(e5));
        jSONObject.put("_logTime", System.currentTimeMillis() / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            Map i5 = i(bundle);
            for (String str3 : i5.keySet()) {
                jSONObject.put(str3, i5.get(str3));
            }
        }
        if (d5 != null) {
            jSONObject.put("_valueToSum", d5.doubleValue());
        }
        if (this.f2409c) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.f2408b) {
            jSONObject.put("_implicitlyLogged", "1");
            return jSONObject;
        }
        C2207H.a aVar2 = C2207H.f22397e;
        R1.B b5 = R1.B.f2210e;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        aVar2.c(b5, "AppEvents", "Created app event '%s'", jSONObject2);
        return jSONObject;
    }

    private final Map i(Bundle bundle) {
        HashMap hashMap = new HashMap();
        for (String str : bundle.keySet()) {
            a aVar = f2405f;
            Intrinsics.c(str);
            aVar.d(str);
            Object obj = bundle.get(str);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                G7.G g5 = G7.G.a;
                String format = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                throw new R1.j(format);
            }
            hashMap.put(str, obj.toString());
        }
        Z1.a.c(hashMap);
        C1454a.f(kotlin.jvm.internal.a.b(hashMap), this.f2410d);
        X1.a.c(kotlin.jvm.internal.a.b(hashMap), this.f2410d);
        return hashMap;
    }

    private final Object writeReplace() throws ObjectStreamException {
        String jSONObject = this.f2407a.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return new b(jSONObject, this.f2408b, this.f2409c, this.f2411e);
    }

    public final boolean c() {
        return this.f2408b;
    }

    public final JSONObject e() {
        return this.f2407a;
    }

    public final String f() {
        return this.f2410d;
    }

    public final boolean g() {
        if (this.f2411e == null) {
            return true;
        }
        return Intrinsics.a(b(), this.f2411e);
    }

    public final boolean h() {
        return this.f2408b;
    }

    public String toString() {
        G7.G g5 = G7.G.a;
        String format = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.f2407a.optString("_eventName"), Boolean.valueOf(this.f2408b), this.f2407a.toString()}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public C0336e(String str, String str2, Double d5, Bundle bundle, boolean z5, boolean z6, UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "contextName");
        Intrinsics.checkNotNullParameter(str2, "eventName");
        this.f2408b = z5;
        this.f2409c = z6;
        this.f2410d = str2;
        this.f2407a = d(str, str2, d5, bundle, uuid);
        this.f2411e = b();
    }

    private C0336e(String str, boolean z5, boolean z6, String str2) {
        JSONObject jSONObject = new JSONObject(str);
        this.f2407a = jSONObject;
        this.f2408b = z5;
        String optString = jSONObject.optString("_eventName");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        this.f2410d = optString;
        this.f2411e = str2;
        this.f2409c = z6;
    }
}
