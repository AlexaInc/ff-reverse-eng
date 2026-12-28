package I6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: j, reason: collision with root package name */
    public static final I6.a.C0034a f1636j = new I6.a.C0034a(null);

    /* renamed from: k, reason: collision with root package name */
    private static final java.util.List f1637k = kotlin.collections.CollectionsKt.n("access_token", "expires_in", "user_id", "secret", "https_required", "created", "vk_access_token", "email", "phone", "phone_access_key");

    /* renamed from: a, reason: collision with root package name */
    private final com.vk.dto.common.id.UserId f1638a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f1639b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f1640c;

    /* renamed from: d, reason: collision with root package name */
    private final long f1641d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f1642e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f1643f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f1644g;

    /* renamed from: h, reason: collision with root package name */
    private final int f1645h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f1646i;

    /* renamed from: I6.a$a, reason: collision with other inner class name */
    public static final class C0034a {
        public /* synthetic */ C0034a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.util.List a() {
            return I6.a.f1637k;
        }

        public final void b(H6.w keyValueStorage) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keyValueStorage, "keyValueStorage");
            java.util.Iterator it = a().iterator();
            while (it.hasNext()) {
                keyValueStorage.remove((java.lang.String) it.next());
            }
        }

        public final I6.a c(H6.w keyValueStorage) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keyValueStorage, "keyValueStorage");
            java.util.HashMap hashMap = new java.util.HashMap(a().size());
            for (java.lang.String str : a()) {
                java.lang.String a9 = keyValueStorage.a(str);
                if (a9 != null) {
                    hashMap.put(str, a9);
                }
            }
            if (hashMap.containsKey("access_token") && hashMap.containsKey("user_id")) {
                return new I6.a(hashMap);
            }
            return null;
        }

        private C0034a() {
        }
    }

    public a(java.util.Map params) {
        long currentTimeMillis;
        int i9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        java.lang.String str = (java.lang.String) params.get("user_id");
        com.vk.dto.common.id.UserId b9 = str != null ? V6.a.b(java.lang.Long.parseLong(str)) : null;
        kotlin.jvm.internal.Intrinsics.c(b9);
        this.f1638a = b9;
        java.lang.Object obj = params.get("access_token");
        kotlin.jvm.internal.Intrinsics.c(obj);
        this.f1639b = (java.lang.String) obj;
        this.f1640c = (java.lang.String) params.get("secret");
        this.f1646i = kotlin.jvm.internal.Intrinsics.a("1", params.get("https_required"));
        if (params.containsKey("created")) {
            java.lang.Object obj2 = params.get("created");
            kotlin.jvm.internal.Intrinsics.c(obj2);
            currentTimeMillis = java.lang.Long.parseLong((java.lang.String) obj2);
        } else {
            currentTimeMillis = java.lang.System.currentTimeMillis();
        }
        this.f1641d = currentTimeMillis;
        if (params.containsKey("expires_in")) {
            java.lang.Object obj3 = params.get("expires_in");
            kotlin.jvm.internal.Intrinsics.c(obj3);
            i9 = java.lang.Integer.parseInt((java.lang.String) obj3);
        } else {
            i9 = -1;
        }
        this.f1645h = i9;
        this.f1642e = params.containsKey("email") ? (java.lang.String) params.get("email") : null;
        this.f1643f = params.containsKey("phone") ? (java.lang.String) params.get("phone") : null;
        this.f1644g = params.containsKey("phone_access_key") ? (java.lang.String) params.get("phone_access_key") : null;
    }

    private final java.util.Map i() {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put("access_token", this.f1639b);
        hashMap.put("secret", this.f1640c);
        hashMap.put("https_required", this.f1646i ? "1" : "0");
        hashMap.put("created", java.lang.String.valueOf(this.f1641d));
        hashMap.put("expires_in", java.lang.String.valueOf(this.f1645h));
        hashMap.put("user_id", this.f1638a.toString());
        hashMap.put("email", this.f1642e);
        hashMap.put("phone", this.f1643f);
        hashMap.put("phone_access_key", this.f1644g);
        return hashMap;
    }

    public final java.lang.String b() {
        return this.f1639b;
    }

    public final long c() {
        return this.f1641d;
    }

    public final int d() {
        return this.f1645h;
    }

    public final java.lang.String e() {
        return this.f1640c;
    }

    public final com.vk.dto.common.id.UserId f() {
        return this.f1638a;
    }

    public final boolean g() {
        int i9 = this.f1645h;
        return i9 <= 0 || this.f1641d + ((long) (i9 * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF)) > java.lang.System.currentTimeMillis();
    }

    public final void h(H6.w storage) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(storage, "storage");
        for (java.util.Map.Entry entry : i().entrySet()) {
            storage.c((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(com.vk.dto.common.id.UserId userId, java.lang.String accessToken, java.lang.String str, int i9, long j9) {
        this(kotlin.collections.F.l(s7.AbstractC3248u.a("user_id", userId.toString()), s7.AbstractC3248u.a("access_token", accessToken), s7.AbstractC3248u.a("secret", str), s7.AbstractC3248u.a("expires_in", java.lang.String.valueOf(i9)), s7.AbstractC3248u.a("created", java.lang.String.valueOf(j9)), s7.AbstractC3248u.a("https_required", "1")));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
    }
}
