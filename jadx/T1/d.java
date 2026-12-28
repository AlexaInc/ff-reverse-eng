package T1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final a f2499d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final Set f2500e = new CopyOnWriteArraySet();

    /* renamed from: a, reason: collision with root package name */
    private final String f2501a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2502b;

    /* renamed from: c, reason: collision with root package name */
    private final List f2503c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(JSONObject jSONObject) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("k");
                    String optString2 = optJSONObject.optString("v");
                    Intrinsics.c(optString);
                    if (optString.length() != 0) {
                        Set set = d.f2500e;
                        Intrinsics.c(next);
                        List split$default = StringsKt.split$default(optString, new String[]{","}, false, 0, 6, (Object) null);
                        Intrinsics.c(optString2);
                        set.add(new d(next, split$default, optString2, null));
                    }
                }
            }
        }

        public final Set b() {
            HashSet hashSet = new HashSet();
            Iterator it = d.f2500e.iterator();
            while (it.hasNext()) {
                hashSet.add(((d) it.next()).c());
            }
            return hashSet;
        }

        public final Set c() {
            return new HashSet(d.f2500e);
        }

        public final void d(String str) {
            Intrinsics.checkNotNullParameter(str, "rulesFromServer");
            try {
                d.f2500e.clear();
                a(new JSONObject(str));
            } catch (JSONException unused) {
            }
        }

        private a() {
        }
    }

    public /* synthetic */ d(String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    public final List b() {
        return new ArrayList(this.f2503c);
    }

    public final String c() {
        return this.f2501a;
    }

    public final String d() {
        return this.f2502b;
    }

    private d(String str, List list, String str2) {
        this.f2501a = str;
        this.f2502b = str2;
        this.f2503c = list;
    }
}
