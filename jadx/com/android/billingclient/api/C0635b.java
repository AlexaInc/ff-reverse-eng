package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0635b {

    /* renamed from: a, reason: collision with root package name */
    private String f9603a;

    /* renamed from: com.android.billingclient.api.b$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f9604a;

        /* synthetic */ a(AbstractC0664y abstractC0664y) {
        }

        public C0635b a() {
            String str = this.f9604a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C0635b c0635b = new C0635b(null);
            c0635b.f9603a = str;
            return c0635b;
        }

        public a b(String str) {
            this.f9604a = str;
            return this;
        }
    }

    /* synthetic */ C0635b(AbstractC0664y abstractC0664y) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f9603a;
    }
}
