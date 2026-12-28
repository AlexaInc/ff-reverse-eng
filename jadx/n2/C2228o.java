package n2;

import com.appff.haptic.base.Utils;
import com.facebook.FacebookRequestError;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: n2.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2228o {

    /* renamed from: g, reason: collision with root package name */
    public static final a f22561g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private static C2228o f22562h;

    /* renamed from: a, reason: collision with root package name */
    private final Map f22563a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f22564b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f22565c;

    /* renamed from: d, reason: collision with root package name */
    private final String f22566d;

    /* renamed from: e, reason: collision with root package name */
    private final String f22567e;

    /* renamed from: f, reason: collision with root package name */
    private final String f22568f;

    /* renamed from: n2.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C2228o c() {
            return new C2228o(null, kotlin.collections.F.k(new Pair[]{s7.u.a(2, (Object) null), s7.u.a(4, (Object) null), s7.u.a(9, (Object) null), s7.u.a(17, (Object) null), s7.u.a(341, (Object) null)}), kotlin.collections.F.k(new Pair[]{s7.u.a(102, (Object) null), s7.u.a(190, (Object) null), s7.u.a(412, (Object) null)}), null, null, null);
        }

        private final Map d(JSONObject jSONObject) {
            int optInt;
            HashSet hashSet;
            JSONArray optJSONArray = jSONObject.optJSONArray("items");
            if (optJSONArray == null || optJSONArray.length() == 0) {
                return null;
            }
            HashMap hashMap = new HashMap();
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
                if (optJSONObject != null && (optInt = optJSONObject.optInt("code")) != 0) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                    if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = optJSONArray2.length();
                        for (int i6 = 0; i6 < length2; i6++) {
                            int optInt2 = optJSONArray2.optInt(i6);
                            if (optInt2 != 0) {
                                hashSet.add(Integer.valueOf(optInt2));
                            }
                        }
                    }
                    hashMap.put(Integer.valueOf(optInt), hashSet);
                }
            }
            return hashMap;
        }

        public final C2228o a(JSONArray jSONArray) {
            String optString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            Map map = null;
            Map map2 = null;
            Map map3 = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i5);
                if (optJSONObject != null && (optString = optJSONObject.optString("name")) != null) {
                    if (StringsKt.y(optString, "other", true)) {
                        str = optJSONObject.optString("recovery_message", null);
                        map = d(optJSONObject);
                    } else if (StringsKt.y(optString, Utils.EVENT_TYPE_HE_TRANSIENT_NAME, true)) {
                        str2 = optJSONObject.optString("recovery_message", null);
                        map2 = d(optJSONObject);
                    } else if (StringsKt.y(optString, "login_recoverable", true)) {
                        str3 = optJSONObject.optString("recovery_message", null);
                        map3 = d(optJSONObject);
                    }
                }
            }
            return new C2228o(map, map2, map3, str, str2, str3);
        }

        public final synchronized C2228o b() {
            C2228o c2228o;
            try {
                if (C2228o.f22562h == null) {
                    C2228o.f22562h = c();
                }
                c2228o = C2228o.f22562h;
                Intrinsics.d(c2228o, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            } catch (Throwable th) {
                throw th;
            }
            return c2228o;
        }

        private a() {
        }
    }

    /* renamed from: n2.o$b */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22569a;

        static {
            int[] iArr = new int[FacebookRequestError.a.values().length];
            try {
                iArr[FacebookRequestError.a.f11039b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacebookRequestError.a.f11038a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FacebookRequestError.a.f11040c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22569a = iArr;
        }
    }

    public C2228o(Map map, Map map2, Map map3, String str, String str2, String str3) {
        this.f22563a = map;
        this.f22564b = map2;
        this.f22565c = map3;
        this.f22566d = str;
        this.f22567e = str2;
        this.f22568f = str3;
    }

    public final FacebookRequestError.a c(int i5, int i6, boolean z5) {
        Set set;
        Set set2;
        Set set3;
        if (z5) {
            return FacebookRequestError.a.f11040c;
        }
        Map map = this.f22563a;
        if (map != null && map.containsKey(Integer.valueOf(i5)) && ((set3 = (Set) this.f22563a.get(Integer.valueOf(i5))) == null || set3.contains(Integer.valueOf(i6)))) {
            return FacebookRequestError.a.f11039b;
        }
        Map map2 = this.f22565c;
        if (map2 != null && map2.containsKey(Integer.valueOf(i5)) && ((set2 = (Set) this.f22565c.get(Integer.valueOf(i5))) == null || set2.contains(Integer.valueOf(i6)))) {
            return FacebookRequestError.a.f11038a;
        }
        Map map3 = this.f22564b;
        return (map3 != null && map3.containsKey(Integer.valueOf(i5)) && ((set = (Set) this.f22564b.get(Integer.valueOf(i5))) == null || set.contains(Integer.valueOf(i6)))) ? FacebookRequestError.a.f11040c : FacebookRequestError.a.f11039b;
    }

    public final String d(FacebookRequestError.a aVar) {
        int i5 = aVar == null ? -1 : b.f22569a[aVar.ordinal()];
        if (i5 == 1) {
            return this.f22566d;
        }
        if (i5 == 2) {
            return this.f22568f;
        }
        if (i5 != 3) {
            return null;
        }
        return this.f22567e;
    }
}
