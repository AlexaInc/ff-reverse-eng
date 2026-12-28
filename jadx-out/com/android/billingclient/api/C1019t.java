package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1019t {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.J f12872a;

    /* renamed from: com.android.billingclient.api.t$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.J f12873a;

        /* synthetic */ a(com.android.billingclient.api.y0 y0Var) {
        }

        public com.android.billingclient.api.C1019t a() {
            if (this.f12873a != null) {
                return new com.android.billingclient.api.C1019t(this, null);
            }
            throw new java.lang.IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public com.android.billingclient.api.C1019t.a b(java.util.List list) {
            if (list == null || list.isEmpty()) {
                throw new java.lang.IllegalArgumentException("Product list cannot be empty.");
            }
            java.util.HashSet hashSet = new java.util.HashSet();
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                com.android.billingclient.api.C1019t.b bVar = (com.android.billingclient.api.C1019t.b) it.next();
                if (!"play_pass_subs".equals(bVar.c())) {
                    hashSet.add(bVar.c());
                }
            }
            if (hashSet.size() > 1) {
                throw new java.lang.IllegalArgumentException("All products should be of the same product type.");
            }
            this.f12873a = com.google.android.gms.internal.play_billing.J.k(list);
            return this;
        }
    }

    /* renamed from: com.android.billingclient.api.t$b */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f12874a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f12875b;

        /* renamed from: com.android.billingclient.api.t$b$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private java.lang.String f12876a;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f12877b;

            /* synthetic */ a(com.android.billingclient.api.y0 y0Var) {
            }

            public com.android.billingclient.api.C1019t.b a() {
                if ("first_party".equals(this.f12877b)) {
                    throw new java.lang.IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f12876a == null) {
                    throw new java.lang.IllegalArgumentException("Product id must be provided.");
                }
                if (this.f12877b != null) {
                    return new com.android.billingclient.api.C1019t.b(this, null);
                }
                throw new java.lang.IllegalArgumentException("Product type must be provided.");
            }

            public com.android.billingclient.api.C1019t.b.a b(java.lang.String str) {
                this.f12876a = str;
                return this;
            }

            public com.android.billingclient.api.C1019t.b.a c(java.lang.String str) {
                this.f12877b = str;
                return this;
            }
        }

        /* synthetic */ b(com.android.billingclient.api.C1019t.b.a aVar, com.android.billingclient.api.y0 y0Var) {
            this.f12874a = aVar.f12876a;
            this.f12875b = aVar.f12877b;
        }

        public static com.android.billingclient.api.C1019t.b.a a() {
            return new com.android.billingclient.api.C1019t.b.a(null);
        }

        public final java.lang.String b() {
            return this.f12874a;
        }

        public final java.lang.String c() {
            return this.f12875b;
        }
    }

    /* synthetic */ C1019t(com.android.billingclient.api.C1019t.a aVar, com.android.billingclient.api.y0 y0Var) {
        this.f12872a = aVar.f12873a;
    }

    public static com.android.billingclient.api.C1019t.a a() {
        return new com.android.billingclient.api.C1019t.a(null);
    }

    public final com.google.android.gms.internal.play_billing.J b() {
        return this.f12872a;
    }

    public final java.lang.String c() {
        return ((com.android.billingclient.api.C1019t.b) this.f12872a.get(0)).c();
    }
}
