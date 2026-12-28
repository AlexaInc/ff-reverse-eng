package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class CrashlyticsAppQualitySessionsSubscriber implements U5.b {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.DataCollectionArbiter f21967a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.C1846k f21968b;

    public CrashlyticsAppQualitySessionsSubscriber(com.google.firebase.crashlytics.internal.common.DataCollectionArbiter dataCollectionArbiter, com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        this.f21967a = dataCollectionArbiter;
        this.f21968b = new com.google.firebase.crashlytics.internal.common.C1846k(fileStore);
    }

    @Override // U5.b
    public boolean a() {
        return this.f21967a.isAutomaticDataCollectionEnabled();
    }

    @Override // U5.b
    public U5.b.a b() {
        return U5.b.a.CRASHLYTICS;
    }

    @Override // U5.b
    public void c(U5.b.C0107b c0107b) {
        s5.f.f().b("App Quality Sessions session changed: " + c0107b);
        this.f21968b.f(c0107b.a());
    }

    public java.lang.String d(java.lang.String str) {
        return this.f21968b.c(str);
    }

    public void e(java.lang.String str) {
        this.f21968b.g(str);
    }
}
