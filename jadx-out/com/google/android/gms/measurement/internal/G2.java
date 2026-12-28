package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class G2 extends com.google.android.gms.measurement.internal.AbstractC1756v3 {

    /* renamed from: B, reason: collision with root package name */
    static final android.util.Pair f18875B = new android.util.Pair("", 0L);

    /* renamed from: A, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.C2 f18876A;

    /* renamed from: c, reason: collision with root package name */
    private android.content.SharedPreferences f18877c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f18878d;

    /* renamed from: e, reason: collision with root package name */
    private android.content.SharedPreferences f18879e;

    /* renamed from: f, reason: collision with root package name */
    public com.google.android.gms.measurement.internal.E2 f18880f;

    /* renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18881g;

    /* renamed from: h, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18882h;

    /* renamed from: i, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.F2 f18883i;

    /* renamed from: j, reason: collision with root package name */
    private java.lang.String f18884j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18885k;

    /* renamed from: l, reason: collision with root package name */
    private long f18886l;

    /* renamed from: m, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18887m;

    /* renamed from: n, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.B2 f18888n;

    /* renamed from: o, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.F2 f18889o;

    /* renamed from: p, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.C2 f18890p;

    /* renamed from: q, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.B2 f18891q;

    /* renamed from: r, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18892r;

    /* renamed from: s, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18893s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f18894t;

    /* renamed from: u, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.B2 f18895u;

    /* renamed from: v, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.B2 f18896v;

    /* renamed from: w, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18897w;

    /* renamed from: x, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.F2 f18898x;

    /* renamed from: y, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.F2 f18899y;

    /* renamed from: z, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.D2 f18900z;

    G2(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f18878d = new java.lang.Object();
        this.f18887m = new com.google.android.gms.measurement.internal.D2(this, "session_timeout", 1800000L);
        this.f18888n = new com.google.android.gms.measurement.internal.B2(this, "start_new_session", true);
        this.f18892r = new com.google.android.gms.measurement.internal.D2(this, "last_pause_time", 0L);
        this.f18893s = new com.google.android.gms.measurement.internal.D2(this, "session_id", 0L);
        this.f18889o = new com.google.android.gms.measurement.internal.F2(this, "non_personalized_ads", null);
        this.f18890p = new com.google.android.gms.measurement.internal.C2(this, "last_received_uri_timestamps_by_source", null);
        this.f18891q = new com.google.android.gms.measurement.internal.B2(this, "allow_remote_dynamite", false);
        this.f18881g = new com.google.android.gms.measurement.internal.D2(this, "first_open_time", 0L);
        this.f18882h = new com.google.android.gms.measurement.internal.D2(this, "app_install_time", 0L);
        this.f18883i = new com.google.android.gms.measurement.internal.F2(this, "app_instance_id", null);
        this.f18895u = new com.google.android.gms.measurement.internal.B2(this, "app_backgrounded", false);
        this.f18896v = new com.google.android.gms.measurement.internal.B2(this, "deep_link_retrieval_complete", false);
        this.f18897w = new com.google.android.gms.measurement.internal.D2(this, "deep_link_retrieval_attempts", 0L);
        this.f18898x = new com.google.android.gms.measurement.internal.F2(this, "firebase_feature_rollouts", null);
        this.f18899y = new com.google.android.gms.measurement.internal.F2(this, "deferred_attribution_cache", null);
        this.f18900z = new com.google.android.gms.measurement.internal.D2(this, "deferred_attribution_cache_timestamp", 0L);
        this.f18876A = new com.google.android.gms.measurement.internal.C2(this, "default_event_parameters", null);
    }

    final boolean A(long j9) {
        return j9 - this.f18887m.a() > this.f18892r.a();
    }

    final boolean B(int i9) {
        return com.google.android.gms.measurement.internal.C1777y3.s(i9, p().getInt("consent_source", 100));
    }

    protected final boolean C(com.google.android.gms.measurement.internal.C1765w5 c1765w5) {
        h();
        java.lang.String string = p().getString("stored_tcf_param", "");
        java.lang.String e9 = c1765w5.e();
        if (e9.equals(string)) {
            return false;
        }
        android.content.SharedPreferences.Editor edit = p().edit();
        edit.putString("stored_tcf_param", e9);
        edit.apply();
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1756v3
    protected final void i() {
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        android.content.SharedPreferences sharedPreferences = x22.c().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f18877c = sharedPreferences;
        boolean z9 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f18894t = z9;
        if (!z9) {
            android.content.SharedPreferences.Editor edit = this.f18877c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        x22.B();
        this.f18880f = new com.google.android.gms.measurement.internal.E2(this, "health_monitor", java.lang.Math.max(0L, ((java.lang.Long) com.google.android.gms.measurement.internal.AbstractC1658h2.f19345d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1756v3
    protected final boolean j() {
        return true;
    }

    protected final android.content.SharedPreferences o() {
        h();
        k();
        if (this.f18879e == null) {
            synchronized (this.f18878d) {
                try {
                    if (this.f18879e == null) {
                        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                        java.lang.String str = x22.c().getPackageName() + "_preferences";
                        x22.b().v().b("Default prefs file", str);
                        this.f18879e = x22.c().getSharedPreferences(str, 0);
                    }
                } finally {
                }
            }
        }
        return this.f18879e;
    }

    protected final android.content.SharedPreferences p() {
        h();
        k();
        z3.AbstractC3519k.l(this.f18877c);
        return this.f18877c;
    }

    final android.util.Pair q(java.lang.String str) {
        h();
        if (!t().r(r4.I.AD_STORAGE)) {
            return new android.util.Pair("", java.lang.Boolean.FALSE);
        }
        com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
        long c9 = x22.d().c();
        java.lang.String str2 = this.f18884j;
        if (str2 != null && c9 < this.f18886l) {
            return new android.util.Pair(str2, java.lang.Boolean.valueOf(this.f18885k));
        }
        this.f18886l = c9 + x22.B().C(str, com.google.android.gms.measurement.internal.AbstractC1658h2.f19339b);
        o3.C3039a.b(true);
        try {
            o3.C3039a.C0368a a9 = o3.C3039a.a(x22.c());
            this.f18884j = "";
            java.lang.String a10 = a9.a();
            if (a10 != null) {
                this.f18884j = a10;
            }
            this.f18885k = a9.b();
        } catch (java.lang.Exception e9) {
            this.f19700a.b().q().b("Unable to get advertising id", e9);
            this.f18884j = "";
        }
        o3.C3039a.b(false);
        return new android.util.Pair(this.f18884j, java.lang.Boolean.valueOf(this.f18885k));
    }

    final android.util.SparseArray r() {
        android.os.Bundle a9 = this.f18890p.a();
        int[] intArray = a9.getIntArray("uriSources");
        long[] longArray = a9.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new android.util.SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f19700a.b().r().a("Trigger URI source and timestamp array lengths do not match");
            return new android.util.SparseArray();
        }
        android.util.SparseArray sparseArray = new android.util.SparseArray();
        for (int i9 = 0; i9 < intArray.length; i9++) {
            sparseArray.put(intArray[i9], java.lang.Long.valueOf(longArray[i9]));
        }
        return sparseArray;
    }

    final com.google.android.gms.measurement.internal.C1766x s() {
        h();
        return com.google.android.gms.measurement.internal.C1766x.e(p().getString("dma_consent_settings", null));
    }

    final com.google.android.gms.measurement.internal.C1777y3 t() {
        h();
        return com.google.android.gms.measurement.internal.C1777y3.k(p().getString("consent_settings", "G1"), p().getInt("consent_source", 100));
    }

    final java.lang.Boolean u() {
        h();
        if (p().contains("measurement_enabled")) {
            return java.lang.Boolean.valueOf(p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final java.lang.String v() {
        h();
        return p().getString("gmp_app_id", null);
    }

    final void w(java.lang.String str) {
        h();
        android.content.SharedPreferences.Editor edit = p().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    final void x(java.lang.Boolean bool) {
        h();
        android.content.SharedPreferences.Editor edit = p().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    final void y(boolean z9) {
        h();
        this.f19700a.b().v().b("App measurement setting deferred collection", java.lang.Boolean.valueOf(z9));
        android.content.SharedPreferences.Editor edit = p().edit();
        edit.putBoolean("deferred_analytics_collection", z9);
        edit.apply();
    }

    final boolean z() {
        android.content.SharedPreferences sharedPreferences = this.f18877c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
