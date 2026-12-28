package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1011k {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f12776a;

    /* renamed from: com.android.billingclient.api.k$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f12777a;

        /* synthetic */ a(com.android.billingclient.api.n0 n0Var) {
        }

        public com.android.billingclient.api.C1011k a() {
            java.lang.String str = this.f12777a;
            if (str == null) {
                throw new java.lang.IllegalArgumentException("Purchase token must be set");
            }
            com.android.billingclient.api.C1011k c1011k = new com.android.billingclient.api.C1011k(null);
            c1011k.f12776a = str;
            return c1011k;
        }

        public com.android.billingclient.api.C1011k.a b(java.lang.String str) {
            this.f12777a = str;
            return this;
        }
    }

    /* synthetic */ C1011k(com.android.billingclient.api.n0 n0Var) {
    }

    public static com.android.billingclient.api.C1011k.a b() {
        return new com.android.billingclient.api.C1011k.a(null);
    }

    public java.lang.String a() {
        return this.f12776a;
    }
}
