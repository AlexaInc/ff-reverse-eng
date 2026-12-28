package n2;

/* renamed from: n2.M, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2986M {

    /* renamed from: a, reason: collision with root package name */
    public static final n2.C2986M f29443a = new n2.C2986M();

    /* renamed from: b, reason: collision with root package name */
    private static final j$.util.concurrent.ConcurrentHashMap f29444b = new j$.util.concurrent.ConcurrentHashMap();

    private C2986M() {
    }

    public static final org.json.JSONObject a(java.lang.String accessToken) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return (org.json.JSONObject) f29444b.get(accessToken);
    }

    public static final void b(java.lang.String key, org.json.JSONObject value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        f29444b.put(key, value);
    }
}
