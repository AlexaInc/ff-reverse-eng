package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class T2 implements com.google.android.gms.internal.play_billing.I1 {

    /* renamed from: a, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.I1 f18494a = new com.google.android.gms.internal.play_billing.T2();

    private T2() {
    }

    @Override // com.google.android.gms.internal.play_billing.I1
    public final boolean i(int i9) {
        return (i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? null : com.google.android.gms.internal.play_billing.U2.ALTERNATIVE_BILLING_ACTION : com.google.android.gms.internal.play_billing.U2.LOCAL_PURCHASES_UPDATED_ACTION : com.google.android.gms.internal.play_billing.U2.PURCHASES_UPDATED_ACTION : com.google.android.gms.internal.play_billing.U2.BROADCAST_ACTION_UNSPECIFIED) != null;
    }
}
