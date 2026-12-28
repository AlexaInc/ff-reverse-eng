package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class l {

    /* renamed from: g, reason: collision with root package name */
    static final com.twitter.sdk.android.core.g f22794g = new com.twitter.sdk.android.core.c();

    /* renamed from: h, reason: collision with root package name */
    private static volatile com.twitter.sdk.android.core.l f22795h;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22796a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f22797b;

    /* renamed from: c, reason: collision with root package name */
    private final com.twitter.sdk.android.core.TwitterAuthConfig f22798c;

    /* renamed from: d, reason: collision with root package name */
    private final B6.a f22799d;

    /* renamed from: e, reason: collision with root package name */
    private final com.twitter.sdk.android.core.g f22800e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f22801f;

    private l(com.twitter.sdk.android.core.r rVar) {
        android.content.Context applicationContext = rVar.f22812a.getApplicationContext();
        this.f22796a = applicationContext;
        this.f22799d = new B6.a(applicationContext);
        com.twitter.sdk.android.core.TwitterAuthConfig twitterAuthConfig = rVar.f22814c;
        if (twitterAuthConfig == null) {
            this.f22798c = new com.twitter.sdk.android.core.TwitterAuthConfig(B6.b.c(applicationContext, "com.twitter.sdk.android.CONSUMER_KEY", ""), B6.b.c(applicationContext, "com.twitter.sdk.android.CONSUMER_SECRET", ""));
        } else {
            this.f22798c = twitterAuthConfig;
        }
        java.util.concurrent.ExecutorService executorService = rVar.f22815d;
        if (executorService == null) {
            this.f22797b = B6.c.c("twitter-worker");
        } else {
            this.f22797b = executorService;
        }
        com.twitter.sdk.android.core.g gVar = rVar.f22813b;
        if (gVar == null) {
            this.f22800e = f22794g;
        } else {
            this.f22800e = gVar;
        }
        java.lang.Boolean bool = rVar.f22816e;
        if (bool == null) {
            this.f22801f = false;
        } else {
            this.f22801f = bool.booleanValue();
        }
    }

    static void a() {
        if (f22795h == null) {
            throw new java.lang.IllegalStateException("Must initialize Twitter before using getInstance()");
        }
    }

    static synchronized com.twitter.sdk.android.core.l b(com.twitter.sdk.android.core.r rVar) {
        com.twitter.sdk.android.core.l lVar;
        synchronized (com.twitter.sdk.android.core.l.class) {
            try {
                if (f22795h == null) {
                    f22795h = new com.twitter.sdk.android.core.l(rVar);
                }
                lVar = f22795h;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public static com.twitter.sdk.android.core.l f() {
        a();
        return f22795h;
    }

    public static com.twitter.sdk.android.core.g g() {
        return f22795h == null ? f22794g : f22795h.f22800e;
    }

    public static void i(com.twitter.sdk.android.core.r rVar) {
        b(rVar);
    }

    public B6.a c() {
        return this.f22799d;
    }

    public android.content.Context d(java.lang.String str) {
        return new com.twitter.sdk.android.core.t(this.f22796a, str, ".TwitterKit" + java.io.File.separator + str);
    }

    public java.util.concurrent.ExecutorService e() {
        return this.f22797b;
    }

    public com.twitter.sdk.android.core.TwitterAuthConfig h() {
        return this.f22798c;
    }
}
