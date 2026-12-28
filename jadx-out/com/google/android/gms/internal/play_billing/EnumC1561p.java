package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
enum EnumC1561p {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);


    /* renamed from: X, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.M f18628X;

    /* renamed from: a, reason: collision with root package name */
    private final int f18645a;

    static {
        com.google.android.gms.internal.play_billing.L l9 = new com.google.android.gms.internal.play_billing.L();
        for (com.google.android.gms.internal.play_billing.EnumC1561p enumC1561p : values()) {
            l9.a(java.lang.Integer.valueOf(enumC1561p.f18645a), enumC1561p);
        }
        f18628X = l9.b();
    }

    EnumC1561p(int i9) {
        this.f18645a = i9;
    }

    static com.google.android.gms.internal.play_billing.EnumC1561p a(int i9) {
        com.google.android.gms.internal.play_billing.M m9 = f18628X;
        java.lang.Integer valueOf = java.lang.Integer.valueOf(i9);
        return !m9.containsKey(valueOf) ? RESPONSE_CODE_UNSPECIFIED : (com.google.android.gms.internal.play_billing.EnumC1561p) m9.get(valueOf);
    }
}
