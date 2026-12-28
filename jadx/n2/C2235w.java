package n2;

import android.net.Uri;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: n2.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2235w {

    /* renamed from: v, reason: collision with root package name */
    public static final a f22630v = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f22631a;

    /* renamed from: b, reason: collision with root package name */
    private final String f22632b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f22633c;

    /* renamed from: d, reason: collision with root package name */
    private final int f22634d;

    /* renamed from: e, reason: collision with root package name */
    private final EnumSet f22635e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f22636f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f22637g;

    /* renamed from: h, reason: collision with root package name */
    private final C2228o f22638h;

    /* renamed from: i, reason: collision with root package name */
    private final String f22639i;

    /* renamed from: j, reason: collision with root package name */
    private final String f22640j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f22641k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f22642l;

    /* renamed from: m, reason: collision with root package name */
    private final JSONArray f22643m;

    /* renamed from: n, reason: collision with root package name */
    private final String f22644n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f22645o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f22646p;

    /* renamed from: q, reason: collision with root package name */
    private final String f22647q;

    /* renamed from: r, reason: collision with root package name */
    private final String f22648r;

    /* renamed from: s, reason: collision with root package name */
    private final String f22649s;

    /* renamed from: t, reason: collision with root package name */
    private final JSONArray f22650t;

    /* renamed from: u, reason: collision with root package name */
    private final JSONArray f22651u;

    /* renamed from: n2.w$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(String str, String str2, String str3) {
            Map c5;
            Intrinsics.checkNotNullParameter(str, "applicationId");
            Intrinsics.checkNotNullParameter(str2, "actionName");
            Intrinsics.checkNotNullParameter(str3, "featureName");
            if (str2.length() == 0 || str3.length() == 0) {
                return null;
            }
            C2235w f5 = C2200A.f(str);
            Map map = (f5 == null || (c5 = f5.c()) == null) ? null : (Map) c5.get(str2);
            if (map != null) {
                return (b) map.get(str3);
            }
            return null;
        }

        private a() {
        }
    }

    /* renamed from: n2.w$b */
    public static final class b {

        /* renamed from: e, reason: collision with root package name */
        public static final a f22652e = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final String f22653a;

        /* renamed from: b, reason: collision with root package name */
        private final String f22654b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f22655c;

        /* renamed from: d, reason: collision with root package name */
        private final int[] f22656d;

        /* renamed from: n2.w$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final int[] b(JSONArray jSONArray) {
                if (jSONArray == null) {
                    return null;
                }
                int length = jSONArray.length();
                int[] iArr = new int[length];
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = -1;
                    int optInt = jSONArray.optInt(i5, -1);
                    if (optInt == -1) {
                        String optString = jSONArray.optString(i5);
                        if (!W.d0(optString)) {
                            try {
                                Intrinsics.c(optString);
                                i6 = Integer.parseInt(optString);
                            } catch (NumberFormatException e5) {
                                W.j0("FacebookSDK", e5);
                            }
                            optInt = i6;
                        }
                    }
                    iArr[i5] = optInt;
                }
                return iArr;
            }

            public final b a(JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(jSONObject, "dialogConfigJSON");
                String optString = jSONObject.optString("name");
                if (W.d0(optString)) {
                    return null;
                }
                Intrinsics.c(optString);
                List split$default = StringsKt.split$default(optString, new String[]{"|"}, false, 0, 6, (Object) null);
                if (split$default.size() != 2) {
                    return null;
                }
                String str = (String) CollectionsKt.O(split$default);
                String str2 = (String) CollectionsKt.X(split$default);
                if (W.d0(str) || W.d0(str2)) {
                    return null;
                }
                String optString2 = jSONObject.optString("url");
                return new b(str, str2, W.d0(optString2) ? null : Uri.parse(optString2), b(jSONObject.optJSONArray("versions")), null);
            }

            private a() {
            }
        }

        public /* synthetic */ b(String str, String str2, Uri uri, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, uri, iArr);
        }

        public final String a() {
            return this.f22653a;
        }

        public final String b() {
            return this.f22654b;
        }

        public final int[] c() {
            return this.f22656d;
        }

        private b(String str, String str2, Uri uri, int[] iArr) {
            this.f22653a = str;
            this.f22654b = str2;
            this.f22655c = uri;
            this.f22656d = iArr;
        }
    }

    public C2235w(boolean z5, String str, boolean z6, int i5, EnumSet enumSet, Map map, boolean z7, C2228o c2228o, String str2, String str3, boolean z8, boolean z9, JSONArray jSONArray, String str4, boolean z10, boolean z11, String str5, String str6, String str7, JSONArray jSONArray2, JSONArray jSONArray3) {
        Intrinsics.checkNotNullParameter(str, "nuxContent");
        Intrinsics.checkNotNullParameter(enumSet, "smartLoginOptions");
        Intrinsics.checkNotNullParameter(map, "dialogConfigurations");
        Intrinsics.checkNotNullParameter(c2228o, "errorClassification");
        Intrinsics.checkNotNullParameter(str2, "smartLoginBookmarkIconURL");
        Intrinsics.checkNotNullParameter(str3, "smartLoginMenuIconURL");
        Intrinsics.checkNotNullParameter(str4, "sdkUpdateMessage");
        this.f22631a = z5;
        this.f22632b = str;
        this.f22633c = z6;
        this.f22634d = i5;
        this.f22635e = enumSet;
        this.f22636f = map;
        this.f22637g = z7;
        this.f22638h = c2228o;
        this.f22639i = str2;
        this.f22640j = str3;
        this.f22641k = z8;
        this.f22642l = z9;
        this.f22643m = jSONArray;
        this.f22644n = str4;
        this.f22645o = z10;
        this.f22646p = z11;
        this.f22647q = str5;
        this.f22648r = str6;
        this.f22649s = str7;
        this.f22650t = jSONArray2;
        this.f22651u = jSONArray3;
    }

    public final boolean a() {
        return this.f22637g;
    }

    public final boolean b() {
        return this.f22642l;
    }

    public final Map c() {
        return this.f22636f;
    }

    public final C2228o d() {
        return this.f22638h;
    }

    public final JSONArray e() {
        return this.f22643m;
    }

    public final boolean f() {
        return this.f22641k;
    }

    public final JSONArray g() {
        return this.f22651u;
    }

    public final JSONArray h() {
        return this.f22650t;
    }

    public final String i() {
        return this.f22647q;
    }

    public final String j() {
        return this.f22649s;
    }

    public final String k() {
        return this.f22644n;
    }

    public final int l() {
        return this.f22634d;
    }

    public final EnumSet m() {
        return this.f22635e;
    }

    public final String n() {
        return this.f22648r;
    }

    public final boolean o() {
        return this.f22631a;
    }
}
