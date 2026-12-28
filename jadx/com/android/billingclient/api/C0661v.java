package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0661v {

    /* renamed from: a, reason: collision with root package name */
    private final String f9798a;

    /* renamed from: com.android.billingclient.api.v$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f9799a;

        /* synthetic */ a(z0 z0Var) {
        }

        public C0661v a() {
            if (this.f9799a != null) {
                return new C0661v(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f9799a = str;
            return this;
        }
    }

    /* synthetic */ C0661v(a aVar, z0 z0Var) {
        this.f9798a = aVar.f9799a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f9798a;
    }
}
