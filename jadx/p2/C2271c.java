package p2;

import android.os.Build;
import com.FF.voiceengine.FFVoiceConst;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: p2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2271c {

    /* renamed from: h, reason: collision with root package name */
    public static final b f22801h = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private String f22802a;

    /* renamed from: b, reason: collision with root package name */
    private EnumC0247c f22803b;

    /* renamed from: c, reason: collision with root package name */
    private JSONArray f22804c;

    /* renamed from: d, reason: collision with root package name */
    private String f22805d;

    /* renamed from: e, reason: collision with root package name */
    private String f22806e;

    /* renamed from: f, reason: collision with root package name */
    private String f22807f;

    /* renamed from: g, reason: collision with root package name */
    private Long f22808g;

    /* renamed from: p2.c$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f22809a = new a();

        private a() {
        }

        public static final C2271c a(String str, String str2) {
            return new C2271c(str, str2, (DefaultConstructorMarker) null);
        }

        public static final C2271c b(Throwable th, EnumC0247c enumC0247c) {
            Intrinsics.checkNotNullParameter(enumC0247c, "t");
            return new C2271c(th, enumC0247c, (DefaultConstructorMarker) null);
        }

        public static final C2271c c(JSONArray jSONArray) {
            Intrinsics.checkNotNullParameter(jSONArray, "features");
            return new C2271c(jSONArray, (DefaultConstructorMarker) null);
        }

        public static final C2271c d(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new C2271c(file, (DefaultConstructorMarker) null);
        }
    }

    /* renamed from: p2.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EnumC0247c b(String str) {
            return StringsKt.J(str, "crash_log_", false, 2, (Object) null) ? EnumC0247c.f22813d : StringsKt.J(str, "shield_log_", false, 2, (Object) null) ? EnumC0247c.f22814e : StringsKt.J(str, "thread_check_log_", false, 2, (Object) null) ? EnumC0247c.f22815f : StringsKt.J(str, "analysis_log_", false, 2, (Object) null) ? EnumC0247c.f22811b : StringsKt.J(str, "anr_log_", false, 2, (Object) null) ? EnumC0247c.f22812c : EnumC0247c.f22810a;
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: p2.c$c, reason: collision with other inner class name */
    public static final class EnumC0247c {

        /* renamed from: a, reason: collision with root package name */
        public static final EnumC0247c f22810a = new EnumC0247c("Unknown", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final EnumC0247c f22811b = new EnumC0247c("Analysis", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final EnumC0247c f22812c = new EnumC0247c("AnrReport", 2);

        /* renamed from: d, reason: collision with root package name */
        public static final EnumC0247c f22813d = new EnumC0247c("CrashReport", 3);

        /* renamed from: e, reason: collision with root package name */
        public static final EnumC0247c f22814e = new EnumC0247c("CrashShield", 4);

        /* renamed from: f, reason: collision with root package name */
        public static final EnumC0247c f22815f = new EnumC0247c("ThreadCheck", 5);

        /* renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ EnumC0247c[] f22816g;

        /* renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ y7.a f22817h;

        /* renamed from: p2.c$c$a */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22818a;

            static {
                int[] iArr = new int[EnumC0247c.values().length];
                try {
                    iArr[EnumC0247c.f22811b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0247c.f22812c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC0247c.f22813d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC0247c.f22814e.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC0247c.f22815f.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f22818a = iArr;
            }
        }

        static {
            EnumC0247c[] a5 = a();
            f22816g = a5;
            f22817h = y7.b.a(a5);
        }

        private EnumC0247c(String str, int i5) {
        }

        private static final /* synthetic */ EnumC0247c[] a() {
            return new EnumC0247c[]{f22810a, f22811b, f22812c, f22813d, f22814e, f22815f};
        }

        public static EnumC0247c valueOf(String str) {
            return (EnumC0247c) Enum.valueOf(EnumC0247c.class, str);
        }

        public static EnumC0247c[] values() {
            return (EnumC0247c[]) f22816g.clone();
        }

        public final String b() {
            int i5 = a.f22818a[ordinal()];
            return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "Unknown" : "thread_check_log_" : "shield_log_" : "crash_log_" : "anr_log_" : "analysis_log_";
        }

        @Override // java.lang.Enum
        public String toString() {
            int i5 = a.f22818a[ordinal()];
            return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport" : "AnrReport" : "Analysis";
        }
    }

    /* renamed from: p2.c$d */
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22819a;

        static {
            int[] iArr = new int[EnumC0247c.values().length];
            try {
                iArr[EnumC0247c.f22811b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0247c.f22812c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0247c.f22813d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0247c.f22814e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0247c.f22815f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f22819a = iArr;
        }
    }

    public /* synthetic */ C2271c(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    private final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = this.f22804c;
            if (jSONArray != null) {
                jSONObject.put("feature_names", jSONArray);
            }
            Long l5 = this.f22808g;
            if (l5 != null) {
                jSONObject.put("timestamp", l5);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            String str = this.f22805d;
            if (str != null) {
                jSONObject.put("app_version", str);
            }
            Long l5 = this.f22808g;
            if (l5 != null) {
                jSONObject.put("timestamp", l5);
            }
            String str2 = this.f22806e;
            if (str2 != null) {
                jSONObject.put("reason", str2);
            }
            String str3 = this.f22807f;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            EnumC0247c enumC0247c = this.f22803b;
            if (enumC0247c != null) {
                jSONObject.put("type", enumC0247c);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject e() {
        EnumC0247c enumC0247c = this.f22803b;
        int i5 = enumC0247c == null ? -1 : d.f22819a[enumC0247c.ordinal()];
        if (i5 == 1) {
            return c();
        }
        if (i5 == 2 || i5 == 3 || i5 == 4 || i5 == 5) {
            return d();
        }
        return null;
    }

    public final void a() {
        C2279k.d(this.f22802a);
    }

    public final int b(C2271c c2271c) {
        Intrinsics.checkNotNullParameter(c2271c, "data");
        Long l5 = this.f22808g;
        if (l5 == null) {
            return -1;
        }
        long longValue = l5.longValue();
        Long l6 = c2271c.f22808g;
        if (l6 != null) {
            return Intrinsics.g(l6.longValue(), longValue);
        }
        return 1;
    }

    public final boolean f() {
        EnumC0247c enumC0247c = this.f22803b;
        int i5 = enumC0247c == null ? -1 : d.f22819a[enumC0247c.ordinal()];
        return i5 != 1 ? i5 != 2 ? ((i5 != 3 && i5 != 4 && i5 != 5) || this.f22807f == null || this.f22808g == null) ? false : true : (this.f22807f == null || this.f22806e == null || this.f22808g == null) ? false : true : (this.f22804c == null || this.f22808g == null) ? false : true;
    }

    public final void g() {
        if (f()) {
            C2279k.t(this.f22802a, toString());
        }
    }

    public String toString() {
        JSONObject e5 = e();
        if (e5 == null) {
            String jSONObject = new JSONObject().toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            return jSONObject;
        }
        String jSONObject2 = e5.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }

    public /* synthetic */ C2271c(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public /* synthetic */ C2271c(Throwable th, EnumC0247c enumC0247c, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, enumC0247c);
    }

    public /* synthetic */ C2271c(JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONArray);
    }

    private C2271c(JSONArray jSONArray) {
        this.f22803b = EnumC0247c.f22811b;
        this.f22808g = Long.valueOf(System.currentTimeMillis() / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        this.f22804c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("analysis_log_");
        stringBuffer.append(String.valueOf(this.f22808g));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        this.f22802a = stringBuffer2;
    }

    private C2271c(Throwable th, EnumC0247c enumC0247c) {
        this.f22803b = enumC0247c;
        this.f22805d = W.v();
        this.f22806e = C2279k.e(th);
        this.f22807f = C2279k.h(th);
        this.f22808g = Long.valueOf(System.currentTimeMillis() / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(enumC0247c.b());
        stringBuffer.append(String.valueOf(this.f22808g));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        this.f22802a = stringBuffer2;
    }

    private C2271c(String str, String str2) {
        this.f22803b = EnumC0247c.f22812c;
        this.f22805d = W.v();
        this.f22806e = str;
        this.f22807f = str2;
        this.f22808g = Long.valueOf(System.currentTimeMillis() / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("anr_log_");
        stringBuffer.append(String.valueOf(this.f22808g));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        this.f22802a = stringBuffer2;
    }

    private C2271c(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.f22802a = name;
        this.f22803b = f22801h.b(name);
        JSONObject r5 = C2279k.r(this.f22802a, true);
        if (r5 != null) {
            this.f22808g = Long.valueOf(r5.optLong("timestamp", 0L));
            this.f22805d = r5.optString("app_version", null);
            this.f22806e = r5.optString("reason", null);
            this.f22807f = r5.optString("callstack", null);
            this.f22804c = r5.optJSONArray("feature_names");
        }
    }
}
