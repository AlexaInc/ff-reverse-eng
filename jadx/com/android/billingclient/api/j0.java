package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.AbstractC1242z;
import com.google.android.gms.internal.play_billing.D2;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.N2;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.U2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9692a = 0;

    static {
        int i5 = k0.f9695a;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + AbstractC1242z.b(exc.getMessage());
            int i5 = com.google.android.gms.internal.play_billing.Q.f15402a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static F2 b(N2 n22, int i5, C0650j c0650j, String str, U2 u22) {
        try {
            L2 H5 = P2.H();
            H5.w(c0650j.c());
            H5.t(c0650j.a());
            if (c0650j.b() != 0) {
                H5.u(c0650j.b());
            }
            if (n22 != null) {
                H5.v(n22);
            }
            if (str != null) {
                H5.s(str);
            }
            D2 K5 = F2.K();
            K5.t(H5);
            K5.x(i5);
            if (!u22.equals(U2.BROADCAST_ACTION_UNSPECIFIED)) {
                K5.s(u22);
            }
            return (F2) K5.g();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static K2 c(int i5, U2 u22) {
        try {
            H2 I5 = K2.I();
            I5.w(i5);
            if (!u22.equals(U2.BROADCAST_ACTION_UNSPECIFIED)) {
                I5.s(u22);
            }
            return (K2) I5.g();
        } catch (Exception e5) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to create logging payload", e5);
            return null;
        }
    }
}
