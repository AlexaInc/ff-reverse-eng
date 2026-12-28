package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RemoteMessage extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.firebase.messaging.RemoteMessage> CREATOR = new com.google.firebase.messaging.W();

    /* renamed from: a, reason: collision with root package name */
    android.os.Bundle f22309a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.Map f22310b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.firebase.messaging.RemoteMessage.b f22311c;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f22312a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f22313b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String[] f22314c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f22315d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f22316e;

        /* renamed from: f, reason: collision with root package name */
        private final java.lang.String[] f22317f;

        /* renamed from: g, reason: collision with root package name */
        private final java.lang.String f22318g;

        /* renamed from: h, reason: collision with root package name */
        private final java.lang.String f22319h;

        /* renamed from: i, reason: collision with root package name */
        private final java.lang.String f22320i;

        /* renamed from: j, reason: collision with root package name */
        private final java.lang.String f22321j;

        /* renamed from: k, reason: collision with root package name */
        private final java.lang.String f22322k;

        /* renamed from: l, reason: collision with root package name */
        private final java.lang.String f22323l;

        /* renamed from: m, reason: collision with root package name */
        private final java.lang.String f22324m;

        /* renamed from: n, reason: collision with root package name */
        private final android.net.Uri f22325n;

        /* renamed from: o, reason: collision with root package name */
        private final java.lang.String f22326o;

        /* renamed from: p, reason: collision with root package name */
        private final java.lang.Integer f22327p;

        /* renamed from: q, reason: collision with root package name */
        private final java.lang.Integer f22328q;

        /* renamed from: r, reason: collision with root package name */
        private final java.lang.Integer f22329r;

        /* renamed from: s, reason: collision with root package name */
        private final int[] f22330s;

        /* renamed from: t, reason: collision with root package name */
        private final java.lang.Long f22331t;

        /* renamed from: u, reason: collision with root package name */
        private final boolean f22332u;

        /* renamed from: v, reason: collision with root package name */
        private final boolean f22333v;

        /* renamed from: w, reason: collision with root package name */
        private final boolean f22334w;

        /* renamed from: x, reason: collision with root package name */
        private final boolean f22335x;

        /* renamed from: y, reason: collision with root package name */
        private final boolean f22336y;

        /* renamed from: z, reason: collision with root package name */
        private final long[] f22337z;

        private static java.lang.String[] i(com.google.firebase.messaging.N n9, java.lang.String str) {
            java.lang.Object[] g9 = n9.g(str);
            if (g9 == null) {
                return null;
            }
            java.lang.String[] strArr = new java.lang.String[g9.length];
            for (int i9 = 0; i9 < g9.length; i9++) {
                strArr[i9] = java.lang.String.valueOf(g9[i9]);
            }
            return strArr;
        }

        public java.lang.String a() {
            return this.f22315d;
        }

        public java.lang.String[] b() {
            return this.f22317f;
        }

        public java.lang.String c() {
            return this.f22316e;
        }

        public java.lang.String d() {
            return this.f22324m;
        }

        public java.lang.String e() {
            return this.f22323l;
        }

        public java.lang.String f() {
            return this.f22322k;
        }

        public java.lang.String g() {
            return this.f22318g;
        }

        public android.net.Uri h() {
            return this.f22325n;
        }

        public java.lang.String j() {
            return this.f22320i;
        }

        public java.lang.String k() {
            return this.f22321j;
        }

        public java.lang.String l() {
            return this.f22312a;
        }

        public java.lang.String[] m() {
            return this.f22314c;
        }

        public java.lang.String n() {
            return this.f22313b;
        }

        private b(com.google.firebase.messaging.N n9) {
            this.f22312a = n9.p("gcm.n.title");
            this.f22313b = n9.h("gcm.n.title");
            this.f22314c = i(n9, "gcm.n.title");
            this.f22315d = n9.p("gcm.n.body");
            this.f22316e = n9.h("gcm.n.body");
            this.f22317f = i(n9, "gcm.n.body");
            this.f22318g = n9.p("gcm.n.icon");
            this.f22320i = n9.o();
            this.f22321j = n9.p("gcm.n.tag");
            this.f22322k = n9.p("gcm.n.color");
            this.f22323l = n9.p("gcm.n.click_action");
            this.f22324m = n9.p("gcm.n.android_channel_id");
            this.f22325n = n9.f();
            this.f22319h = n9.p("gcm.n.image");
            this.f22326o = n9.p("gcm.n.ticker");
            this.f22327p = n9.b("gcm.n.notification_priority");
            this.f22328q = n9.b("gcm.n.visibility");
            this.f22329r = n9.b("gcm.n.notification_count");
            this.f22332u = n9.a("gcm.n.sticky");
            this.f22333v = n9.a("gcm.n.local_only");
            this.f22334w = n9.a("gcm.n.default_sound");
            this.f22335x = n9.a("gcm.n.default_vibrate_timings");
            this.f22336y = n9.a("gcm.n.default_light_settings");
            this.f22331t = n9.j("gcm.n.event_time");
            this.f22330s = n9.e();
            this.f22337z = n9.q();
        }
    }

    public RemoteMessage(android.os.Bundle bundle) {
        this.f22309a = bundle;
    }

    private int M2(java.lang.String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    public java.lang.String I2() {
        return this.f22309a.getString("collapse_key");
    }

    public java.util.Map J2() {
        if (this.f22310b == null) {
            this.f22310b = com.google.firebase.messaging.AbstractC1865e.a.a(this.f22309a);
        }
        return this.f22310b;
    }

    public java.lang.String K2() {
        return this.f22309a.getString("from");
    }

    public java.lang.String L2() {
        java.lang.String string = this.f22309a.getString("google.message_id");
        return string == null ? this.f22309a.getString("message_id") : string;
    }

    public java.lang.String N2() {
        return this.f22309a.getString("message_type");
    }

    public com.google.firebase.messaging.RemoteMessage.b O2() {
        if (this.f22311c == null && com.google.firebase.messaging.N.t(this.f22309a)) {
            this.f22311c = new com.google.firebase.messaging.RemoteMessage.b(new com.google.firebase.messaging.N(this.f22309a));
        }
        return this.f22311c;
    }

    public int P2() {
        java.lang.String string = this.f22309a.getString("google.original_priority");
        if (string == null) {
            string = this.f22309a.getString("google.priority");
        }
        return M2(string);
    }

    public int Q2() {
        java.lang.String string = this.f22309a.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(this.f22309a.getString("google.priority_reduced"))) {
                return 2;
            }
            string = this.f22309a.getString("google.priority");
        }
        return M2(string);
    }

    public byte[] R2() {
        return this.f22309a.getByteArray("rawData");
    }

    public long S2() {
        java.lang.Object obj = this.f22309a.get("google.sent_time");
        if (obj instanceof java.lang.Long) {
            return ((java.lang.Long) obj).longValue();
        }
        if (!(obj instanceof java.lang.String)) {
            return 0L;
        }
        try {
            return java.lang.Long.parseLong((java.lang.String) obj);
        } catch (java.lang.NumberFormatException unused) {
            android.util.Log.w("FirebaseMessaging", "Invalid sent time: " + obj);
            return 0L;
        }
    }

    public java.lang.String T2() {
        return this.f22309a.getString("google.to");
    }

    public int U2() {
        java.lang.Object obj = this.f22309a.get("google.ttl");
        if (obj instanceof java.lang.Integer) {
            return ((java.lang.Integer) obj).intValue();
        }
        if (!(obj instanceof java.lang.String)) {
            return 0;
        }
        try {
            return java.lang.Integer.parseInt((java.lang.String) obj);
        } catch (java.lang.NumberFormatException unused) {
            android.util.Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    void V2(android.content.Intent intent) {
        intent.putExtras(this.f22309a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.firebase.messaging.W.c(this, parcel, i9);
    }
}
