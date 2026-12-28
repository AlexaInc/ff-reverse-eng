package W1;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: j, reason: collision with root package name */
    public static final b f3225j = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f3226a;

    /* renamed from: b, reason: collision with root package name */
    private final c f3227b;

    /* renamed from: c, reason: collision with root package name */
    private final EnumC0069a f3228c;

    /* renamed from: d, reason: collision with root package name */
    private final String f3229d;

    /* renamed from: e, reason: collision with root package name */
    private final List f3230e;

    /* renamed from: f, reason: collision with root package name */
    private final List f3231f;

    /* renamed from: g, reason: collision with root package name */
    private final String f3232g;

    /* renamed from: h, reason: collision with root package name */
    private final String f3233h;

    /* renamed from: i, reason: collision with root package name */
    private final String f3234i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: W1.a$a, reason: collision with other inner class name */
    public static final class EnumC0069a {

        /* renamed from: a, reason: collision with root package name */
        public static final EnumC0069a f3235a = new EnumC0069a("CLICK", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final EnumC0069a f3236b = new EnumC0069a("SELECTED", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final EnumC0069a f3237c = new EnumC0069a("TEXT_CHANGED", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumC0069a[] f3238d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.a f3239e;

        static {
            EnumC0069a[] a5 = a();
            f3238d = a5;
            f3239e = y7.b.a(a5);
        }

        private EnumC0069a(String str, int i5) {
        }

        private static final /* synthetic */ EnumC0069a[] a() {
            return new EnumC0069a[]{f3235a, f3236b, f3237c};
        }

        public static EnumC0069a valueOf(String str) {
            return (EnumC0069a) Enum.valueOf(EnumC0069a.class, str);
        }

        public static EnumC0069a[] values() {
            return (EnumC0069a[]) f3238d.clone();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "mapping");
            String string = jSONObject.getString("event_name");
            String string2 = jSONObject.getString("method");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
            String upperCase = string2.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            c valueOf = c.valueOf(upperCase);
            String string3 = jSONObject.getString("event_type");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
            String upperCase2 = string3.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            EnumC0069a valueOf2 = EnumC0069a.valueOf(upperCase2);
            String string4 = jSONObject.getString("app_version");
            JSONArray jSONArray = jSONObject.getJSONArray("path");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                Intrinsics.c(jSONObject2);
                arrayList.add(new W1.c(jSONObject2));
            }
            String optString = jSONObject.optString("path_type", "absolute");
            JSONArray optJSONArray = jSONObject.optJSONArray("parameters");
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray != null) {
                int length2 = optJSONArray.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    JSONObject jSONObject3 = optJSONArray.getJSONObject(i6);
                    Intrinsics.c(jSONObject3);
                    arrayList2.add(new W1.b(jSONObject3));
                }
            }
            String optString2 = jSONObject.optString("component_id");
            String optString3 = jSONObject.optString("activity_name");
            Intrinsics.c(string);
            Intrinsics.c(string4);
            Intrinsics.c(optString2);
            Intrinsics.c(optString);
            Intrinsics.c(optString3);
            return new a(string, valueOf, valueOf2, string4, arrayList, arrayList2, optString2, optString, optString3);
        }

        public final List b(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                try {
                    int length = jSONArray.length();
                    for (int i5 = 0; i5 < length; i5++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i5);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                        arrayList.add(a(jSONObject));
                    }
                } catch (IllegalArgumentException | JSONException unused) {
                }
            }
            return arrayList;
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3240a = new c("MANUAL", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final c f3241b = new c("INFERENCE", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ c[] f3242c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.a f3243d;

        static {
            c[] a5 = a();
            f3242c = a5;
            f3243d = y7.b.a(a5);
        }

        private c(String str, int i5) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f3240a, f3241b};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f3242c.clone();
        }
    }

    public a(String str, c cVar, EnumC0069a enumC0069a, String str2, List list, List list2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        Intrinsics.checkNotNullParameter(cVar, "method");
        Intrinsics.checkNotNullParameter(enumC0069a, "type");
        Intrinsics.checkNotNullParameter(str2, "appVersion");
        Intrinsics.checkNotNullParameter(list, "path");
        Intrinsics.checkNotNullParameter(list2, "parameters");
        Intrinsics.checkNotNullParameter(str3, "componentId");
        Intrinsics.checkNotNullParameter(str4, "pathType");
        Intrinsics.checkNotNullParameter(str5, "activityName");
        this.f3226a = str;
        this.f3227b = cVar;
        this.f3228c = enumC0069a;
        this.f3229d = str2;
        this.f3230e = list;
        this.f3231f = list2;
        this.f3232g = str3;
        this.f3233h = str4;
        this.f3234i = str5;
    }

    public final String a() {
        return this.f3234i;
    }

    public final String b() {
        return this.f3226a;
    }

    public final List c() {
        List unmodifiableList = DesugarCollections.unmodifiableList(this.f3231f);
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }

    public final List d() {
        List unmodifiableList = DesugarCollections.unmodifiableList(this.f3230e);
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }
}
