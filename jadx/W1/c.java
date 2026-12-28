package W1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: i, reason: collision with root package name */
    public static final a f3249i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f3250a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3251b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3252c;

    /* renamed from: d, reason: collision with root package name */
    private final String f3253d;

    /* renamed from: e, reason: collision with root package name */
    private final String f3254e;

    /* renamed from: f, reason: collision with root package name */
    private final String f3255f;

    /* renamed from: g, reason: collision with root package name */
    private final String f3256g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3257h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        public static final b f3258b = new b("ID", 0, 1);

        /* renamed from: c, reason: collision with root package name */
        public static final b f3259c = new b("TEXT", 1, 2);

        /* renamed from: d, reason: collision with root package name */
        public static final b f3260d = new b("TAG", 2, 4);

        /* renamed from: e, reason: collision with root package name */
        public static final b f3261e = new b("DESCRIPTION", 3, 8);

        /* renamed from: f, reason: collision with root package name */
        public static final b f3262f = new b("HINT", 4, 16);

        /* renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ b[] f3263g;

        /* renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ y7.a f3264h;

        /* renamed from: a, reason: collision with root package name */
        private final int f3265a;

        static {
            b[] a5 = a();
            f3263g = a5;
            f3264h = y7.b.a(a5);
        }

        private b(String str, int i5, int i6) {
            this.f3265a = i6;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f3258b, f3259c, f3260d, f3261e, f3262f};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f3263g.clone();
        }

        public final int b() {
            return this.f3265a;
        }
    }

    public c(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "component");
        String string = jSONObject.getString("class_name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f3250a = string;
        this.f3251b = jSONObject.optInt("index", -1);
        this.f3252c = jSONObject.optInt("id");
        String optString = jSONObject.optString("text");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        this.f3253d = optString;
        String optString2 = jSONObject.optString("tag");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        this.f3254e = optString2;
        String optString3 = jSONObject.optString("description");
        Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        this.f3255f = optString3;
        String optString4 = jSONObject.optString("hint");
        Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
        this.f3256g = optString4;
        this.f3257h = jSONObject.optInt("match_bitmask");
    }

    public final String a() {
        return this.f3250a;
    }

    public final String b() {
        return this.f3255f;
    }

    public final String c() {
        return this.f3256g;
    }

    public final int d() {
        return this.f3252c;
    }

    public final int e() {
        return this.f3251b;
    }

    public final int f() {
        return this.f3257h;
    }

    public final String g() {
        return this.f3254e;
    }

    public final String h() {
        return this.f3253d;
    }
}
