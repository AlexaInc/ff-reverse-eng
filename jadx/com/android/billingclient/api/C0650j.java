package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0650j {

    /* renamed from: a, reason: collision with root package name */
    private int f9686a;

    /* renamed from: b, reason: collision with root package name */
    private int f9687b;

    /* renamed from: c, reason: collision with root package name */
    private String f9688c;

    /* renamed from: com.android.billingclient.api.j$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f9689a;

        /* renamed from: b, reason: collision with root package name */
        private int f9690b = 0;

        /* renamed from: c, reason: collision with root package name */
        private String f9691c = "";

        /* synthetic */ a(l0 l0Var) {
        }

        public C0650j a() {
            C0650j c0650j = new C0650j();
            c0650j.f9686a = this.f9689a;
            c0650j.f9687b = this.f9690b;
            c0650j.f9688c = this.f9691c;
            return c0650j;
        }

        public a b(String str) {
            this.f9691c = str;
            return this;
        }

        public a c(int i5) {
            this.f9690b = i5;
            return this;
        }

        public a d(int i5) {
            this.f9689a = i5;
            return this;
        }
    }

    public static a d() {
        return new a(null);
    }

    public String a() {
        return this.f9688c;
    }

    public int b() {
        return this.f9687b;
    }

    public int c() {
        return this.f9686a;
    }

    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.Q.j(this.f9686a) + ", Debug Message: " + this.f9688c;
    }
}
