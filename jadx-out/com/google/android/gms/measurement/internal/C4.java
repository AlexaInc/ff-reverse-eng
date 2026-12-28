package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class C4 extends com.google.android.gms.measurement.internal.Z1 {

    /* renamed from: c, reason: collision with root package name */
    private volatile com.google.android.gms.measurement.internal.C1757v4 f18830c;

    /* renamed from: d, reason: collision with root package name */
    private volatile com.google.android.gms.measurement.internal.C1757v4 f18831d;

    /* renamed from: e, reason: collision with root package name */
    protected com.google.android.gms.measurement.internal.C1757v4 f18832e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Map f18833f;

    /* renamed from: g, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.zzdj f18834g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f18835h;

    /* renamed from: i, reason: collision with root package name */
    private volatile com.google.android.gms.measurement.internal.C1757v4 f18836i;

    /* renamed from: j, reason: collision with root package name */
    private com.google.android.gms.measurement.internal.C1757v4 f18837j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18838k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.Object f18839l;

    public C4(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f18839l = new java.lang.Object();
        this.f18833f = new j$.util.concurrent.ConcurrentHashMap();
    }

    private final com.google.android.gms.measurement.internal.C1757v4 G(com.google.android.gms.internal.measurement.zzdj zzdjVar) {
        z3.AbstractC3519k.l(zzdjVar);
        java.lang.Integer valueOf = java.lang.Integer.valueOf(zzdjVar.f18042a);
        java.util.Map map = this.f18833f;
        com.google.android.gms.measurement.internal.C1757v4 c1757v4 = (com.google.android.gms.measurement.internal.C1757v4) map.get(valueOf);
        if (c1757v4 == null) {
            com.google.android.gms.measurement.internal.C1757v4 c1757v42 = new com.google.android.gms.measurement.internal.C1757v4(null, u(zzdjVar.f18043b, "Activity"), this.f19700a.Q().C0());
            map.put(valueOf, c1757v42);
            c1757v4 = c1757v42;
        }
        return this.f18836i != null ? this.f18836i : c1757v4;
    }

    private final void o(java.lang.String str, com.google.android.gms.measurement.internal.C1757v4 c1757v4, boolean z9) {
        com.google.android.gms.measurement.internal.C1757v4 c1757v42;
        com.google.android.gms.measurement.internal.C1757v4 c1757v43 = this.f18830c == null ? this.f18831d : this.f18830c;
        if (c1757v4.f19709b == null) {
            c1757v42 = new com.google.android.gms.measurement.internal.C1757v4(c1757v4.f19708a, str != null ? u(str, "Activity") : null, c1757v4.f19710c, c1757v4.f19712e, c1757v4.f19713f);
        } else {
            c1757v42 = c1757v4;
        }
        this.f18831d = this.f18830c;
        this.f18830c = c1757v42;
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        x22.f().A(new com.google.android.gms.measurement.internal.RunnableC1771x4(this, c1757v42, c1757v43, x22.d().c(), z9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(com.google.android.gms.measurement.internal.C1757v4 r15, com.google.android.gms.measurement.internal.C1757v4 r16, long r17, boolean r19, android.os.Bundle r20) {
        /*
            r14 = this;
            r0 = r15
            r1 = r16
            r2 = r17
            r4 = r20
            r14.h()
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2a
            long r7 = r0.f19710c
            long r9 = r1.f19710c
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 != 0) goto L2a
            java.lang.String r7 = r1.f19709b
            java.lang.String r8 = r0.f19709b
            boolean r7 = j$.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L2a
            java.lang.String r7 = r1.f19708a
            java.lang.String r8 = r0.f19708a
            boolean r7 = j$.util.Objects.equals(r7, r8)
            if (r7 != 0) goto L2c
        L2a:
            r7 = 1
            goto L2d
        L2c:
            r7 = 0
        L2d:
            if (r19 == 0) goto L34
            com.google.android.gms.measurement.internal.v4 r8 = r14.f18832e
            if (r8 == 0) goto L34
            r5 = 1
        L34:
            if (r7 == 0) goto Lbf
            if (r4 == 0) goto L3f
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r4)
        L3d:
            r13 = r7
            goto L45
        L3f:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto L3d
        L45:
            com.google.android.gms.measurement.internal.f6.B(r15, r13, r6)
            if (r1 == 0) goto L63
            java.lang.String r4 = r1.f19708a
            if (r4 == 0) goto L53
            java.lang.String r7 = "_pn"
            r13.putString(r7, r4)
        L53:
            java.lang.String r4 = r1.f19709b
            if (r4 == 0) goto L5c
            java.lang.String r7 = "_pc"
            r13.putString(r7, r4)
        L5c:
            long r7 = r1.f19710c
            java.lang.String r1 = "_pi"
            r13.putLong(r1, r7)
        L63:
            r7 = 0
            if (r5 == 0) goto L82
            com.google.android.gms.measurement.internal.X2 r1 = r14.f19700a
            com.google.android.gms.measurement.internal.v5 r1 = r1.P()
            com.google.android.gms.measurement.internal.t5 r1 = r1.f19717f
            long r9 = r1.f19691b
            long r9 = r2 - r9
            r1.f19691b = r2
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto L82
            com.google.android.gms.measurement.internal.X2 r1 = r14.f19700a
            com.google.android.gms.measurement.internal.f6 r1 = r1.Q()
            r1.z(r13, r9)
        L82:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f19700a
            com.google.android.gms.measurement.internal.k r4 = r1.B()
            boolean r4 = r4.R()
            if (r4 != 0) goto L95
            java.lang.String r4 = "_mst"
            r9 = 1
            r13.putLong(r4, r9)
        L95:
            boolean r4 = r0.f19712e
            if (r6 == r4) goto L9c
            java.lang.String r9 = "auto"
            goto L9e
        L9c:
            java.lang.String r9 = "app"
        L9e:
            com.google.android.gms.common.util.e r1 = r1.d()
            long r10 = r1.a()
            if (r4 == 0) goto Lb3
            r19 = r7
            long r7 = r0.f19713f
            int r1 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r1 != 0) goto Lb1
            goto Lb3
        Lb1:
            r11 = r7
            goto Lb4
        Lb3:
            r11 = r10
        Lb4:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f19700a
            java.lang.String r10 = "_vs"
            com.google.android.gms.measurement.internal.n4 r8 = r1.K()
            r8.G(r9, r10, r11, r13)
        Lbf:
            if (r5 == 0) goto Lc6
            com.google.android.gms.measurement.internal.v4 r1 = r14.f18832e
            r14.q(r1, r6, r2)
        Lc6:
            r14.f18832e = r0
            boolean r1 = r0.f19712e
            if (r1 == 0) goto Lce
            r14.f18837j = r0
        Lce:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f19700a
            com.google.android.gms.measurement.internal.h5 r1 = r1.O()
            r1.F(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4.p(com.google.android.gms.measurement.internal.v4, com.google.android.gms.measurement.internal.v4, long, boolean, android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(com.google.android.gms.measurement.internal.C1757v4 c1757v4, boolean z9, long j9) {
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        x22.A().n(x22.d().c());
        if (!x22.P().f19717f.d(c1757v4 != null && c1757v4.f19711d, z9, j9) || c1757v4 == null) {
            return;
        }
        c1757v4.f19711d = false;
    }

    static /* bridge */ /* synthetic */ void x(com.google.android.gms.measurement.internal.C4 c42, android.os.Bundle bundle, com.google.android.gms.measurement.internal.C1757v4 c1757v4, com.google.android.gms.measurement.internal.C1757v4 c1757v42, long j9) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        c42.p(c1757v4, c1757v42, j9, true, c42.f19700a.Q().o(null, "screen_view", bundle, null, false));
    }

    public final void A(com.google.android.gms.internal.measurement.zzdj zzdjVar) {
        synchronized (this.f18839l) {
            try {
                if (j$.util.Objects.equals(this.f18834g, zzdjVar)) {
                    this.f18834g = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (this.f19700a.B().R()) {
            this.f18833f.remove(java.lang.Integer.valueOf(zzdjVar.f18042a));
        }
    }

    public final void B(com.google.android.gms.internal.measurement.zzdj zzdjVar) {
        synchronized (this.f18839l) {
            this.f18838k = false;
            this.f18835h = true;
        }
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        long c9 = x22.d().c();
        if (!x22.B().R()) {
            this.f18830c = null;
            x22.f().A(new com.google.android.gms.measurement.internal.RunnableC1785z4(this, c9));
        } else {
            com.google.android.gms.measurement.internal.C1757v4 G9 = G(zzdjVar);
            this.f18831d = this.f18830c;
            this.f18830c = null;
            x22.f().A(new com.google.android.gms.measurement.internal.A4(this, G9, c9));
        }
    }

    public final void C(com.google.android.gms.internal.measurement.zzdj zzdjVar) {
        java.lang.Object obj = this.f18839l;
        synchronized (obj) {
            this.f18838k = true;
            if (!j$.util.Objects.equals(zzdjVar, this.f18834g)) {
                synchronized (obj) {
                    this.f18834g = zzdjVar;
                    this.f18835h = false;
                    com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                    if (x22.B().R()) {
                        this.f18836i = null;
                        x22.f().A(new com.google.android.gms.measurement.internal.B4(this));
                    }
                }
            }
        }
        com.google.android.gms.measurement.internal.X2 x23 = this.f19700a;
        if (!x23.B().R()) {
            this.f18830c = this.f18836i;
            x23.f().A(new com.google.android.gms.measurement.internal.RunnableC1778y4(this));
            return;
        }
        o(zzdjVar.f18043b, G(zzdjVar), false);
        com.google.android.gms.measurement.internal.C1760w0 A9 = this.f19700a.A();
        com.google.android.gms.measurement.internal.X2 x24 = A9.f19700a;
        x24.f().A(new com.google.android.gms.measurement.internal.V(A9, x24.d().c()));
    }

    public final void D(com.google.android.gms.internal.measurement.zzdj zzdjVar, android.os.Bundle bundle) {
        com.google.android.gms.measurement.internal.C1757v4 c1757v4;
        if (!this.f19700a.B().R() || bundle == null || (c1757v4 = (com.google.android.gms.measurement.internal.C1757v4) this.f18833f.get(java.lang.Integer.valueOf(zzdjVar.f18042a))) == null) {
            return;
        }
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putLong("id", c1757v4.f19710c);
        bundle2.putString("name", c1757v4.f19708a);
        bundle2.putString("referrer_name", c1757v4.f19709b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void E(com.google.android.gms.internal.measurement.zzdj zzdjVar, java.lang.String str, java.lang.String str2) {
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        if (!x22.B().R()) {
            x22.b().x().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        com.google.android.gms.measurement.internal.C1757v4 c1757v4 = this.f18830c;
        if (c1757v4 == null) {
            x22.b().x().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        java.util.Map map = this.f18833f;
        java.lang.Integer valueOf = java.lang.Integer.valueOf(zzdjVar.f18042a);
        if (map.get(valueOf) == null) {
            x22.b().x().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = u(zzdjVar.f18043b, "Activity");
        }
        java.lang.String str3 = c1757v4.f19709b;
        java.lang.String str4 = c1757v4.f19708a;
        boolean equals = j$.util.Objects.equals(str3, str2);
        boolean equals2 = j$.util.Objects.equals(str4, str);
        if (equals && equals2) {
            x22.b().x().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > x22.B().v(null, false))) {
            x22.b().x().b("Invalid screen name length in setCurrentScreen. Length", java.lang.Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > x22.B().v(null, false))) {
            x22.b().x().b("Invalid class name length in setCurrentScreen. Length", java.lang.Integer.valueOf(str2.length()));
            return;
        }
        x22.b().v().c("Setting current screen to name, class", str == null ? "null" : str, str2);
        com.google.android.gms.measurement.internal.C1757v4 c1757v42 = new com.google.android.gms.measurement.internal.C1757v4(str, str2, x22.Q().C0());
        map.put(valueOf, c1757v42);
        o(zzdjVar.f18043b, c1757v42, true);
    }

    public final void F(android.os.Bundle bundle, long j9) {
        synchronized (this.f18839l) {
            try {
                if (!this.f18838k) {
                    this.f19700a.b().x().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                java.lang.String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f19700a.B().v(null, false))) {
                    this.f19700a.b().x().b("Invalid screen name length for screen view. Length", java.lang.Integer.valueOf(string.length()));
                    return;
                }
                java.lang.String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f19700a.B().v(null, false))) {
                    this.f19700a.b().x().b("Invalid screen class length for screen view. Length", java.lang.Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    com.google.android.gms.internal.measurement.zzdj zzdjVar = this.f18834g;
                    string2 = zzdjVar != null ? u(zzdjVar.f18043b, "Activity") : "Activity";
                }
                com.google.android.gms.measurement.internal.C1757v4 c1757v4 = this.f18830c;
                if (this.f18835h && c1757v4 != null) {
                    this.f18835h = false;
                    boolean equals = j$.util.Objects.equals(c1757v4.f19709b, string2);
                    boolean equals2 = j$.util.Objects.equals(c1757v4.f19708a, string);
                    if (equals && equals2) {
                        this.f19700a.b().x().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                x22.b().v().c("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                com.google.android.gms.measurement.internal.C1757v4 c1757v42 = this.f18830c == null ? this.f18831d : this.f18830c;
                com.google.android.gms.measurement.internal.C1757v4 c1757v43 = new com.google.android.gms.measurement.internal.C1757v4(string, string2, x22.Q().C0(), true, j9);
                this.f18830c = c1757v43;
                this.f18831d = c1757v42;
                this.f18836i = c1757v43;
                x22.f().A(new com.google.android.gms.measurement.internal.RunnableC1764w4(this, bundle, c1757v43, c1757v42, x22.d().c()));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    public final com.google.android.gms.measurement.internal.C1757v4 s() {
        return this.f18830c;
    }

    public final com.google.android.gms.measurement.internal.C1757v4 t(boolean z9) {
        i();
        h();
        if (!z9) {
            return this.f18832e;
        }
        com.google.android.gms.measurement.internal.C1757v4 c1757v4 = this.f18832e;
        return c1757v4 != null ? c1757v4 : this.f18837j;
    }

    final java.lang.String u(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            return "Activity";
        }
        java.lang.String[] split = str.split("\\.");
        int length = split.length;
        java.lang.String str3 = length > 0 ? split[length - 1] : "";
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        return str3.length() > x22.B().v(null, false) ? str3.substring(0, x22.B().v(null, false)) : str3;
    }

    public final void z(com.google.android.gms.internal.measurement.zzdj zzdjVar, android.os.Bundle bundle) {
        android.os.Bundle bundle2;
        if (!this.f19700a.B().R() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f18833f.put(java.lang.Integer.valueOf(zzdjVar.f18042a), new com.google.android.gms.measurement.internal.C1757v4(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
