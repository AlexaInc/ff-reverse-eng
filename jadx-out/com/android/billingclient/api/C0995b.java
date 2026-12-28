package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0995b {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f12686a;

    /* renamed from: com.android.billingclient.api.b$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f12687a;

        /* synthetic */ a(com.android.billingclient.api.AbstractC1024y abstractC1024y) {
        }

        public com.android.billingclient.api.C0995b a() {
            java.lang.String str = this.f12687a;
            if (str == null) {
                throw new java.lang.IllegalArgumentException("Purchase token must be set");
            }
            com.android.billingclient.api.C0995b c0995b = new com.android.billingclient.api.C0995b(null);
            c0995b.f12686a = str;
            return c0995b;
        }

        public com.android.billingclient.api.C0995b.a b(java.lang.String str) {
            this.f12687a = str;
            return this;
        }
    }

    /* synthetic */ C0995b(com.android.billingclient.api.AbstractC1024y abstractC1024y) {
    }

    public static com.android.billingclient.api.C0995b.a b() {
        return new com.android.billingclient.api.C0995b.a(null);
    }

    public java.lang.String a() {
        return this.f12686a;
    }
}
