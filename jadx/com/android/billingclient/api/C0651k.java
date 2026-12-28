package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0651k {

    /* renamed from: a, reason: collision with root package name */
    private String f9693a;

    /* renamed from: com.android.billingclient.api.k$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f9694a;

        /* synthetic */ a(n0 n0Var) {
        }

        public C0651k a() {
            String str = this.f9694a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C0651k c0651k = new C0651k(null);
            c0651k.f9693a = str;
            return c0651k;
        }

        public a b(String str) {
            this.f9694a = str;
            return this;
        }
    }

    /* synthetic */ C0651k(n0 n0Var) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f9693a;
    }
}
