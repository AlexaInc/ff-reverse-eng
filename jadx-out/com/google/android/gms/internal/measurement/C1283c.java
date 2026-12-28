package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1283c {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.C1274b f17675a;

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.C1274b f17676b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f17677c;

    public C1283c() {
        this.f17675a = new com.google.android.gms.internal.measurement.C1274b("", 0L, null);
        this.f17676b = new com.google.android.gms.internal.measurement.C1274b("", 0L, null);
        this.f17677c = new java.util.ArrayList();
    }

    public final com.google.android.gms.internal.measurement.C1274b a() {
        return this.f17675a;
    }

    public final com.google.android.gms.internal.measurement.C1274b b() {
        return this.f17676b;
    }

    public final java.util.List c() {
        return this.f17677c;
    }

    public final /* bridge */ /* synthetic */ java.lang.Object clone() {
        com.google.android.gms.internal.measurement.C1283c c1283c = new com.google.android.gms.internal.measurement.C1283c(this.f17675a.clone());
        java.util.Iterator it = this.f17677c.iterator();
        while (it.hasNext()) {
            c1283c.f17677c.add(((com.google.android.gms.internal.measurement.C1274b) it.next()).clone());
        }
        return c1283c;
    }

    public final void d(com.google.android.gms.internal.measurement.C1274b c1274b) {
        this.f17675a = c1274b;
        this.f17676b = c1274b.clone();
        this.f17677c.clear();
    }

    public final void e(java.lang.String str, long j9, java.util.Map map) {
        java.util.HashMap hashMap = new java.util.HashMap();
        for (java.lang.String str2 : map.keySet()) {
            hashMap.put(str2, com.google.android.gms.internal.measurement.C1274b.d(str2, this.f17675a.c(str2), map.get(str2)));
        }
        this.f17677c.add(new com.google.android.gms.internal.measurement.C1274b(str, j9, hashMap));
    }

    public final void f(com.google.android.gms.internal.measurement.C1274b c1274b) {
        this.f17676b = c1274b;
    }

    public C1283c(com.google.android.gms.internal.measurement.C1274b c1274b) {
        this.f17675a = c1274b;
        this.f17676b = c1274b.clone();
        this.f17677c = new java.util.ArrayList();
    }
}
