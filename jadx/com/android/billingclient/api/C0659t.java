package com.android.billingclient.api;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.android.billingclient.api.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0659t {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.J f9789a;

    /* renamed from: com.android.billingclient.api.t$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.J f9790a;

        /* synthetic */ a(y0 y0Var) {
        }

        public C0659t a() {
            if (this.f9790a != null) {
                return new C0659t(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public a b(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!"play_pass_subs".equals(bVar.c())) {
                    hashSet.add(bVar.c());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f9790a = com.google.android.gms.internal.play_billing.J.k(list);
            return this;
        }
    }

    /* renamed from: com.android.billingclient.api.t$b */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f9791a;

        /* renamed from: b, reason: collision with root package name */
        private final String f9792b;

        /* renamed from: com.android.billingclient.api.t$b$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private String f9793a;

            /* renamed from: b, reason: collision with root package name */
            private String f9794b;

            /* synthetic */ a(y0 y0Var) {
            }

            public b a() {
                if ("first_party".equals(this.f9794b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f9793a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (this.f9794b != null) {
                    return new b(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public a b(String str) {
                this.f9793a = str;
                return this;
            }

            public a c(String str) {
                this.f9794b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, y0 y0Var) {
            this.f9791a = aVar.f9793a;
            this.f9792b = aVar.f9794b;
        }

        public static a a() {
            return new a(null);
        }

        public final String b() {
            return this.f9791a;
        }

        public final String c() {
            return this.f9792b;
        }
    }

    /* synthetic */ C0659t(a aVar, y0 y0Var) {
        this.f9789a = aVar.f9790a;
    }

    public static a a() {
        return new a(null);
    }

    public final com.google.android.gms.internal.play_billing.J b() {
        return this.f9789a;
    }

    public final String c() {
        return ((b) this.f9789a.get(0)).c();
    }
}
