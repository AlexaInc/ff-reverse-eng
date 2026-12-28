package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.C0650j;
import com.google.android.gms.internal.play_billing.C1228v1;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.N2;
import com.google.android.gms.internal.play_billing.U2;
import j$.util.Objects;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private boolean f9517a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f9518b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ D0 f9519c;

    C0(D0 d02, boolean z5) {
        Objects.requireNonNull(d02);
        this.f9519c = d02;
        this.f9518b = z5;
    }

    private final void c(Bundle bundle, C0650j c0650j, int i5, U2 u22, long j5, boolean z5) {
        k0 k0Var;
        k0 k0Var2;
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                k0Var2 = this.f9519c.f9525c;
                k0Var2.g(F2.C(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), C1228v1.a()), j5, z5);
            } else {
                k0Var = this.f9519c.f9525c;
                k0Var.g(j0.b(N2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i5, c0650j, null, u22), j5, z5);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f9517a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f9518b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f9517a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        C0 c02;
        try {
            try {
                if (this.f9517a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    c02 = this;
                    context.registerReceiver(c02, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f9518b ? 4 : 2);
                } else {
                    c02 = this;
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                c02.f9517a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        char c5;
        C0650j g5;
        InterfaceC0658s interfaceC0658s;
        k0 k0Var;
        k0 k0Var2;
        InterfaceC0658s interfaceC0658s2;
        InterfaceC0658s interfaceC0658s3;
        int intValue;
        k0 k0Var3;
        InterfaceC0658s interfaceC0658s4;
        InterfaceC0658s interfaceC0658s5;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                c5 = 0;
            }
            c5 = 65535;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                c5 = 2;
            }
            c5 = 65535;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                c5 = 1;
            }
            c5 = 65535;
        }
        U2 u22 = c5 != 0 ? c5 != 1 ? c5 != 2 ? U2.BROADCAST_ACTION_UNSPECIFIED : U2.ALTERNATIVE_BILLING_ACTION : U2.LOCAL_PURCHASES_UPDATED_ACTION : U2.PURCHASES_UPDATED_ACTION;
        U2 u23 = U2.LOCAL_PURCHASES_UPDATED_ACTION;
        int i5 = (u22.equals(u23) || u22.equals(U2.ALTERNATIVE_BILLING_ACTION)) ? 2 : u22.equals(U2.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Bundle is null.");
            D0 d02 = this.f9519c;
            k0Var3 = d02.f9525c;
            N2 n22 = N2.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            C0650j c0650j = m0.f9709h;
            k0Var3.b(j0.b(n22, i5, c0650j, null, u22));
            interfaceC0658s4 = d02.f9524b;
            if (interfaceC0658s4 != null) {
                interfaceC0658s5 = d02.f9524b;
                interfaceC0658s5.c(c0650j, null);
            }
        } else {
            if (i5 == 2) {
                int i6 = com.google.android.gms.internal.play_billing.Q.f15402a;
                C0650j.a d5 = C0650j.d();
                d5.d(com.google.android.gms.internal.play_billing.Q.b(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        com.google.android.gms.internal.play_billing.Q.l("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else if (obj instanceof Integer) {
                        intValue = ((Integer) obj).intValue();
                        d5.c(intValue);
                        d5.b(com.google.android.gms.internal.play_billing.Q.i(intent.getExtras(), "BillingBroadcastManager"));
                        g5 = d5.a();
                    } else {
                        com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                }
                intValue = 0;
                d5.c(intValue);
                d5.b(com.google.android.gms.internal.play_billing.Q.i(intent.getExtras(), "BillingBroadcastManager"));
                g5 = d5.a();
            } else {
                g5 = com.google.android.gms.internal.play_billing.Q.g(intent, "BillingBroadcastManager");
            }
            C0650j c0650j2 = g5;
            long j5 = extras.getLong("billingClientTransactionId", 0L);
            boolean z5 = extras.getBoolean("wasServiceAutoReconnected", false);
            if (u22.equals(U2.PURCHASES_UPDATED_ACTION) || u22.equals(u23)) {
                List k5 = com.google.android.gms.internal.play_billing.Q.k(extras);
                if (c0650j2.c() == 0) {
                    k0Var = this.f9519c.f9525c;
                    k0Var.f(j0.c(i5, u22), j5, z5);
                } else {
                    c(extras, c0650j2, i5, u22, j5, z5);
                }
                interfaceC0658s = this.f9519c.f9524b;
                interfaceC0658s.c(c0650j2, k5);
                return;
            }
            if (u22.equals(U2.ALTERNATIVE_BILLING_ACTION)) {
                if (c0650j2.c() != 0) {
                    c(extras, c0650j2, i5, u22, j5, z5);
                    interfaceC0658s3 = this.f9519c.f9524b;
                    interfaceC0658s3.c(c0650j2, com.google.android.gms.internal.play_billing.J.l());
                    return;
                }
                D0 d03 = this.f9519c;
                D0.a(d03);
                D0.e(d03);
                com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                D0 d04 = this.f9519c;
                k0Var2 = d04.f9525c;
                N2 n23 = N2.MISSING_USER_CHOICE_BILLING_LISTENER;
                C0650j c0650j3 = m0.f9709h;
                k0Var2.g(j0.b(n23, i5, c0650j3, null, u22), j5, z5);
                interfaceC0658s2 = d04.f9524b;
                interfaceC0658s2.c(c0650j3, com.google.android.gms.internal.play_billing.J.l());
            }
        }
    }
}
