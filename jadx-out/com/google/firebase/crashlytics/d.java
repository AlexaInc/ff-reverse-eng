package com.google.firebase.crashlytics;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.inject.Deferred f21946a;

    /* renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger f21947b;

    /* renamed from: c, reason: collision with root package name */
    private volatile com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource f21948c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f21949d;

    public d(com.google.firebase.inject.Deferred deferred) {
        this(deferred, new u5.C3326b(), new t5.C3295e());
    }

    public static /* synthetic */ void a(com.google.firebase.crashlytics.d dVar, com.google.firebase.inject.Provider provider) {
        dVar.getClass();
        s5.f.f().b("AnalyticsConnector now available.");
        o5.InterfaceC3044a interfaceC3044a = (o5.InterfaceC3044a) provider.get();
        t5.C3294d c3294d = new t5.C3294d(interfaceC3044a);
        com.google.firebase.crashlytics.e eVar = new com.google.firebase.crashlytics.e();
        if (g(interfaceC3044a, eVar) == null) {
            s5.f.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        s5.f.f().b("Registered Firebase Analytics listener.");
        t5.C3293c c3293c = new t5.C3293c();
        t5.C3292b c3292b = new t5.C3292b(c3294d, 500, java.util.concurrent.TimeUnit.MILLISECONDS);
        synchronized (dVar) {
            try {
                java.util.Iterator it = dVar.f21949d.iterator();
                while (it.hasNext()) {
                    c3293c.a((u5.InterfaceC3325a) it.next());
                }
                eVar.d(c3293c);
                eVar.e(c3292b);
                dVar.f21948c = c3293c;
                dVar.f21947b = c3292b;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(com.google.firebase.crashlytics.d dVar, u5.InterfaceC3325a interfaceC3325a) {
        synchronized (dVar) {
            try {
                if (dVar.f21948c instanceof u5.C3326b) {
                    dVar.f21949d.add(interfaceC3325a);
                }
                dVar.f21948c.a(interfaceC3325a);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.f21946a.a(new com.google.firebase.inject.Deferred.a() { // from class: com.google.firebase.crashlytics.c
            @Override // com.google.firebase.inject.Deferred.a
            public final void a(com.google.firebase.inject.Provider provider) {
                com.google.firebase.crashlytics.d.a(com.google.firebase.crashlytics.d.this, provider);
            }
        });
    }

    private static o5.InterfaceC3044a.InterfaceC0369a g(o5.InterfaceC3044a interfaceC3044a, com.google.firebase.crashlytics.e eVar) {
        o5.InterfaceC3044a.InterfaceC0369a a9 = interfaceC3044a.a("clx", eVar);
        if (a9 != null) {
            return a9;
        }
        s5.f.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        o5.InterfaceC3044a.InterfaceC0369a a10 = interfaceC3044a.a("crash", eVar);
        if (a10 != null) {
            s5.f.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return a10;
    }

    public com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger d() {
        return new com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger() { // from class: com.google.firebase.crashlytics.b
            @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
            public final void a(java.lang.String str, android.os.Bundle bundle) {
                com.google.firebase.crashlytics.d.this.f21947b.a(str, bundle);
            }
        };
    }

    public com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource e() {
        return new com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource() { // from class: com.google.firebase.crashlytics.a
            @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
            public final void a(u5.InterfaceC3325a interfaceC3325a) {
                com.google.firebase.crashlytics.d.c(com.google.firebase.crashlytics.d.this, interfaceC3325a);
            }
        };
    }

    public d(com.google.firebase.inject.Deferred deferred, com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource breadcrumbSource, com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger analyticsEventLogger) {
        this.f21946a = deferred;
        this.f21948c = breadcrumbSource;
        this.f21949d = new java.util.ArrayList();
        this.f21947b = analyticsEventLogger;
        f();
    }
}
