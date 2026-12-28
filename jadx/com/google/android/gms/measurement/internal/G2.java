package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import o3.C2257a;
import z3.AbstractC2546k;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G2 extends AbstractC1396v3 {

    /* renamed from: B, reason: collision with root package name */
    static final Pair f15792B = new Pair("", 0L);

    /* renamed from: A, reason: collision with root package name */
    public final C2 f15793A;

    /* renamed from: c, reason: collision with root package name */
    private SharedPreferences f15794c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f15795d;

    /* renamed from: e, reason: collision with root package name */
    private SharedPreferences f15796e;

    /* renamed from: f, reason: collision with root package name */
    public E2 f15797f;

    /* renamed from: g, reason: collision with root package name */
    public final D2 f15798g;

    /* renamed from: h, reason: collision with root package name */
    public final D2 f15799h;

    /* renamed from: i, reason: collision with root package name */
    public final F2 f15800i;

    /* renamed from: j, reason: collision with root package name */
    private String f15801j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15802k;

    /* renamed from: l, reason: collision with root package name */
    private long f15803l;

    /* renamed from: m, reason: collision with root package name */
    public final D2 f15804m;

    /* renamed from: n, reason: collision with root package name */
    public final B2 f15805n;

    /* renamed from: o, reason: collision with root package name */
    public final F2 f15806o;

    /* renamed from: p, reason: collision with root package name */
    public final C2 f15807p;

    /* renamed from: q, reason: collision with root package name */
    public final B2 f15808q;

    /* renamed from: r, reason: collision with root package name */
    public final D2 f15809r;

    /* renamed from: s, reason: collision with root package name */
    public final D2 f15810s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15811t;

    /* renamed from: u, reason: collision with root package name */
    public final B2 f15812u;

    /* renamed from: v, reason: collision with root package name */
    public final B2 f15813v;

    /* renamed from: w, reason: collision with root package name */
    public final D2 f15814w;

    /* renamed from: x, reason: collision with root package name */
    public final F2 f15815x;

    /* renamed from: y, reason: collision with root package name */
    public final F2 f15816y;

    /* renamed from: z, reason: collision with root package name */
    public final D2 f15817z;

    G2(X2 x22) {
        super(x22);
        this.f15795d = new Object();
        this.f15804m = new D2(this, "session_timeout", 1800000L);
        this.f15805n = new B2(this, "start_new_session", true);
        this.f15809r = new D2(this, "last_pause_time", 0L);
        this.f15810s = new D2(this, "session_id", 0L);
        this.f15806o = new F2(this, "non_personalized_ads", null);
        this.f15807p = new C2(this, "last_received_uri_timestamps_by_source", null);
        this.f15808q = new B2(this, "allow_remote_dynamite", false);
        this.f15798g = new D2(this, "first_open_time", 0L);
        this.f15799h = new D2(this, "app_install_time", 0L);
        this.f15800i = new F2(this, "app_instance_id", null);
        this.f15812u = new B2(this, "app_backgrounded", false);
        this.f15813v = new B2(this, "deep_link_retrieval_complete", false);
        this.f15814w = new D2(this, "deep_link_retrieval_attempts", 0L);
        this.f15815x = new F2(this, "firebase_feature_rollouts", null);
        this.f15816y = new F2(this, "deferred_attribution_cache", null);
        this.f15817z = new D2(this, "deferred_attribution_cache_timestamp", 0L);
        this.f15793A = new C2(this, "default_event_parameters", null);
    }

    final boolean A(long j5) {
        return j5 - this.f15804m.a() > this.f15809r.a();
    }

    final boolean B(int i5) {
        return C1417y3.s(i5, p().getInt("consent_source", 100));
    }

    protected final boolean C(C1405w5 c1405w5) {
        h();
        String string = p().getString("stored_tcf_param", "");
        String e5 = c1405w5.e();
        if (e5.equals(string)) {
            return false;
        }
        SharedPreferences.Editor edit = p().edit();
        edit.putString("stored_tcf_param", e5);
        edit.apply();
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final void i() {
        X2 x22 = this.f16617a;
        SharedPreferences sharedPreferences = x22.c().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f15794c = sharedPreferences;
        boolean z5 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f15811t = z5;
        if (!z5) {
            SharedPreferences.Editor edit = this.f15794c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        x22.B();
        this.f15797f = new E2(this, "health_monitor", Math.max(0L, ((Long) AbstractC1298h2.f16262d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final boolean j() {
        return true;
    }

    protected final SharedPreferences o() {
        h();
        k();
        if (this.f15796e == null) {
            synchronized (this.f15795d) {
                try {
                    if (this.f15796e == null) {
                        X2 x22 = this.f16617a;
                        String str = x22.c().getPackageName() + "_preferences";
                        x22.b().v().b("Default prefs file", str);
                        this.f15796e = x22.c().getSharedPreferences(str, 0);
                    }
                } finally {
                }
            }
        }
        return this.f15796e;
    }

    protected final SharedPreferences p() {
        h();
        k();
        AbstractC2546k.l(this.f15794c);
        return this.f15794c;
    }

    final Pair q(String str) {
        h();
        if (!t().r(r4.I.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        X2 x22 = this.f16617a;
        long c5 = x22.d().c();
        String str2 = this.f15801j;
        if (str2 != null && c5 < this.f15803l) {
            return new Pair(str2, Boolean.valueOf(this.f15802k));
        }
        this.f15803l = c5 + x22.B().C(str, AbstractC1298h2.f16256b);
        C2257a.b(true);
        try {
            C2257a.C0243a a5 = C2257a.a(x22.c());
            this.f15801j = "";
            String a6 = a5.a();
            if (a6 != null) {
                this.f15801j = a6;
            }
            this.f15802k = a5.b();
        } catch (Exception e5) {
            this.f16617a.b().q().b("Unable to get advertising id", e5);
            this.f15801j = "";
        }
        C2257a.b(false);
        return new Pair(this.f15801j, Boolean.valueOf(this.f15802k));
    }

    final SparseArray r() {
        Bundle a5 = this.f15807p.a();
        int[] intArray = a5.getIntArray("uriSources");
        long[] longArray = a5.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f16617a.b().r().a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i5 = 0; i5 < intArray.length; i5++) {
            sparseArray.put(intArray[i5], Long.valueOf(longArray[i5]));
        }
        return sparseArray;
    }

    final C1406x s() {
        h();
        return C1406x.e(p().getString("dma_consent_settings", null));
    }

    final C1417y3 t() {
        h();
        return C1417y3.k(p().getString("consent_settings", "G1"), p().getInt("consent_source", 100));
    }

    final Boolean u() {
        h();
        if (p().contains("measurement_enabled")) {
            return Boolean.valueOf(p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final String v() {
        h();
        return p().getString("gmp_app_id", null);
    }

    final void w(String str) {
        h();
        SharedPreferences.Editor edit = p().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    final void x(Boolean bool) {
        h();
        SharedPreferences.Editor edit = p().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    final void y(boolean z5) {
        h();
        this.f16617a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z5));
        SharedPreferences.Editor edit = p().edit();
        edit.putBoolean("deferred_analytics_collection", z5);
        edit.apply();
    }

    final boolean z() {
        SharedPreferences sharedPreferences = this.f15794c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
