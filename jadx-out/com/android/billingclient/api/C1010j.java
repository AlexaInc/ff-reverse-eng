package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1010j {

    /* renamed from: a, reason: collision with root package name */
    private int f12769a;

    /* renamed from: b, reason: collision with root package name */
    private int f12770b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f12771c;

    /* renamed from: com.android.billingclient.api.j$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f12772a;

        /* renamed from: b, reason: collision with root package name */
        private int f12773b = 0;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f12774c = "";

        /* synthetic */ a(com.android.billingclient.api.l0 l0Var) {
        }

        public com.android.billingclient.api.C1010j a() {
            com.android.billingclient.api.C1010j c1010j = new com.android.billingclient.api.C1010j();
            c1010j.f12769a = this.f12772a;
            c1010j.f12770b = this.f12773b;
            c1010j.f12771c = this.f12774c;
            return c1010j;
        }

        public com.android.billingclient.api.C1010j.a b(java.lang.String str) {
            this.f12774c = str;
            return this;
        }

        public com.android.billingclient.api.C1010j.a c(int i9) {
            this.f12773b = i9;
            return this;
        }

        public com.android.billingclient.api.C1010j.a d(int i9) {
            this.f12772a = i9;
            return this;
        }
    }

    public static com.android.billingclient.api.C1010j.a d() {
        return new com.android.billingclient.api.C1010j.a(null);
    }

    public java.lang.String a() {
        return this.f12771c;
    }

    public int b() {
        return this.f12770b;
    }

    public int c() {
        return this.f12769a;
    }

    public java.lang.String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.Q.j(this.f12769a) + ", Debug Message: " + this.f12771c;
    }
}
