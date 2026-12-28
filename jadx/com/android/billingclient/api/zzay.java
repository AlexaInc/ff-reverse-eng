package com.android.billingclient.api;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.C0650j;
import com.google.android.gms.internal.play_billing.N2;
import com.google.android.gms.internal.play_billing.U2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class zzay extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0645g f9812a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i5, Bundle bundle) {
        C0650j.a d5 = C0650j.d();
        d5.d(i5);
        if (i5 != 0) {
            if (bundle == null) {
                this.f9812a.C(null, m0.f9709h, N2.NULL_BUNDLE_IN_ALTERNATIVE_BILLING_ONLY_INFORMATION_DIALOG_RECEIVER, null);
                return;
            }
            d5.b(com.google.android.gms.internal.play_billing.Q.i(bundle, "BillingClient"));
            int i6 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            C0645g c0645g = this.f9812a;
            N2 b5 = i6 != 0 ? N2.b(i6) : N2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            C0650j a5 = d5.a();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i7 = j0.f9692a;
            c0645g.D(j0.b(b5, 16, a5, string, U2.BROADCAST_ACTION_UNSPECIFIED));
        }
        d5.a();
        throw null;
    }
}
