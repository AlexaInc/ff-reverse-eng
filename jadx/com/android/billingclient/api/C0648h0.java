package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.android.billingclient.api.AbstractC0641e;
import com.google.android.gms.internal.play_billing.AbstractC1235x0;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.InterfaceC1171j;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.K3;
import com.google.android.gms.internal.play_billing.M3;
import com.google.android.gms.internal.play_billing.N2;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.U2;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.android.billingclient.api.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0648h0 extends C0645g {

    /* renamed from: K, reason: collision with root package name */
    private final Context f9657K;

    /* renamed from: L, reason: collision with root package name */
    private volatile int f9658L;

    /* renamed from: M, reason: collision with root package name */
    private volatile InterfaceC1171j f9659M;

    /* renamed from: N, reason: collision with root package name */
    private volatile ServiceConnectionC0644f0 f9660N;

    /* renamed from: O, reason: collision with root package name */
    private volatile ScheduledExecutorService f9661O;

    C0648h0(String str, Context context, k0 k0Var, ExecutorService executorService, AbstractC0641e.a aVar) {
        super(null, context, null, null, aVar);
        this.f9658L = 0;
        this.f9657K = context;
    }

    private final synchronized void O0() {
        if (d1()) {
            com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            T0(26);
            return;
        }
        if (this.f9658L == 1) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f9658L == 3) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            S0(N2.BILLING_CLIENT_CLOSED, 26, m0.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f9658L = 1;
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f9660N = new ServiceConnectionC0644f0(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f9657K;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        N2 n22 = N2.REASON_UNSPECIFIED;
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            n22 = N2.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    n22 = N2.BILLING_SERVICE_BLOCKED;
                    com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f9660N, 1)) {
                        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        n22 = N2.BILLING_SERVICE_BLOCKED;
                        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f9658L = 0;
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service unavailable on device.");
        S0(n22, 26, m0.a(2, "Billing Override Service unavailable on device."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P0(int i5) {
        return i5 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0650j Q0(int i5, int i6) {
        C0650j a5 = m0.a(i6, "Billing override value was set by a license tester.");
        S0(N2.LICENSE_TESTER_BILLING_OVERRIDE, i5, a5);
        return a5;
    }

    private final com.google.android.gms.internal.play_billing.C0 R0(final int i5) {
        if (d1()) {
            return P3.a(new M3() { // from class: com.android.billingclient.api.Y
                @Override // com.google.android.gms.internal.play_billing.M3
                public final Object a(K3 k32) {
                    return C0648h0.f1(C0648h0.this, i5, k32);
                }
            });
        }
        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service is not ready.");
        S0(N2.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, m0.a(-1, "Billing Override Service connection is disconnected."));
        return AbstractC1235x0.a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(N2 n22, int i5, C0650j c0650j) {
        int i6 = j0.f9692a;
        F2 b5 = j0.b(n22, i5, c0650j, null, U2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b5, "ApiFailure should not be null");
        A0().b(b5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(int i5) {
        int i6 = j0.f9692a;
        K2 c5 = j0.c(i5, U2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c5, "ApiSuccess should not be null");
        A0().h(c5);
    }

    private final void U0(int i5, V.a aVar, Runnable runnable) {
        AbstractC1235x0.c(AbstractC1235x0.b(R0(i5), 28500L, TimeUnit.MILLISECONDS, j1()), new C0640d0(this, i5, aVar, runnable), j());
    }

    public static /* synthetic */ Object f1(C0648h0 c0648h0, int i5, K3 k32) {
        try {
            if (c0648h0.f9659M == null) {
                throw null;
            }
            c0648h0.f9659M.j1(c0648h0.f9657K.getPackageName(), i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? i5 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW", new BinderC0642e0(k32));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e5) {
            c0648h0.S0(N2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, m0.f9701F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An error occurred while retrieving billing override.", e5);
            k32.b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    private final int i1(com.google.android.gms.internal.play_billing.C0 c02) {
        try {
            return ((Integer) c02.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e5) {
            S0(N2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, m0.f9701F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e5);
            return 0;
        } catch (Exception e6) {
            if (e6 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            S0(N2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, m0.f9701F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An error occurred while retrieving billing override.", e6);
            return 0;
        }
    }

    private final synchronized ScheduledExecutorService j1() {
        try {
            if (this.f9661O == null) {
                this.f9661O = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9661O;
    }

    @Override // com.android.billingclient.api.C0645g, com.android.billingclient.api.AbstractC0641e
    public final void a(final C0635b c0635b, final InterfaceC0637c interfaceC0637c) {
        Objects.requireNonNull(interfaceC0637c);
        U0(3, new V.a() { // from class: com.android.billingclient.api.Z
            @Override // V.a
            public final void accept(Object obj) {
                InterfaceC0637c.this.a((C0650j) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.a0
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.g*/.a(c0635b, interfaceC0637c);
            }
        });
    }

    @Override // com.android.billingclient.api.C0645g, com.android.billingclient.api.AbstractC0641e
    public final void b(final C0651k c0651k, final InterfaceC0652l interfaceC0652l) {
        U0(4, new V.a() { // from class: com.android.billingclient.api.W
            @Override // V.a
            public final void accept(Object obj) {
                InterfaceC0652l.this.a((C0650j) obj, c0651k.a());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.X
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.g*/.b(c0651k, interfaceC0652l);
            }
        });
    }

    @Override // com.android.billingclient.api.C0645g, com.android.billingclient.api.AbstractC0641e
    public final C0650j d(final Activity activity, final C0649i c0649i) {
        V.a aVar = new V.a() { // from class: com.android.billingclient.api.b0
            @Override // V.a
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.g*/.D0((C0650j) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.c0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0650j d5;
                d5 = super/*com.android.billingclient.api.g*/.d(activity, c0649i);
                return d5;
            }
        };
        int i12 = i1(R0(2));
        if (P0(i12)) {
            C0650j Q02 = Q0(2, i12);
            aVar.accept(Q02);
            return Q02;
        }
        try {
            return (C0650j) callable.call();
        } catch (Exception e5) {
            N2 n22 = N2.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            C0650j c0650j = m0.f9709h;
            S0(n22, 2, c0650j);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An internal error occurred.", e5);
            return c0650j;
        }
    }

    public final synchronized boolean d1() {
        if (this.f9658L == 2 && this.f9659M != null) {
            if (this.f9660N != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.billingclient.api.C0645g, com.android.billingclient.api.AbstractC0641e
    public final void f(final C0659t c0659t, final InterfaceC0657q interfaceC0657q) {
        U0(7, new V.a() { // from class: com.android.billingclient.api.U
            @Override // V.a
            public final void accept(Object obj) {
                C0660u c0660u = new C0660u(new ArrayList(), new ArrayList());
                InterfaceC0657q.this.a((C0650j) obj, c0660u);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.V
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.g*/.f(c0659t, interfaceC0657q);
            }
        });
    }

    @Override // com.android.billingclient.api.C0645g, com.android.billingclient.api.AbstractC0641e
    public final void h(InterfaceC0647h interfaceC0647h) {
        O0();
        super.h(interfaceC0647h);
    }

    C0648h0(String str, C0655o c0655o, Context context, r0 r0Var, k0 k0Var, ExecutorService executorService, AbstractC0641e.a aVar) {
        super(null, c0655o, context, null, null, null, aVar);
        this.f9658L = 0;
        this.f9657K = context;
    }

    C0648h0(String str, C0655o c0655o, Context context, InterfaceC0658s interfaceC0658s, K k5, k0 k0Var, ExecutorService executorService, AbstractC0641e.a aVar) {
        super(null, c0655o, context, interfaceC0658s, null, null, null, aVar);
        this.f9658L = 0;
        this.f9657K = context;
    }
}
