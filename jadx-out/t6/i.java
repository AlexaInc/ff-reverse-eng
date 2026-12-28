package t6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class i {

    /* renamed from: c, reason: collision with root package name */
    private static final u6.c f30850c = new t6.i.l();

    /* renamed from: d, reason: collision with root package name */
    private static final u6.c f30851d = new t6.i.d();

    /* renamed from: e, reason: collision with root package name */
    private static final u6.c f30852e = new t6.i.c();

    /* renamed from: f, reason: collision with root package name */
    private static final u6.c f30853f = new t6.i.e();

    /* renamed from: g, reason: collision with root package name */
    private static final u6.c f30854g = new t6.i.g();

    /* renamed from: h, reason: collision with root package name */
    private static final u6.c f30855h;

    /* renamed from: i, reason: collision with root package name */
    private static final u6.c f30856i;

    /* renamed from: j, reason: collision with root package name */
    private static final u6.c f30857j;

    /* renamed from: k, reason: collision with root package name */
    private static final u6.c f30858k;

    /* renamed from: l, reason: collision with root package name */
    private static final u6.c f30859l;

    /* renamed from: a, reason: collision with root package name */
    private final android.net.Uri f30860a;

    /* renamed from: b, reason: collision with root package name */
    private final u6.C3327a f30861b;

    static class b extends t6.d {
        /* JADX INFO: Access modifiers changed from: private */
        public static com.linecorp.linesdk.LineFriendProfile d(org.json.JSONObject jSONObject) {
            com.linecorp.linesdk.LineProfile e9 = t6.i.l.e(jSONObject);
            return new com.linecorp.linesdk.LineFriendProfile(e9.m(), e9.k(), e9.i(), e9.l(), jSONObject.optString("displayNameOverridden", null));
        }
    }

    static class c extends t6.d {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public o6.C3048a b(org.json.JSONObject jSONObject) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            org.json.JSONArray jSONArray = jSONObject.getJSONArray("friends");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                arrayList.add(t6.i.b.d(jSONArray.getJSONObject(i9)));
            }
            return new o6.C3048a(arrayList, jSONObject.optString("pageToken", null));
        }
    }

    static class d extends t6.d {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public o6.e b(org.json.JSONObject jSONObject) {
            return new o6.e(jSONObject.getBoolean("friendFlag"));
        }
    }

    static class e extends t6.d {
        e() {
        }

        private static com.linecorp.linesdk.LineGroup d(org.json.JSONObject jSONObject) {
            java.lang.String optString = jSONObject.optString("pictureUrl", null);
            return new com.linecorp.linesdk.LineGroup(jSONObject.getString("groupId"), jSONObject.getString("groupName"), optString != null ? android.net.Uri.parse(optString) : null);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public o6.C3049b b(org.json.JSONObject jSONObject) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            org.json.JSONArray jSONArray = jSONObject.getJSONArray("groups");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                arrayList.add(d(jSONArray.getJSONObject(i9)));
            }
            return new o6.C3049b(arrayList, jSONObject.optString("pageToken", null));
        }
    }

    private static class f extends t6.d {
        private f() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public w6.EnumC3379b b(org.json.JSONObject jSONObject) {
            return w6.EnumC3379b.valueOf(jSONObject.getString("state").toUpperCase());
        }
    }

    static class g extends t6.d {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.util.List b(org.json.JSONObject jSONObject) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (jSONObject.has("results")) {
                org.json.JSONArray jSONArray = jSONObject.getJSONArray("results");
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    arrayList.add(o6.n.a(jSONArray.getJSONObject(i9)));
                }
            }
            return arrayList;
        }
    }

    private static class h extends t6.d {
        private h() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.lang.Boolean b(org.json.JSONObject jSONObject) {
            return java.lang.Boolean.valueOf(jSONObject.getBoolean("agreed"));
        }
    }

    /* renamed from: t6.i$i, reason: collision with other inner class name */
    private static class C0385i extends t6.d {
        private C0385i() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.openchat.OpenChatRoomInfo b(org.json.JSONObject jSONObject) {
            return new com.linecorp.linesdk.openchat.OpenChatRoomInfo(jSONObject.getString("openchatId"), jSONObject.getString("url"));
        }
    }

    private static class j extends t6.d {
        private j() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public w6.EnumC3382e b(org.json.JSONObject jSONObject) {
            return w6.EnumC3382e.valueOf(jSONObject.getString("type").toUpperCase());
        }
    }

    private static class k extends t6.d {
        private k() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public w6.EnumC3383f b(org.json.JSONObject jSONObject) {
            return w6.EnumC3383f.valueOf(jSONObject.getString("status").toUpperCase());
        }
    }

    static class l extends t6.d {
        l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.linecorp.linesdk.LineProfile e(org.json.JSONObject jSONObject) {
            java.lang.String optString = jSONObject.optString("pictureUrl", null);
            return new com.linecorp.linesdk.LineProfile(jSONObject.getString("userId"), jSONObject.getString("displayName"), optString == null ? null : android.net.Uri.parse(optString), jSONObject.optString("statusMessage", null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t6.d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineProfile b(org.json.JSONObject jSONObject) {
            return e(jSONObject);
        }
    }

    static {
        f30855h = new t6.i.h();
        f30856i = new t6.i.C0385i();
        f30857j = new t6.i.k();
        f30858k = new t6.i.f();
        f30859l = new t6.i.j();
    }

    public i(android.content.Context context, android.net.Uri uri) {
        this(uri, new u6.C3327a(context, "5.8.1"));
    }

    private static java.util.Map a(s6.C3223e c3223e) {
        return y6.AbstractC3487f.d("Authorization", "Bearer " + c3223e.a());
    }

    public o6.c b(s6.C3223e c3223e, w6.C3381d c3381d) {
        return this.f30861b.l(y6.AbstractC3487f.e(this.f30860a, "openchat/v1", "openchats"), a(c3223e), c3381d.a(), f30856i);
    }

    public o6.c c(s6.C3223e c3223e) {
        return this.f30861b.b(y6.AbstractC3487f.e(this.f30860a, "openchat/v1", "terms/agreement"), a(c3223e), java.util.Collections.EMPTY_MAP, f30855h);
    }

    public o6.c d(s6.C3223e c3223e) {
        return this.f30861b.b(y6.AbstractC3487f.e(this.f30860a, "v2", "profile"), a(c3223e), java.util.Collections.EMPTY_MAP, f30850c);
    }

    i(android.net.Uri uri, u6.C3327a c3327a) {
        this.f30860a = uri;
        this.f30861b = c3327a;
    }
}
