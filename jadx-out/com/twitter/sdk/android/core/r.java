package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    final android.content.Context f22812a;

    /* renamed from: b, reason: collision with root package name */
    final com.twitter.sdk.android.core.g f22813b;

    /* renamed from: c, reason: collision with root package name */
    final com.twitter.sdk.android.core.TwitterAuthConfig f22814c;

    /* renamed from: d, reason: collision with root package name */
    final java.util.concurrent.ExecutorService f22815d;

    /* renamed from: e, reason: collision with root package name */
    final java.lang.Boolean f22816e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f22817a;

        /* renamed from: b, reason: collision with root package name */
        private com.twitter.sdk.android.core.g f22818b;

        /* renamed from: c, reason: collision with root package name */
        private com.twitter.sdk.android.core.TwitterAuthConfig f22819c;

        /* renamed from: d, reason: collision with root package name */
        private java.util.concurrent.ExecutorService f22820d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.Boolean f22821e;

        public a(android.content.Context context) {
            if (context == null) {
                throw new java.lang.IllegalArgumentException("Context must not be null.");
            }
            this.f22817a = context.getApplicationContext();
        }

        public com.twitter.sdk.android.core.r a() {
            return new com.twitter.sdk.android.core.r(this.f22817a, this.f22818b, this.f22819c, this.f22820d, this.f22821e);
        }

        public com.twitter.sdk.android.core.r.a b(boolean z9) {
            this.f22821e = java.lang.Boolean.valueOf(z9);
            return this;
        }

        public com.twitter.sdk.android.core.r.a c(java.util.concurrent.ExecutorService executorService) {
            if (executorService == null) {
                throw new java.lang.IllegalArgumentException("ExecutorService must not be null.");
            }
            this.f22820d = executorService;
            return this;
        }

        public com.twitter.sdk.android.core.r.a d(com.twitter.sdk.android.core.g gVar) {
            if (gVar == null) {
                throw new java.lang.IllegalArgumentException("Logger must not be null.");
            }
            this.f22818b = gVar;
            return this;
        }

        public com.twitter.sdk.android.core.r.a e(com.twitter.sdk.android.core.TwitterAuthConfig twitterAuthConfig) {
            if (twitterAuthConfig == null) {
                throw new java.lang.IllegalArgumentException("TwitterAuthConfig must not be null.");
            }
            this.f22819c = twitterAuthConfig;
            return this;
        }
    }

    private r(android.content.Context context, com.twitter.sdk.android.core.g gVar, com.twitter.sdk.android.core.TwitterAuthConfig twitterAuthConfig, java.util.concurrent.ExecutorService executorService, java.lang.Boolean bool) {
        this.f22812a = context.getApplicationContext();
        this.f22813b = gVar;
        this.f22814c = twitterAuthConfig;
        this.f22815d = executorService;
        this.f22816e = bool;
    }
}
