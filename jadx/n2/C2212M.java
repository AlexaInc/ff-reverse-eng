package n2;

import j$.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: n2.M, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2212M {

    /* renamed from: a, reason: collision with root package name */
    public static final C2212M f22435a = new C2212M();

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f22436b = new ConcurrentHashMap();

    private C2212M() {
    }

    public static final JSONObject a(String str) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        return (JSONObject) f22436b.get(str);
    }

    public static final void b(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jSONObject, "value");
        f22436b.put(str, jSONObject);
    }
}
