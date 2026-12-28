package com.beetalk.sdk;

/* renamed from: com.beetalk.sdk.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1053d implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private com.beetalk.sdk.C1053d.c f13267a;

    /* renamed from: b, reason: collision with root package name */
    private transient com.beetalk.sdk.AbstractC1059g f13268b;

    /* renamed from: c, reason: collision with root package name */
    private transient androidx.appcompat.app.AbstractActivityC0780c f13269c;

    /* renamed from: d, reason: collision with root package name */
    private transient com.beetalk.sdk.InterfaceC1051c f13270d;

    /* renamed from: e, reason: collision with root package name */
    private transient com.beetalk.sdk.C1053d.InterfaceC0221d f13271e;

    /* renamed from: com.beetalk.sdk.d$a */
    class a implements com.beetalk.sdk.InterfaceC1051c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.AbstractActivityC0780c f13272a;

        a(androidx.appcompat.app.AbstractActivityC0780c abstractActivityC0780c) {
            this.f13272a = abstractActivityC0780c;
        }

        @Override // com.beetalk.sdk.InterfaceC1051c
        public android.app.Activity getContext() {
            return this.f13272a;
        }

        @Override // com.beetalk.sdk.InterfaceC1051c
        public void startActivityForResult(android.content.Intent intent, int i9) {
            this.f13272a.startActivityForResult(intent, i9);
        }
    }

    /* renamed from: com.beetalk.sdk.d$b */
    class b implements com.beetalk.sdk.InterfaceC1051c {
        b() {
        }

        @Override // com.beetalk.sdk.InterfaceC1051c
        public android.app.Activity getContext() {
            return com.beetalk.sdk.C1053d.this.f13267a.h().getContext();
        }

        @Override // com.beetalk.sdk.InterfaceC1051c
        public void startActivityForResult(android.content.Intent intent, int i9) {
            com.beetalk.sdk.C1053d.this.f13267a.h().startActivityForResult(intent, i9);
        }
    }

    /* renamed from: com.beetalk.sdk.d$c */
    public static class c implements java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a, reason: collision with root package name */
        private final transient com.beetalk.sdk.InterfaceC1051c f13275a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f13276b;

        /* renamed from: c, reason: collision with root package name */
        private int f13277c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f13278d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f13279e;

        /* renamed from: f, reason: collision with root package name */
        private com.beetalk.sdk.C1115s.i f13280f;

        /* renamed from: g, reason: collision with root package name */
        private k1.C2378a f13281g;

        /* renamed from: h, reason: collision with root package name */
        private final java.lang.String f13282h;

        /* renamed from: i, reason: collision with root package name */
        private final p1.C3100c f13283i;

        public c(com.beetalk.sdk.InterfaceC1051c interfaceC1051c, java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, java.lang.String str4, p1.C3100c c3100c) {
            this.f13275a = interfaceC1051c;
            this.f13276b = str;
            this.f13277c = i9;
            this.f13278d = str2;
            this.f13279e = str3;
            this.f13282h = str4;
            this.f13283i = c3100c;
        }

        public java.lang.String a() {
            return this.f13278d;
        }

        public java.lang.String b() {
            return this.f13279e;
        }

        public java.lang.String c() {
            return this.f13276b;
        }

        public p1.C3100c d() {
            return this.f13283i;
        }

        public java.lang.String e() {
            return this.f13282h;
        }

        public int f() {
            return this.f13277c;
        }

        public com.beetalk.sdk.C1115s.i g() {
            return this.f13280f;
        }

        public com.beetalk.sdk.InterfaceC1051c h() {
            return this.f13275a;
        }

        public void i(k1.C2378a c2378a) {
            this.f13281g = c2378a;
        }

        public void j(com.beetalk.sdk.C1115s.i iVar) {
            this.f13280f = iVar;
        }
    }

    /* renamed from: com.beetalk.sdk.d$d, reason: collision with other inner class name */
    interface InterfaceC0221d {
        void a(com.beetalk.sdk.C1053d.e eVar);
    }

    /* renamed from: com.beetalk.sdk.d$e */
    public static class e implements java.io.Serializable {

        /* renamed from: h, reason: collision with root package name */
        public static final int f13284h = com.garena.pay.android.l.SUCCESS.b().intValue();
        private static final long serialVersionUID = 1;

        /* renamed from: a, reason: collision with root package name */
        final com.beetalk.sdk.C1053d.e.a f13285a;

        /* renamed from: b, reason: collision with root package name */
        final k1.C2378a f13286b;

        /* renamed from: c, reason: collision with root package name */
        final java.lang.String f13287c;

        /* renamed from: d, reason: collision with root package name */
        final int f13288d;

        /* renamed from: e, reason: collision with root package name */
        final java.lang.String f13289e;

        /* renamed from: f, reason: collision with root package name */
        final int f13290f;

        /* renamed from: g, reason: collision with root package name */
        final java.lang.String f13291g;

        /* renamed from: com.beetalk.sdk.d$e$a */
        enum a {
            SUCCESS("success"),
            CANCEL("cancel"),
            ERROR("error");


            /* renamed from: a, reason: collision with root package name */
            public final java.lang.String f13296a;

            a(java.lang.String str) {
                this.f13296a = str;
            }
        }

        private e(com.beetalk.sdk.C1053d.e.a aVar, k1.C2378a c2378a, java.lang.String str, int i9, java.lang.String str2, int i10, java.lang.String str3) {
            this.f13285a = aVar;
            this.f13286b = c2378a;
            this.f13287c = str;
            this.f13288d = i9;
            this.f13289e = str2;
            this.f13290f = i10;
            this.f13291g = str3;
        }

        public static com.beetalk.sdk.C1053d.e a(int i9) {
            return c("", "", i9);
        }

        static com.beetalk.sdk.C1053d.e b(int i9, java.lang.String str) {
            return new com.beetalk.sdk.C1053d.e(com.beetalk.sdk.C1053d.e.a.ERROR, null, "", i9, null, 0, str);
        }

        static com.beetalk.sdk.C1053d.e c(java.lang.String str, java.lang.String str2, int i9) {
            return new com.beetalk.sdk.C1053d.e(com.beetalk.sdk.C1053d.e.a.ERROR, null, android.text.TextUtils.join(": ", new java.lang.String[]{str, str2}), i9, null, 0, null);
        }

        public static com.beetalk.sdk.C1053d.e d(k1.C2378a c2378a) {
            return new com.beetalk.sdk.C1053d.e(com.beetalk.sdk.C1053d.e.a.SUCCESS, c2378a, null, f13284h, null, 0, null);
        }

        public static boolean h(com.beetalk.sdk.C1053d.e.a aVar) {
            return aVar != com.beetalk.sdk.C1053d.e.a.SUCCESS;
        }

        public int e() {
            return this.f13288d;
        }

        public k1.C2378a f() {
            return this.f13286b;
        }

        public boolean g() {
            return this.f13285a != com.beetalk.sdk.C1053d.e.a.SUCCESS;
        }

        public java.lang.String toString() {
            return "Result{resultCode=" + this.f13285a + ", token=" + this.f13286b + ", errorMessage='" + this.f13287c + "', errorCode=" + this.f13288d + ", openId='" + this.f13289e + "', platform=" + this.f13290f + '}';
        }
    }

    private void c(com.beetalk.sdk.C1053d.c cVar) {
        if (cVar == null) {
            com.beetalk.sdk.helper.C1073k.a("request is null", new java.lang.Object[0]);
            return;
        }
        com.beetalk.sdk.helper.C1073k.a("commenceAuth()", new java.lang.Object[0]);
        if (this.f13267a != null) {
            throw new java.lang.RuntimeException("Attempted to authorize while a request is pending.");
        }
        this.f13267a = cVar;
        q();
    }

    private void d() {
        l(com.beetalk.sdk.C1053d.e.a(com.garena.pay.android.l.APP_NOT_INSTALLED.b().intValue()));
    }

    private void k(com.beetalk.sdk.C1053d.c cVar) {
        com.beetalk.sdk.C1115s.i g9 = cVar.g();
        if (g9 == com.beetalk.sdk.C1115s.i.FACEBOOK) {
            com.beetalk.sdk.helper.C1073k.a("add facebook auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.C1093o(this);
            return;
        }
        if (g9 == com.beetalk.sdk.C1115s.i.GARENA) {
            com.beetalk.sdk.helper.C1073k.a("add garena auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.C1060g0(this);
            return;
        }
        if (g9 == com.beetalk.sdk.C1115s.i.GUEST) {
            com.beetalk.sdk.helper.C1073k.a("add guest auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.n0(this);
            return;
        }
        if (g9 == com.beetalk.sdk.C1115s.i.VK) {
            com.beetalk.sdk.helper.C1073k.a("add vk auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.I0(this);
            return;
        }
        if (g9 == com.beetalk.sdk.C1115s.i.LINE) {
            com.beetalk.sdk.helper.C1073k.a("add line auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.r0(this);
            return;
        }
        if (g9 == com.beetalk.sdk.C1115s.i.GOOGLE) {
            com.beetalk.sdk.helper.C1073k.a("add google auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.j0(this);
            return;
        }
        if (g9 == com.beetalk.sdk.C1115s.i.TWITTER) {
            com.beetalk.sdk.helper.C1073k.a("Add Twitter auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.F0(this);
        } else if (g9 == com.beetalk.sdk.C1115s.i.PLAY_GAMES) {
            com.beetalk.sdk.helper.C1073k.a("Add Google Play Games auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.z0(this);
        } else if (g9 == com.beetalk.sdk.C1115s.i.EMAIL) {
            com.beetalk.sdk.helper.C1073k.a("Add Email auth handler", new java.lang.Object[0]);
            this.f13268b = new com.beetalk.sdk.C1081l(this);
        }
    }

    void b() {
        com.beetalk.sdk.AbstractC1059g abstractC1059g = this.f13268b;
        if (abstractC1059g != null) {
            abstractC1059g.a();
        }
    }

    public androidx.appcompat.app.AbstractActivityC0780c e() {
        return this.f13269c;
    }

    public com.beetalk.sdk.InterfaceC1051c f() {
        com.beetalk.sdk.InterfaceC1051c interfaceC1051c = this.f13270d;
        if (interfaceC1051c != null) {
            return interfaceC1051c;
        }
        if (this.f13267a != null) {
            return new com.beetalk.sdk.C1053d.b();
        }
        return null;
    }

    public android.content.Context g() {
        return this.f13269c;
    }

    public com.beetalk.sdk.AbstractC1059g h() {
        return this.f13268b;
    }

    boolean i() {
        return this.f13267a != null;
    }

    public com.beetalk.sdk.C1053d.c j() {
        return this.f13267a;
    }

    public void l(com.beetalk.sdk.C1053d.e eVar) {
        com.beetalk.sdk.C1053d.InterfaceC0221d interfaceC0221d = this.f13271e;
        if (interfaceC0221d != null) {
            interfaceC0221d.a(eVar);
        }
        this.f13267a = null;
        this.f13268b = null;
    }

    public boolean m(int i9, int i10, android.content.Intent intent) {
        com.beetalk.sdk.C1053d.c cVar = this.f13267a;
        if (cVar == null) {
            return false;
        }
        com.beetalk.sdk.helper.C1073k.a("PendingRequest %s", cVar.toString());
        return h().b(i9, i10, intent, this.f13267a);
    }

    public void n(androidx.appcompat.app.AbstractActivityC0780c abstractActivityC0780c, com.beetalk.sdk.C1053d.c cVar) {
        this.f13269c = abstractActivityC0780c;
        this.f13270d = new com.beetalk.sdk.C1053d.a(abstractActivityC0780c);
        if (cVar == null) {
            cVar = this.f13267a;
        }
        if (cVar == null) {
            l(com.beetalk.sdk.C1053d.e.a(com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue()));
        } else {
            k(cVar);
        }
    }

    public void o(com.beetalk.sdk.C1053d.InterfaceC0221d interfaceC0221d) {
        this.f13271e = interfaceC0221d;
    }

    void p(com.beetalk.sdk.C1053d.c cVar) {
        if (i()) {
            return;
        }
        c(cVar);
    }

    protected void q() {
        com.beetalk.sdk.helper.C1073k.a("try one handler", new java.lang.Object[0]);
        com.beetalk.sdk.AbstractC1059g abstractC1059g = this.f13268b;
        if (abstractC1059g == null || abstractC1059g.c(this.f13267a)) {
            com.beetalk.sdk.helper.C1073k.a("handler started, return", new java.lang.Object[0]);
        } else if (this.f13267a != null) {
            com.beetalk.sdk.helper.C1073k.a("all handlers fail, auth fail", new java.lang.Object[0]);
            d();
        }
    }
}
