package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0655o {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f9730a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f9731b;

    /* renamed from: com.android.billingclient.api.o$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f9732a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9733b;

        private a() {
        }

        public C0655o a() {
            if (!this.f9732a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new C0655o(true, this.f9733b);
        }

        public a b() {
            this.f9732a = true;
            return this;
        }
    }

    private C0655o(boolean z5, boolean z6) {
        this.f9730a = z5;
        this.f9731b = z6;
    }

    public static a c() {
        return new a();
    }

    boolean a() {
        return this.f9730a;
    }

    boolean b() {
        return this.f9731b;
    }
}
