package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1015o {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f12813a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12814b;

    /* renamed from: com.android.billingclient.api.o$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f12815a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f12816b;

        private a() {
        }

        public com.android.billingclient.api.C1015o a() {
            if (!this.f12815a) {
                throw new java.lang.IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new com.android.billingclient.api.C1015o(true, this.f12816b);
        }

        public com.android.billingclient.api.C1015o.a b() {
            this.f12815a = true;
            return this;
        }
    }

    private C1015o(boolean z9, boolean z10) {
        this.f12813a = z9;
        this.f12814b = z10;
    }

    public static com.android.billingclient.api.C1015o.a c() {
        return new com.android.billingclient.api.C1015o.a();
    }

    boolean a() {
        return this.f12813a;
    }

    boolean b() {
        return this.f12814b;
    }
}
