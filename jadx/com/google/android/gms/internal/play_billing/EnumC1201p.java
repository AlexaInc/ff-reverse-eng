package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
enum EnumC1201p {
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
    private static final M f15545X;

    /* renamed from: a, reason: collision with root package name */
    private final int f15562a;

    static {
        L l5 = new L();
        for (EnumC1201p enumC1201p : values()) {
            l5.a(Integer.valueOf(enumC1201p.f15562a), enumC1201p);
        }
        f15545X = l5.b();
    }

    EnumC1201p(int i5) {
        this.f15562a = i5;
    }

    static EnumC1201p a(int i5) {
        M m5 = f15545X;
        Integer valueOf = Integer.valueOf(i5);
        return !m5.containsKey(valueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC1201p) m5.get(valueOf);
    }
}
