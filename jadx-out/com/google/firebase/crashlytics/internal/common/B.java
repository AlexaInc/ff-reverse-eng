package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
class B implements java.lang.Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.B.a f21962a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.SettingsProvider f21963b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Thread.UncaughtExceptionHandler f21964c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent f21965d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f21966e = new java.util.concurrent.atomic.AtomicBoolean(false);

    interface a {
        void a(com.google.firebase.crashlytics.internal.settings.SettingsProvider settingsProvider, java.lang.Thread thread, java.lang.Throwable th);
    }

    public B(com.google.firebase.crashlytics.internal.common.B.a aVar, com.google.firebase.crashlytics.internal.settings.SettingsProvider settingsProvider, java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent crashlyticsNativeComponent) {
        this.f21962a = aVar;
        this.f21963b = settingsProvider;
        this.f21964c = uncaughtExceptionHandler;
        this.f21965d = crashlyticsNativeComponent;
    }

    private boolean b(java.lang.Thread thread, java.lang.Throwable th) {
        if (thread == null) {
            s5.f.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            s5.f.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f21965d.hasCrashDataForCurrentSession()) {
            return true;
        }
        s5.f.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.f21966e.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
        this.f21966e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.f21962a.a(this.f21963b, thread, th);
                } else {
                    s5.f.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
                if (this.f21964c != null) {
                    s5.f.f().b("Completed exception processing. Invoking default exception handler.");
                    this.f21964c.uncaughtException(thread, th);
                } else {
                    s5.f.f().b("Completed exception processing, but no default exception handler.");
                    java.lang.System.exit(1);
                }
                this.f21966e.set(false);
            } catch (java.lang.Exception e9) {
                s5.f.f().e("An error occurred in the uncaught exception handler", e9);
                if (this.f21964c != null) {
                    s5.f.f().b("Completed exception processing. Invoking default exception handler.");
                    this.f21964c.uncaughtException(thread, th);
                } else {
                    s5.f.f().b("Completed exception processing, but no default exception handler.");
                    java.lang.System.exit(1);
                }
                this.f21966e.set(false);
            }
        } catch (java.lang.Throwable th2) {
            if (this.f21964c != null) {
                s5.f.f().b("Completed exception processing. Invoking default exception handler.");
                this.f21964c.uncaughtException(thread, th);
            } else {
                s5.f.f().b("Completed exception processing, but no default exception handler.");
                java.lang.System.exit(1);
            }
            this.f21966e.set(false);
            throw th2;
        }
    }
}
