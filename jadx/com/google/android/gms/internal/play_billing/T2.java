package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T2 implements I1 {

    /* renamed from: a, reason: collision with root package name */
    static final I1 f15411a = new T2();

    private T2() {
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final boolean i(int i5) {
        return (i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? null : U2.ALTERNATIVE_BILLING_ACTION : U2.LOCAL_PURCHASES_UPDATED_ACTION : U2.PURCHASES_UPDATED_ACTION : U2.BROADCAST_ACTION_UNSPECIFIED) != null;
    }
}
