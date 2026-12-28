package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1009i {

    /* renamed from: a, reason: collision with root package name */
    private boolean f12745a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f12746b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f12747c;

    /* renamed from: d, reason: collision with root package name */
    private com.android.billingclient.api.C1009i.c f12748d;

    /* renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.J f12749e;

    /* renamed from: f, reason: collision with root package name */
    private java.util.ArrayList f12750f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f12751g;

    /* renamed from: com.android.billingclient.api.i$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f12752a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f12753b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.List f12754c;

        /* renamed from: d, reason: collision with root package name */
        private java.util.ArrayList f12755d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f12756e;

        /* renamed from: f, reason: collision with root package name */
        private com.android.billingclient.api.C1009i.c.a f12757f;

        /* synthetic */ a(com.android.billingclient.api.i0 i0Var) {
            com.android.billingclient.api.C1009i.c.a a9 = com.android.billingclient.api.C1009i.c.a();
            com.android.billingclient.api.C1009i.c.a.b(a9);
            this.f12757f = a9;
        }

        public com.android.billingclient.api.C1009i a() {
            java.util.ArrayList arrayList = this.f12755d;
            boolean z9 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            java.util.List list = this.f12754c;
            boolean z10 = (list == null || list.isEmpty()) ? false : true;
            if (!z9 && !z10) {
                throw new java.lang.IllegalArgumentException("Details of the products must be provided.");
            }
            if (z9 && z10) {
                throw new java.lang.IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            com.android.billingclient.api.i0 i0Var = null;
            if (!z9) {
                java.util.List list2 = this.f12754c;
                if (list2 != null) {
                    java.util.Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((com.android.billingclient.api.C1009i.b) it.next()) == null) {
                            throw new java.lang.IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f12755d.contains(null)) {
                    throw new java.lang.IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f12755d.size() > 1) {
                    android.support.v4.media.session.b.a(this.f12755d.get(0));
                    throw null;
                }
            }
            com.android.billingclient.api.C1009i c1009i = new com.android.billingclient.api.C1009i(i0Var);
            if (z9) {
                android.support.v4.media.session.b.a(this.f12755d.get(0));
                throw null;
            }
            c1009i.f12745a = z10 && !((com.android.billingclient.api.C1009i.b) this.f12754c.get(0)).b().i().isEmpty();
            c1009i.f12746b = this.f12752a;
            c1009i.f12747c = this.f12753b;
            c1009i.f12748d = this.f12757f.a();
            java.util.ArrayList arrayList2 = this.f12755d;
            c1009i.f12750f = arrayList2 != null ? new java.util.ArrayList(arrayList2) : new java.util.ArrayList();
            c1009i.f12751g = this.f12756e;
            java.util.List list3 = this.f12754c;
            c1009i.f12749e = list3 != null ? com.google.android.gms.internal.play_billing.J.k(list3) : com.google.android.gms.internal.play_billing.J.l();
            return c1009i;
        }

        public com.android.billingclient.api.C1009i.a b(boolean z9) {
            this.f12756e = z9;
            return this;
        }

        public com.android.billingclient.api.C1009i.a c(java.lang.String str) {
            this.f12752a = str;
            return this;
        }

        public com.android.billingclient.api.C1009i.a d(java.lang.String str) {
            this.f12753b = str;
            return this;
        }

        public com.android.billingclient.api.C1009i.a e(java.util.List list) {
            this.f12754c = new java.util.ArrayList(list);
            return this;
        }
    }

    /* renamed from: com.android.billingclient.api.i$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final com.android.billingclient.api.C1016p f12758a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f12759b;

        /* renamed from: com.android.billingclient.api.i$b$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private com.android.billingclient.api.C1016p f12760a;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f12761b;

            /* synthetic */ a(com.android.billingclient.api.i0 i0Var) {
            }

            public com.android.billingclient.api.C1009i.b a() {
                com.google.android.gms.internal.play_billing.AbstractC1590w.c(this.f12760a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new com.android.billingclient.api.C1009i.b(this, null);
            }

            public com.android.billingclient.api.C1009i.b.a b(java.lang.String str) {
                if (android.text.TextUtils.isEmpty(str)) {
                    throw new java.lang.IllegalArgumentException("offerToken can not be empty");
                }
                this.f12761b = str;
                return this;
            }

            public com.android.billingclient.api.C1009i.b.a c(com.android.billingclient.api.C1016p c1016p) {
                this.f12760a = c1016p;
                if (c1016p.c() != null) {
                    c1016p.c().getClass();
                    com.android.billingclient.api.C1016p.b c9 = c1016p.c();
                    if (c9.b() != null) {
                        this.f12761b = c9.b();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(com.android.billingclient.api.C1009i.b.a aVar, com.android.billingclient.api.i0 i0Var) {
            this.f12758a = aVar.f12760a;
            this.f12759b = aVar.f12761b;
        }

        public static com.android.billingclient.api.C1009i.b.a a() {
            return new com.android.billingclient.api.C1009i.b.a(null);
        }

        public final com.android.billingclient.api.C1016p b() {
            return this.f12758a;
        }

        public final java.lang.String c() {
            return this.f12759b;
        }
    }

    /* renamed from: com.android.billingclient.api.i$c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f12762a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f12763b;

        /* renamed from: c, reason: collision with root package name */
        private int f12764c = 0;

        /* renamed from: com.android.billingclient.api.i$c$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private java.lang.String f12765a;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f12766b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f12767c;

            /* renamed from: d, reason: collision with root package name */
            private int f12768d = 0;

            /* synthetic */ a(com.android.billingclient.api.i0 i0Var) {
            }

            static /* synthetic */ com.android.billingclient.api.C1009i.c.a b(com.android.billingclient.api.C1009i.c.a aVar) {
                aVar.f12767c = true;
                return aVar;
            }

            public com.android.billingclient.api.C1009i.c a() {
                boolean z9 = true;
                com.android.billingclient.api.i0 i0Var = null;
                if (android.text.TextUtils.isEmpty(this.f12765a) && android.text.TextUtils.isEmpty(null)) {
                    z9 = false;
                }
                boolean isEmpty = android.text.TextUtils.isEmpty(this.f12766b);
                if (z9 && !isEmpty) {
                    throw new java.lang.IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f12767c && !z9 && isEmpty) {
                    throw new java.lang.IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                com.android.billingclient.api.C1009i.c cVar = new com.android.billingclient.api.C1009i.c(i0Var);
                cVar.f12762a = this.f12765a;
                cVar.f12764c = this.f12768d;
                cVar.f12763b = this.f12766b;
                return cVar;
            }
        }

        /* synthetic */ c(com.android.billingclient.api.i0 i0Var) {
        }

        public static com.android.billingclient.api.C1009i.c.a a() {
            return new com.android.billingclient.api.C1009i.c.a(null);
        }

        final int b() {
            return this.f12764c;
        }

        final java.lang.String c() {
            return this.f12762a;
        }

        final java.lang.String d() {
            return this.f12763b;
        }
    }

    /* synthetic */ C1009i(com.android.billingclient.api.i0 i0Var) {
    }

    public static com.android.billingclient.api.C1009i.a a() {
        return new com.android.billingclient.api.C1009i.a(null);
    }

    public int b() {
        return 0;
    }

    public final int c() {
        return this.f12748d.b();
    }

    public long d() {
        return 0L;
    }

    final com.android.billingclient.api.C1010j e() {
        com.android.billingclient.api.C1016p.b bVar;
        if (this.f12749e.isEmpty()) {
            return com.android.billingclient.api.m0.f12793i;
        }
        com.android.billingclient.api.C1009i.b bVar2 = (com.android.billingclient.api.C1009i.b) this.f12749e.get(0);
        for (int i9 = 1; i9 < this.f12749e.size(); i9++) {
            com.android.billingclient.api.C1009i.b bVar3 = (com.android.billingclient.api.C1009i.b) this.f12749e.get(i9);
            if (!bVar3.b().f().equals(bVar2.b().f()) && !bVar3.b().f().equals("play_pass_subs")) {
                return com.android.billingclient.api.m0.a(5, "All products should have same ProductType.");
            }
        }
        java.lang.String i10 = bVar2.b().i();
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.HashSet hashSet = new java.util.HashSet();
        com.google.android.gms.internal.play_billing.J j9 = this.f12749e;
        int size = j9.size();
        for (int i11 = 0; i11 < size; i11++) {
            com.android.billingclient.api.C1009i.b bVar4 = (com.android.billingclient.api.C1009i.b) j9.get(i11);
            if (bVar4.b().g() != null && bVar4.c() == null) {
                return com.android.billingclient.api.m0.a(5, java.lang.String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", bVar4.b().e()));
            }
            if (hashMap.containsKey(bVar4.b().e())) {
                return com.android.billingclient.api.m0.a(5, java.lang.String.format("ProductId can not be duplicated. Invalid product id: %s.", bVar4.b().e()));
            }
            hashMap.put(bVar4.b().e(), bVar4);
            if (!bVar2.b().f().equals("play_pass_subs") && !bVar4.b().f().equals("play_pass_subs") && !i10.equals(bVar4.b().i())) {
                return com.android.billingclient.api.m0.a(5, "All products must have the same package name.");
            }
        }
        java.util.Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            java.lang.String str = (java.lang.String) it.next();
            if (hashMap.containsKey(str)) {
                return com.android.billingclient.api.m0.a(5, java.lang.String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        java.util.List d9 = bVar2.b().d();
        java.lang.String c9 = bVar2.c();
        if (c9 != null && d9 != null) {
            java.util.Iterator it2 = d9.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    bVar = null;
                    break;
                }
                bVar = (com.android.billingclient.api.C1016p.b) it2.next();
                if (c9.equals(bVar.b())) {
                    break;
                }
            }
            if (bVar != null && bVar.e() != null) {
                return com.android.billingclient.api.m0.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return com.android.billingclient.api.m0.f12793i;
    }

    public final java.lang.String f() {
        return this.f12746b;
    }

    public final java.lang.String g() {
        return this.f12747c;
    }

    public java.lang.String h() {
        return null;
    }

    public final java.lang.String i() {
        return this.f12748d.c();
    }

    public final java.lang.String j() {
        return this.f12748d.d();
    }

    public final java.util.ArrayList k() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(this.f12750f);
        return arrayList;
    }

    public final java.util.List l() {
        return this.f12749e;
    }

    public final boolean t() {
        return this.f12751g;
    }

    final boolean u() {
        if (this.f12746b != null || this.f12747c != null || this.f12748d.d() != null || this.f12748d.b() != 0 || this.f12745a || this.f12751g) {
            return true;
        }
        com.google.android.gms.internal.play_billing.J j9 = this.f12749e;
        if (j9 != null) {
            int size = j9.size();
            for (int i9 = 0; i9 < size; i9++) {
            }
        }
        return false;
    }
}
