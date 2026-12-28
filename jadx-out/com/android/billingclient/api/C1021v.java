package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1021v {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f12881a;

    /* renamed from: com.android.billingclient.api.v$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f12882a;

        /* synthetic */ a(com.android.billingclient.api.z0 z0Var) {
        }

        public com.android.billingclient.api.C1021v a() {
            if (this.f12882a != null) {
                return new com.android.billingclient.api.C1021v(this, null);
            }
            throw new java.lang.IllegalArgumentException("Product type must be set");
        }

        public com.android.billingclient.api.C1021v.a b(java.lang.String str) {
            this.f12882a = str;
            return this;
        }
    }

    /* synthetic */ C1021v(com.android.billingclient.api.C1021v.a aVar, com.android.billingclient.api.z0 z0Var) {
        this.f12881a = aVar.f12882a;
    }

    public static com.android.billingclient.api.C1021v.a a() {
        return new com.android.billingclient.api.C1021v.a(null);
    }

    public final java.lang.String b() {
        return this.f12881a;
    }
}
