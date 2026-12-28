package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.AbstractC0641e;
import com.android.billingclient.api.C0649i;
import com.android.billingclient.api.C0656p;
import com.android.billingclient.api.C0659t;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.play_billing.AbstractC1196o;
import com.google.android.gms.internal.play_billing.AbstractC1235x0;
import com.google.android.gms.internal.play_billing.C1126a;
import com.google.android.gms.internal.play_billing.C1135b3;
import com.google.android.gms.internal.play_billing.C1155f3;
import com.google.android.gms.internal.play_billing.C1170i3;
import com.google.android.gms.internal.play_billing.C1238y;
import com.google.android.gms.internal.play_billing.D2;
import com.google.android.gms.internal.play_billing.D3;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.F3;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.InterfaceC1141d;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.K3;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.M3;
import com.google.android.gms.internal.play_billing.N0;
import com.google.android.gms.internal.play_billing.N2;
import com.google.android.gms.internal.play_billing.O0;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.U2;
import com.google.android.gms.internal.play_billing.Z2;
import d1.C1453a;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.android.billingclient.api.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0645g extends AbstractC0641e {

    /* renamed from: A, reason: collision with root package name */
    private boolean f9621A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f9622B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f9623C;

    /* renamed from: D, reason: collision with root package name */
    private C0655o f9624D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f9625E;

    /* renamed from: F, reason: collision with root package name */
    private boolean f9626F;

    /* renamed from: G, reason: collision with root package name */
    private volatile InterfaceC0647h f9627G;

    /* renamed from: H, reason: collision with root package name */
    private ExecutorService f9628H;

    /* renamed from: I, reason: collision with root package name */
    private final Long f9629I;

    /* renamed from: J, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.B f9630J;

    /* renamed from: a, reason: collision with root package name */
    private final Object f9631a;

    /* renamed from: b, reason: collision with root package name */
    private volatile int f9632b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9633c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9634d;

    /* renamed from: e, reason: collision with root package name */
    private final Handler f9635e;

    /* renamed from: f, reason: collision with root package name */
    private volatile D0 f9636f;

    /* renamed from: g, reason: collision with root package name */
    private Context f9637g;

    /* renamed from: h, reason: collision with root package name */
    private k0 f9638h;

    /* renamed from: i, reason: collision with root package name */
    private volatile InterfaceC1141d f9639i;

    /* renamed from: j, reason: collision with root package name */
    private volatile Q f9640j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f9641k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f9642l;

    /* renamed from: m, reason: collision with root package name */
    private int f9643m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9644n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9645o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9646p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9647q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9648r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f9649s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f9650t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f9651u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f9652v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f9653w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f9654x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f9655y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f9656z;

    C0645g(String str, Context context, k0 k0Var, ExecutorService executorService, AbstractC0641e.a aVar) {
        this.f9631a = new Object();
        this.f9632b = 0;
        this.f9635e = new Handler(Looper.getMainLooper());
        this.f9643m = 0;
        Long valueOf = Long.valueOf(new Random().nextLong());
        this.f9629I = valueOf;
        this.f9630J = AbstractC1196o.a();
        this.f9633c = C1453a.f18357a;
        String i02 = i0();
        this.f9634d = i02;
        this.f9637g = context.getApplicationContext();
        Z2 M5 = C1135b3.M();
        M5.B(C1453a.f18357a);
        if (i02 != null) {
            M5.D(i02);
        }
        M5.y(this.f9637g.getPackageName());
        M5.v(valueOf.longValue());
        M5.A(aVar.f9618f);
        M5.s(Build.VERSION.SDK_INT);
        M5.x(772604006L);
        try {
            M5.t(this.f9637g.getPackageManager().getPackageInfo(this.f9637g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        this.f9638h = new o0(this.f9637g, (C1135b3) M5.g());
        this.f9637g.getPackageName();
        this.f9625E = aVar.f9618f;
    }

    private final void A(InterfaceC0652l interfaceC0652l, String str, C0650j c0650j, N2 n22, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", str2, exc);
        p0(n22, 4, c0650j, j0.a(exc));
        interfaceC0652l.a(c0650j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(InterfaceC0653m interfaceC0653m, C0650j c0650j, N2 n22, Exception exc) {
        p0(n22, 25, c0650j, j0.a(exc));
        interfaceC0653m.a(c0650j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(InterfaceC0639d interfaceC0639d, C0650j c0650j, N2 n22, Exception exc) {
        p0(n22, 16, c0650j, j0.a(exc));
        interfaceC0639d.a(c0650j);
    }

    static /* bridge */ /* synthetic */ C0650j C0(Exception exc) {
        return exc instanceof DeadObjectException ? m0.f9711j : m0.f9709h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(F2 f22) {
        try {
            this.f9638h.k(f22, this.f9643m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void E(F2 f22, long j5, boolean z5) {
        try {
            this.f9638h.a(f22, this.f9643m, j5, z5);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(K2 k22) {
        try {
            this.f9638h.d(k22, this.f9643m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(N2 n22, C0650j c0650j, int i5) {
        try {
            int i6 = j0.f9692a;
            D2 d22 = (D2) j0.b(n22, 6, c0650j, null, U2.BROADCAST_ACTION_UNSPECIFIED).p();
            D3 G5 = F3.G();
            G5.s(i5 > 0);
            G5.t(i5);
            d22.w(G5);
            D((F2) d22.g());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(int i5) {
        synchronized (this.f9631a) {
            try {
                if (this.f9632b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Setting clientState from " + N(this.f9632b) + " to " + N(i5));
                this.f9632b = i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object H0(C0645g c0645g, int i5, K3 k32) {
        c0645g.I(new N(c0645g, k32), i5);
        return "reconnectIfNeeded";
    }

    private final void I(InterfaceC0647h interfaceC0647h, int i5) {
        N2 n22;
        C0650j c0650j;
        C0650j c0650j2;
        synchronized (this.f9631a) {
            try {
                if (M()) {
                    c0650j = d0(i5);
                } else {
                    if (this.f9632b == 1) {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Client is already in the process of connecting to billing service.");
                        N2 n23 = N2.BILLING_CLIENT_CONNECTING;
                        c0650j2 = m0.f9705d;
                        G(n23, c0650j2, i5);
                    } else if (this.f9632b == 3) {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        N2 n24 = N2.BILLING_CLIENT_CLOSED;
                        c0650j2 = m0.f9711j;
                        G(n24, c0650j2, i5);
                    } else {
                        H(1);
                        if (i5 == 0) {
                            this.f9627G = interfaceC0647h;
                            i5 = 0;
                        }
                        J();
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Starting in-app billing setup.");
                        this.f9640j = new Q(this, interfaceC0647h, i5, null);
                        this.f9640j.c();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
                        List<ResolveInfo> queryIntentServices = this.f9637g.getPackageManager().queryIntentServices(intent, 0);
                        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                            n22 = N2.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE) || str2 == null) {
                                    n22 = N2.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f9633c);
                                    synchronized (this.f9631a) {
                                        try {
                                            if (this.f9632b == 2) {
                                                c0650j = d0(i5);
                                            } else if (this.f9632b != 1) {
                                                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                N2 n25 = N2.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                c0650j2 = m0.f9711j;
                                                G(n25, c0650j2, i5);
                                            } else {
                                                Q q5 = this.f9640j;
                                                if ((i5 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f9637g.bindService(intent2, q5, 1) : this.f9637g.bindService(intent2, 1, j(), q5)) {
                                                    com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Service was bonded successfully.");
                                                    c0650j = null;
                                                } else {
                                                    n22 = N2.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                n22 = N2.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        H(0);
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Billing service unavailable on device.");
                        C0650j c0650j3 = m0.f9703b;
                        G(n22, c0650j3, i5);
                        c0650j = c0650j3;
                    }
                    c0650j = c0650j2;
                }
            } finally {
            }
        }
        if (c0650j != null) {
            interfaceC0647h.i(c0650j);
        }
    }

    public static /* synthetic */ Object I0(C0645g c0645g, InterfaceC0652l interfaceC0652l, C0651k c0651k) {
        if (c0645g.L(30000L)) {
            c0645g.y(c0651k, interfaceC0652l);
            return null;
        }
        N2 n22 = N2.SERVICE_CONNECTION_NOT_READY;
        C0650j c0650j = m0.f9711j;
        c0645g.n0(n22, 4, c0650j);
        interfaceC0652l.a(c0650j, c0651k.a());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void J() {
        synchronized (this.f9631a) {
            if (this.f9640j != null) {
                try {
                    this.f9637g.unbindService(this.f9640j);
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "There was an exception while unbinding service!", th);
                        this.f9639i = null;
                        this.f9640j = null;
                    } finally {
                        this.f9639i = null;
                        this.f9640j = null;
                    }
                }
            }
        }
    }

    public static /* synthetic */ Object J0(C0645g c0645g, InterfaceC0657q interfaceC0657q, C0659t c0659t) {
        if (!c0645g.L(30000L)) {
            N2 n22 = N2.SERVICE_CONNECTION_NOT_READY;
            C0650j c0650j = m0.f9711j;
            c0645g.n0(n22, 7, c0650j);
            interfaceC0657q.a(c0650j, new C0660u(com.google.android.gms.internal.play_billing.J.l(), com.google.android.gms.internal.play_billing.J.l()));
            return null;
        }
        if (c0645g.f9651u) {
            S x02 = c0645g.x0(c0659t);
            interfaceC0657q.a(m0.a(x02.a(), x02.b()), new C0660u(x02.c(), x02.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Querying product details is not supported.");
        N2 n23 = N2.PRODUCT_DETAILS_NOT_SUPPORTED;
        C0650j c0650j2 = m0.f9719r;
        c0645g.n0(n23, 7, c0650j2);
        interfaceC0657q.a(c0650j2, new C0660u(com.google.android.gms.internal.play_billing.J.l(), com.google.android.gms.internal.play_billing.J.l()));
        return null;
    }

    private final boolean K(long j5) {
        try {
            C0650j c0650j = (C0650j) f0(1).get(Build.VERSION.SDK_INT < 29 ? 0L : 3000L, TimeUnit.MILLISECONDS);
            if (c0650j.c() == 0) {
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection succeeded with result: " + c0650j.c());
            } else {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Reconnection failed with result: " + c0650j.c());
            }
        } catch (Exception e5) {
            if (e5 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error during reconnection attempt: ", e5);
        }
        return M();
    }

    public static /* synthetic */ Object K0(C0645g c0645g, InterfaceC0637c interfaceC0637c, C0635b c0635b) {
        c0645g.g0(interfaceC0637c, c0635b);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L(long j5) {
        long max;
        C1238y b5 = C1238y.b(this.f9630J);
        long j6 = 30000;
        for (int i5 = 1; i5 <= 3; i5++) {
            try {
                max = Math.max(0L, j6);
            } catch (Exception e5) {
                if (e5 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error during reconnection attempt: ", e5);
            }
            if (max <= 0) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "No time remaining for reconnection attempt.");
                return M();
            }
            C0650j c0650j = (C0650j) f0(i5).get(max, TimeUnit.MILLISECONDS);
            if (c0650j.c() == 0) {
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection succeeded with result: " + c0650j.c());
                return M();
            }
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Reconnection failed with result: " + c0650j.c());
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            j6 = 30000 - b5.a(timeUnit);
            long pow = ((long) Math.pow(2.0d, i5 - 1)) * 1000;
            if (j6 < pow) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Reconnection failed due to timeout limit reached.");
                return M();
            }
            if (i5 < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j6 = 30000 - b5.a(timeUnit);
                } catch (InterruptedException e6) {
                    Thread.currentThread().interrupt();
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error sleeping during reconnection attempt: ", e6);
                }
            }
        }
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Max retries reached.");
        return M();
    }

    private final boolean M() {
        boolean z5;
        synchronized (this.f9631a) {
            try {
                z5 = false;
                if (this.f9632b == 2 && this.f9639i != null && this.f9640j != null) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    private static final String N(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED";
    }

    static /* bridge */ /* synthetic */ void Q(C0645g c0645g, int i5) {
        c0645g.f9643m = i5;
        c0645g.f9623C = i5 >= 26;
        c0645g.f9622B = i5 >= 24;
        c0645g.f9621A = i5 >= 23;
        c0645g.f9656z = i5 >= 22;
        c0645g.f9655y = i5 >= 21;
        c0645g.f9654x = i5 >= 20;
        c0645g.f9653w = i5 >= 19;
        c0645g.f9652v = i5 >= 18;
        c0645g.f9651u = i5 >= 17;
        c0645g.f9650t = i5 >= 16;
        c0645g.f9649s = i5 >= 15;
        c0645g.f9648r = i5 >= 14;
        c0645g.f9647q = i5 >= 12;
        c0645g.f9646p = i5 >= 9;
        c0645g.f9645o = i5 >= 8;
        c0645g.f9644n = i5 >= 6;
    }

    static /* bridge */ /* synthetic */ void S(C0645g c0645g, int i5) {
        if (i5 != 0) {
            c0645g.H(0);
            return;
        }
        synchronized (c0645g.f9631a) {
            try {
                if (c0645g.f9632b == 3) {
                    return;
                }
                c0645g.H(2);
                D0 d02 = c0645g.f9636f != null ? c0645g.f9636f : null;
                if (d02 != null) {
                    d02.f(c0645g.f9655y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean W(C0645g c0645g) {
        boolean z5;
        synchronized (c0645g.f9631a) {
            z5 = true;
            if (c0645g.f9632b != 1) {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle Z(int i5, String str, String str2, C0649i c0649i, Bundle bundle) {
        InterfaceC1141d interfaceC1141d;
        try {
            synchronized (this.f9631a) {
                interfaceC1141d = this.f9639i;
            }
            return interfaceC1141d == null ? com.google.android.gms.internal.play_billing.Q.d(m0.f9711j, N2.SERVICE_RESET_TO_NULL) : interfaceC1141d.L0(i5, this.f9637g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e5) {
            return com.google.android.gms.internal.play_billing.Q.e(m0.f9711j, N2.LAUNCH_BILLING_FLOW_EXCEPTION, j0.a(e5));
        } catch (Exception e6) {
            return com.google.android.gms.internal.play_billing.Q.e(m0.f9709h, N2.LAUNCH_BILLING_FLOW_EXCEPTION, j0.a(e6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle a0(String str, String str2) {
        InterfaceC1141d interfaceC1141d;
        try {
            synchronized (this.f9631a) {
                interfaceC1141d = this.f9639i;
            }
            return interfaceC1141d == null ? com.google.android.gms.internal.play_billing.Q.d(m0.f9711j, N2.SERVICE_RESET_TO_NULL) : interfaceC1141d.i0(3, this.f9637g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e5) {
            return com.google.android.gms.internal.play_billing.Q.e(m0.f9711j, N2.LAUNCH_BILLING_FLOW_EXCEPTION, j0.a(e5));
        } catch (Exception e6) {
            return com.google.android.gms.internal.play_billing.Q.e(m0.f9709h, N2.LAUNCH_BILLING_FLOW_EXCEPTION, j0.a(e6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler b0() {
        return Looper.myLooper() == null ? this.f9635e : new Handler(Looper.myLooper());
    }

    private final S c0(C0650j c0650j, N2 n22, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", str, exc);
        p0(n22, 7, c0650j, j0.a(exc));
        return new S(c0650j.c(), c0650j.a(), new ArrayList(), new ArrayList());
    }

    private final C0650j d0(int i5) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Service connection is valid. No need to re-initialize.");
        H2 I5 = K2.I();
        I5.w(6);
        D3 G5 = F3.G();
        G5.v(true);
        G5.s(i5 > 0);
        G5.t(i5);
        I5.v(G5);
        F((K2) I5.g());
        return m0.f9710i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0650j e0() {
        int[] iArr = {0, 3};
        synchronized (this.f9631a) {
            for (int i5 = 0; i5 < 2; i5++) {
                if (this.f9632b == iArr[i5]) {
                    return m0.f9711j;
                }
            }
            return m0.f9709h;
        }
    }

    private final com.google.android.gms.internal.play_billing.C0 f0(final int i5) {
        if (this.f9625E && !M()) {
            return P3.a(new M3() { // from class: com.android.billingclient.api.F0
                @Override // com.google.android.gms.internal.play_billing.M3
                public final Object a(K3 k32) {
                    return C0645g.H0(C0645g.this, i5, k32);
                }
            });
        }
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Already connected or not opted into auto reconnection.");
        return AbstractC1235x0.a(m0.f9710i);
    }

    private final /* synthetic */ Object g0(InterfaceC0637c interfaceC0637c, C0635b c0635b) {
        InterfaceC1141d interfaceC1141d;
        try {
            if (!L(30000L)) {
                N2 n22 = N2.SERVICE_CONNECTION_NOT_READY;
                C0650j c0650j = m0.f9711j;
                n0(n22, 3, c0650j);
                interfaceC0637c.a(c0650j);
            } else if (TextUtils.isEmpty(c0635b.a())) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Please provide a valid purchase token.");
                N2 n23 = N2.EMPTY_PURCHASE_TOKEN;
                C0650j c0650j2 = m0.f9708g;
                n0(n23, 3, c0650j2);
                interfaceC0637c.a(c0650j2);
            } else if (this.f9646p) {
                synchronized (this.f9631a) {
                    interfaceC1141d = this.f9639i;
                }
                if (interfaceC1141d != null) {
                    String packageName = this.f9637g.getPackageName();
                    String a5 = c0635b.a();
                    String str = this.f9633c;
                    String str2 = this.f9634d;
                    long longValue = this.f9629I.longValue();
                    int i5 = com.google.android.gms.internal.play_billing.Q.f15402a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.Q.c(bundle, str, str2, longValue);
                    Bundle j5 = interfaceC1141d.j(9, packageName, a5, bundle);
                    interfaceC0637c.a(m0.a(com.google.android.gms.internal.play_billing.Q.b(j5, "BillingClient"), com.google.android.gms.internal.play_billing.Q.i(j5, "BillingClient")));
                    return null;
                }
                z(interfaceC0637c, m0.f9711j, N2.SERVICE_RESET_TO_NULL, null);
            } else {
                N2 n24 = N2.API_VERSION_NOT_V9;
                C0650j c0650j3 = m0.f9702a;
                n0(n24, 3, c0650j3);
                interfaceC0637c.a(c0650j3);
            }
            return null;
        } catch (DeadObjectException e5) {
            z(interfaceC0637c, m0.f9711j, N2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e5);
            return null;
        } catch (Exception e6) {
            z(interfaceC0637c, m0.f9709h, N2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e6);
            return null;
        }
    }

    private final String h0(C0659t c0659t) {
        if (TextUtils.isEmpty(null)) {
            return this.f9637g.getPackageName();
        }
        return null;
    }

    private void i(Context context, InterfaceC0658s interfaceC0658s, C0655o c0655o, K k5, String str, k0 k0Var, AbstractC0641e.a aVar) {
        this.f9637g = context.getApplicationContext();
        Z2 M5 = C1135b3.M();
        M5.B(str);
        String str2 = this.f9634d;
        if (str2 != null) {
            M5.D(str2);
        }
        M5.y(this.f9637g.getPackageName());
        M5.v(this.f9629I.longValue());
        M5.A(aVar.f9618f);
        M5.s(Build.VERSION.SDK_INT);
        M5.x(772604006L);
        try {
            M5.t(this.f9637g.getPackageManager().getPackageInfo(this.f9637g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        if (k0Var != null) {
            this.f9638h = k0Var;
        } else {
            this.f9638h = new o0(this.f9637g, (C1135b3) M5.g());
        }
        if (interfaceC0658s == null) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f9636f = new D0(this.f9637g, interfaceC0658s, null, k5, null, this.f9638h);
        this.f9624D = c0655o;
        this.f9626F = k5 != null;
        this.f9637g.getPackageName();
        this.f9625E = aVar.f9618f;
    }

    private static String i0() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Future k(Callable callable, long j5, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future submit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.C
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = submit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j5 * 0.95d));
            return submit;
        } catch (Exception e5) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Async task throws exception!", e5);
            return null;
        }
    }

    private final x0 k0(int i5, C0650j c0650j, N2 n22, String str, Exception exc) {
        p0(n22, 9, c0650j, j0.a(exc));
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", str, exc);
        return new x0(c0650j, null);
    }

    public static /* synthetic */ void l(C0645g c0645g, InterfaceC0652l interfaceC0652l, C0651k c0651k) {
        N2 n22 = N2.EXECUTE_ASYNC_TIMEOUT;
        C0650j c0650j = m0.f9712k;
        c0645g.n0(n22, 4, c0650j);
        interfaceC0652l.a(c0650j, c0651k.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0170 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.billingclient.api.x0 l0(java.lang.String r17, boolean r18, int r19) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.C0645g.l0(java.lang.String, boolean, int):com.android.billingclient.api.x0");
    }

    public static /* synthetic */ void m(C0645g c0645g, r rVar) {
        N2 n22 = N2.EXECUTE_ASYNC_TIMEOUT;
        C0650j c0650j = m0.f9712k;
        c0645g.n0(n22, 9, c0650j);
        rVar.a(c0650j, com.google.android.gms.internal.play_billing.J.l());
    }

    private final void m0(C0650j c0650j, N2 n22, int i5) {
        K2 k22 = null;
        F2 f22 = null;
        if (c0650j.c() == 0) {
            int i6 = j0.f9692a;
            try {
                H2 I5 = K2.I();
                I5.w(5);
                C1155f3 D5 = C1170i3.D();
                D5.s(i5);
                I5.t((C1170i3) D5.g());
                k22 = (K2) I5.g();
            } catch (Exception e5) {
                com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to create logging payload", e5);
            }
            F(k22);
            return;
        }
        int i7 = j0.f9692a;
        try {
            D2 K5 = F2.K();
            L2 H5 = P2.H();
            H5.w(c0650j.c());
            H5.t(c0650j.a());
            H5.v(n22);
            K5.t(H5);
            K5.x(5);
            C1155f3 D6 = C1170i3.D();
            D6.s(i5);
            K5.u((C1170i3) D6.g());
            f22 = (F2) K5.g();
        } catch (Exception e6) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to create logging payload", e6);
        }
        D(f22);
    }

    public static /* synthetic */ void n(C0645g c0645g, InterfaceC0637c interfaceC0637c) {
        N2 n22 = N2.EXECUTE_ASYNC_TIMEOUT;
        C0650j c0650j = m0.f9712k;
        c0645g.n0(n22, 3, c0650j);
        interfaceC0637c.a(c0650j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(N2 n22, int i5, C0650j c0650j) {
        try {
            int i6 = j0.f9692a;
            D(j0.b(n22, i5, c0650j, null, U2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void o(C0645g c0645g, InterfaceC0657q interfaceC0657q) {
        N2 n22 = N2.EXECUTE_ASYNC_TIMEOUT;
        C0650j c0650j = m0.f9712k;
        c0645g.n0(n22, 7, c0650j);
        interfaceC0657q.a(c0650j, new C0660u(com.google.android.gms.internal.play_billing.J.l(), com.google.android.gms.internal.play_billing.J.l()));
    }

    private final void o0(N2 n22, int i5, C0650j c0650j, long j5) {
        try {
            int i6 = j0.f9692a;
            try {
                this.f9638h.j(j0.b(n22, 2, c0650j, null, U2.BROADCAST_ACTION_UNSPECIFIED), this.f9643m, j5);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th2);
        }
    }

    public static /* synthetic */ void p(C0645g c0645g, C0650j c0650j) {
        if (c0645g.f9636f.d() != null) {
            c0645g.f9636f.d().c(c0650j, null);
        } else {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    private final void p0(N2 n22, int i5, C0650j c0650j, String str) {
        try {
            int i6 = j0.f9692a;
            D(j0.b(n22, i5, c0650j, str, U2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void q0(N2 n22, int i5, C0650j c0650j, long j5, boolean z5) {
        try {
            int i6 = j0.f9692a;
            E(j0.b(n22, 2, c0650j, null, U2.BROADCAST_ACTION_UNSPECIFIED), j5, z5);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void r0(N2 n22, int i5, C0650j c0650j, String str, long j5, boolean z5) {
        try {
            int i6 = j0.f9692a;
            E(j0.b(n22, 2, c0650j, str, U2.BROADCAST_ACTION_UNSPECIFIED), j5, z5);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    private void s0(int i5) {
        try {
            int i6 = j0.f9692a;
            F(j0.c(i5, U2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Finally extract failed */
    private final void y(C0651k c0651k, InterfaceC0652l interfaceC0652l) {
        InterfaceC1141d interfaceC1141d;
        int u5;
        String str;
        String a5 = c0651k.a();
        try {
            com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Consuming purchase with token: " + a5);
            synchronized (this.f9631a) {
                try {
                    try {
                        interfaceC1141d = this.f9639i;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                } catch (DeadObjectException e5) {
                    e = e5;
                    A(interfaceC0652l, a5, m0.f9711j, N2.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e6) {
                    e = e6;
                    A(interfaceC0652l, a5, m0.f9709h, N2.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (interfaceC1141d == null) {
                try {
                    A(interfaceC0652l, a5, m0.f9711j, N2.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                    return;
                } catch (DeadObjectException e7) {
                    e = e7;
                    A(interfaceC0652l, a5, m0.f9711j, N2.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e8) {
                    e = e8;
                    A(interfaceC0652l, a5, m0.f9709h, N2.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (this.f9646p) {
                String packageName = this.f9637g.getPackageName();
                boolean z5 = this.f9646p;
                String str2 = this.f9633c;
                String str3 = this.f9634d;
                long longValue = this.f9629I.longValue();
                Bundle bundle = new Bundle();
                if (z5) {
                    com.google.android.gms.internal.play_billing.Q.c(bundle, str2, str3, longValue);
                }
                Bundle y5 = interfaceC1141d.y(9, packageName, a5, bundle);
                u5 = y5.getInt("RESPONSE_CODE");
                str = com.google.android.gms.internal.play_billing.Q.i(y5, "BillingClient");
            } else {
                u5 = interfaceC1141d.u(3, this.f9637g.getPackageName(), a5);
                str = "";
            }
            C0650j a6 = m0.a(u5, str);
            if (u5 == 0) {
                com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Successfully consumed purchase.");
                interfaceC0652l.a(a6, a5);
                return;
            }
            A(interfaceC0652l, a5, a6, N2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + u5, null);
        } catch (DeadObjectException e9) {
            e = e9;
        } catch (Exception e10) {
            e = e10;
        }
    }

    private final void z(InterfaceC0637c interfaceC0637c, C0650j c0650j, N2 n22, Exception exc) {
        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error in acknowledge purchase!", exc);
        p0(n22, 3, c0650j, j0.a(exc));
        interfaceC0637c.a(c0650j);
    }

    final k0 A0() {
        return this.f9638h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C0650j D0(final C0650j c0650j) {
        if (Thread.interrupted()) {
            return c0650j;
        }
        this.f9635e.post(new Runnable() { // from class: com.android.billingclient.api.B
            @Override // java.lang.Runnable
            public final void run() {
                C0645g.p(C0645g.this, c0650j);
            }
        });
        return c0650j;
    }

    public final void U(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f9635e.post(runnable);
        }
    }

    @Override // com.android.billingclient.api.AbstractC0641e
    public void a(final C0635b c0635b, final InterfaceC0637c interfaceC0637c) {
        if (k(new Callable() { // from class: com.android.billingclient.api.z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0645g.K0(C0645g.this, interfaceC0637c, c0635b);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.A
            @Override // java.lang.Runnable
            public final void run() {
                C0645g.n(C0645g.this, interfaceC0637c);
            }
        }, b0(), j()) == null) {
            C0650j e02 = e0();
            n0(N2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, e02);
            interfaceC0637c.a(e02);
        }
    }

    @Override // com.android.billingclient.api.AbstractC0641e
    public void b(final C0651k c0651k, final InterfaceC0652l interfaceC0652l) {
        if (k(new Callable() { // from class: com.android.billingclient.api.D
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0645g.I0(C0645g.this, interfaceC0652l, c0651k);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.F
            @Override // java.lang.Runnable
            public final void run() {
                C0645g.l(C0645g.this, interfaceC0652l, c0651k);
            }
        }, b0(), j()) == null) {
            C0650j e02 = e0();
            n0(N2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, e02);
            interfaceC0652l.a(e02, c0651k.a());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.billingclient.api.AbstractC0641e
    public final C0650j c(String str) {
        char c5;
        C0650j c0650j;
        if (!K(3000L)) {
            c0650j = m0.f9711j;
            N2 n22 = N2.SERVICE_CONNECTION_NOT_READY;
            if (c0650j.c() != 0) {
                n0(n22, 5, c0650j);
                return c0650j;
            }
            s0(5);
            return c0650j;
        }
        C0650j c0650j2 = m0.f9702a;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals("subscriptionsUpdate")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case 96321:
                if (str.equals("aaa")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            case 97314:
                if (str.equals("bbb")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case 98307:
                if (str.equals("ccc")) {
                    c5 = 6;
                    break;
                }
                c5 = 65535;
                break;
            case 99300:
                if (str.equals("ddd")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            case 100293:
                if (str.equals("eee")) {
                    c5 = 7;
                    break;
                }
                c5 = 65535;
                break;
            case 101286:
                if (str.equals("fff")) {
                    c5 = '\b';
                    break;
                }
                c5 = 65535;
                break;
            case 102279:
                if (str.equals("ggg")) {
                    c5 = '\t';
                    break;
                }
                c5 = 65535;
                break;
            case 103272:
                if (str.equals("hhh")) {
                    c5 = '\n';
                    break;
                }
                c5 = 65535;
                break;
            case 104265:
                if (str.equals("iii")) {
                    c5 = 11;
                    break;
                }
                c5 = 65535;
                break;
            case 105258:
                if (str.equals("jjj")) {
                    c5 = '\f';
                    break;
                }
                c5 = 65535;
                break;
            case 106251:
                if (str.equals("kkk")) {
                    c5 = '\r';
                    break;
                }
                c5 = 65535;
                break;
            case 107244:
                if (str.equals("lll")) {
                    c5 = 14;
                    break;
                }
                c5 = 65535;
                break;
            case 108237:
                if (str.equals("mmm")) {
                    c5 = 15;
                    break;
                }
                c5 = 65535;
                break;
            case 109230:
                if (str.equals("nnn")) {
                    c5 = 16;
                    break;
                }
                c5 = 65535;
                break;
            case 207616302:
                if (str.equals("priceChangeConfirmation")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case 1987365622:
                if (str.equals("subscriptions")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        switch (c5) {
            case 0:
                C0650j c0650j3 = this.f9641k ? m0.f9710i : m0.f9713l;
                m0(c0650j3, N2.SUBSCRIPTIONS_NOT_SUPPORTED, 2);
                break;
            case 1:
                C0650j c0650j4 = this.f9642l ? m0.f9710i : m0.f9714m;
                m0(c0650j4, N2.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED, 3);
                break;
            case 2:
                C0650j c0650j5 = this.f9645o ? m0.f9710i : m0.f9715n;
                m0(c0650j5, N2.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED, 4);
                break;
            case 3:
                C0650j c0650j6 = this.f9647q ? m0.f9710i : m0.f9720s;
                m0(c0650j6, N2.IN_APP_MESSAGE_NOT_SUPPORTED, 5);
                break;
            case 4:
                C0650j c0650j7 = this.f9649s ? m0.f9710i : m0.f9716o;
                m0(c0650j7, N2.CROSS_APP_NOT_SUPPORTED, 6);
                break;
            case 5:
                C0650j c0650j8 = this.f9648r ? m0.f9710i : m0.f9718q;
                m0(c0650j8, N2.OFFER_ID_TOKEN_NOT_SUPPORTED, 7);
                break;
            case 6:
                C0650j c0650j9 = this.f9650t ? m0.f9710i : m0.f9717p;
                m0(c0650j9, N2.MULTI_ITEM_NOT_SUPPORTED, 8);
                break;
            case 7:
                C0650j c0650j10 = this.f9650t ? m0.f9710i : m0.f9717p;
                m0(c0650j10, N2.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED, 9);
                break;
            case '\b':
                C0650j c0650j11 = this.f9651u ? m0.f9710i : m0.f9719r;
                m0(c0650j11, N2.PRODUCT_DETAILS_NOT_SUPPORTED, 10);
                break;
            case '\t':
                C0650j c0650j12 = this.f9652v ? m0.f9710i : m0.f9726y;
                m0(c0650j12, N2.GET_BILLING_CONFIG_NOT_SUPPORTED, 11);
                break;
            case '\n':
                C0650j c0650j13 = this.f9652v ? m0.f9710i : m0.f9727z;
                m0(c0650j13, N2.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED, 12);
                break;
            case 11:
                C0650j c0650j14 = this.f9654x ? m0.f9710i : m0.f9698C;
                m0(c0650j14, N2.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED, 13);
                break;
            case '\f':
                C0650j c0650j15 = this.f9655y ? m0.f9710i : m0.f9699D;
                m0(c0650j15, N2.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, 14);
                break;
            case '\r':
                C0650j c0650j16 = this.f9622B ? m0.f9710i : m0.f9696A;
                m0(c0650j16, N2.LAUNCH_EXTERNAL_OFFER_FLOW_NOT_SUPPORTED, 18);
                break;
            case 14:
                C0650j c0650j17 = this.f9621A ? m0.f9710i : m0.f9722u;
                m0(c0650j17, N2.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED, 19);
                break;
            case 15:
                C0650j c0650j18 = this.f9622B ? m0.f9710i : m0.f9723v;
                m0(c0650j18, N2.AUTO_PAY_NOT_SUPPORTED, 20);
                break;
            case 16:
                C0650j c0650j19 = this.f9623C ? m0.f9710i : m0.f9724w;
                m0(c0650j19, N2.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, 21);
                break;
            default:
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Unsupported feature: ".concat(str));
                C0650j c0650j20 = m0.f9725x;
                m0(c0650j20, N2.UNKNOWN_FEATURE, 1);
                break;
        }
        return c0650j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.billingclient.api.AbstractC0641e
    public C0650j d(Activity activity, C0649i c0649i) {
        boolean d5;
        long j5;
        Future k5;
        long j6;
        long j7;
        long j8;
        N2 n22;
        C0650j c0650j;
        boolean z5;
        long j9;
        N2 n23;
        String str;
        boolean z6;
        boolean z7;
        long nextLong = new Random().nextLong();
        if (this.f9636f == null || this.f9636f.d() == null) {
            N2 n24 = N2.MISSING_LISTENER;
            C0650j c0650j2 = m0.f9700E;
            o0(n24, 2, c0650j2, nextLong);
            return c0650j2;
        }
        if (!K(3000L)) {
            N2 n25 = N2.SERVICE_CONNECTION_NOT_READY;
            C0650j c0650j3 = m0.f9711j;
            o0(n25, 2, c0650j3, nextLong);
            D0(c0650j3);
            return c0650j3;
        }
        synchronized (this.f9631a) {
            try {
                d5 = this.f9640j != null ? this.f9640j.d() : false;
            } finally {
            }
        }
        ArrayList k6 = c0649i.k();
        List l5 = c0649i.l();
        String str2 = null;
        android.support.v4.media.session.b.a(com.google.android.gms.internal.play_billing.O.a(k6, null));
        C0649i.b bVar = (C0649i.b) com.google.android.gms.internal.play_billing.O.a(l5, null);
        final String e5 = bVar.b().e();
        final String f5 = bVar.b().f();
        if (f5.equals("subs") && !this.f9641k) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support subscriptions.");
            N2 n26 = N2.SUBSCRIPTIONS_NOT_SUPPORTED;
            C0650j c0650j4 = m0.f9713l;
            q0(n26, 2, c0650j4, nextLong, d5);
            D0(c0650j4);
            return c0650j4;
        }
        if (c0649i.u() && !this.f9644n) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support extra params for buy intent.");
            N2 n27 = N2.EXTRA_PARAMS_NOT_SUPPORTED;
            C0650j c0650j5 = m0.f9707f;
            q0(n27, 2, c0650j5, nextLong, d5);
            D0(c0650j5);
            return c0650j5;
        }
        if (k6.size() > 1 && !this.f9650t) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support multi-item purchases.");
            N2 n28 = N2.MULTI_ITEM_NOT_SUPPORTED;
            C0650j c0650j6 = m0.f9717p;
            q0(n28, 2, c0650j6, nextLong, d5);
            D0(c0650j6);
            return c0650j6;
        }
        if (!l5.isEmpty() && !this.f9651u) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            N2 n29 = N2.PRODUCT_DETAILS_NOT_SUPPORTED;
            C0650j c0650j7 = m0.f9719r;
            q0(n29, 2, c0650j7, nextLong, d5);
            D0(c0650j7);
            return c0650j7;
        }
        C0650j e6 = c0649i.e();
        if (e6 != m0.f9710i) {
            q0(N2.INVALID_BILLING_FLOW_PARAMS, 2, e6, nextLong, d5);
            D0(e6);
            return e6;
        }
        if (this.f9644n) {
            boolean z8 = this.f9646p;
            boolean z9 = this.f9653w;
            boolean a5 = this.f9624D.a();
            boolean b5 = this.f9624D.b();
            boolean z10 = this.f9626F;
            String str3 = this.f9633c;
            String str4 = this.f9634d;
            boolean z11 = d5;
            long longValue = this.f9629I.longValue();
            this.f9637g.getPackageName();
            int i5 = com.google.android.gms.internal.play_billing.Q.f15402a;
            final Bundle bundle = new Bundle();
            com.google.android.gms.internal.play_billing.Q.c(bundle, str3, str4, longValue);
            bundle.putLong("billingClientTransactionId", nextLong);
            if (c0649i.c() != 0) {
                bundle.putInt("prorationMode", c0649i.c());
            }
            if (!TextUtils.isEmpty(c0649i.f())) {
                bundle.putString("accountId", c0649i.f());
            }
            if (!TextUtils.isEmpty(c0649i.g())) {
                bundle.putString("obfuscatedProfileId", c0649i.g());
            }
            if (c0649i.t()) {
                bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
            }
            if (!TextUtils.isEmpty(c0649i.i())) {
                bundle.putString("oldSkuPurchaseToken", c0649i.i());
            }
            c0649i.h();
            if (TextUtils.isEmpty(null)) {
                str = null;
            } else {
                c0649i.h();
                str = null;
                bundle.putString("oldSkuPurchaseId", null);
            }
            if (!TextUtils.isEmpty(c0649i.j())) {
                bundle.putString("originalExternalTransactionId", c0649i.j());
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("paymentsPurchaseParams", str);
            }
            if (z8 && a5) {
                z6 = true;
                bundle.putBoolean("enablePendingPurchases", true);
            } else {
                z6 = true;
            }
            if (z9 && b5) {
                bundle.putBoolean("enablePendingPurchaseForSubscriptions", z6);
            }
            if (z10) {
                bundle.putBoolean("enableAlternativeBilling", z6);
            }
            c0649i.d();
            c0649i.b();
            ArrayList arrayList = new ArrayList();
            for (C0649i.b bVar2 : c0649i.l()) {
            }
            if (!arrayList.isEmpty()) {
                N0 C5 = O0.C();
                C5.s(arrayList);
                bundle.putByteArray("subscriptionProductReplacementParamsList", ((O0) C5.g()).b());
            }
            if (k6.isEmpty()) {
                ArrayList<String> arrayList2 = new ArrayList<>(l5.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>(l5.size() - 1);
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<String> arrayList6 = new ArrayList<>();
                ArrayList<Integer> arrayList7 = new ArrayList<>();
                int i6 = 0;
                long j10 = nextLong;
                while (i6 < l5.size()) {
                    C0649i.b bVar3 = (C0649i.b) l5.get(i6);
                    C0656p b6 = bVar3.b();
                    long j11 = j10;
                    if (!b6.j().isEmpty()) {
                        arrayList4.add(b6.j());
                    }
                    arrayList5.add(bVar3.c());
                    String k7 = b6.k();
                    if (b6.l() != null && !b6.l().isEmpty()) {
                        Iterator it = b6.l().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C0656p.b bVar4 = (C0656p.b) it.next();
                            if (!TextUtils.isEmpty(bVar4.f())) {
                                k7 = bVar4.f();
                                break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(k7)) {
                        arrayList6.add(k7);
                    }
                    if (i6 > 0) {
                        arrayList2.add(((C0649i.b) l5.get(i6)).b().e());
                        arrayList3.add(((C0649i.b) l5.get(i6)).b().f());
                    }
                    i6++;
                    j10 = j11;
                }
                j5 = j10;
                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                if (!arrayList7.isEmpty()) {
                    bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                }
                if (!arrayList4.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                }
                if (!arrayList2.isEmpty()) {
                    bundle.putStringArrayList("additionalSkus", arrayList2);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList3);
                }
            } else {
                ArrayList<String> arrayList8 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it2 = k6.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    throw null;
                }
                if (!arrayList8.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (k6.size() > 1) {
                    ArrayList<String> arrayList9 = new ArrayList<>(k6.size() - 1);
                    ArrayList<String> arrayList10 = new ArrayList<>(k6.size() - 1);
                    if (1 < k6.size()) {
                        android.support.v4.media.session.b.a(k6.get(1));
                        throw null;
                    }
                    bundle.putStringArrayList("additionalSkus", arrayList9);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList10);
                }
                j5 = nextLong;
            }
            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f9648r) {
                N2 n210 = N2.OFFER_ID_TOKEN_NOT_SUPPORTED;
                C0650j c0650j8 = m0.f9718q;
                q0(n210, 2, c0650j8, j5, z11);
                D0(c0650j8);
                return c0650j8;
            }
            d5 = z11;
            if (bVar == null || TextUtils.isEmpty(bVar.b().i())) {
                z7 = false;
            } else {
                bundle.putString("skuPackageName", bVar.b().i());
                z7 = true;
            }
            str2 = null;
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundle.putString("proxyPackage", stringExtra);
                try {
                    bundle.putString("proxyPackageVersion", this.f9637g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle.putString("proxyPackageVersion", "package not found");
                }
            }
            final int i7 = (!this.f9651u || l5.isEmpty()) ? (this.f9649s && z7) ? 15 : this.f9646p ? 9 : 6 : 17;
            final C0649i c0649i2 = c0649i;
            k5 = k(new Callable() { // from class: com.android.billingclient.api.G0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle Z4;
                    Z4 = C0645g.this.Z(i7, e5, f5, c0649i2, bundle);
                    return Z4;
                }
            }, 5000L, null, this.f9635e, j());
            j6 = c0649i2;
        } else {
            j5 = nextLong;
            k5 = k(new Callable() { // from class: com.android.billingclient.api.H0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle a02;
                    a02 = C0645g.this.a0(e5, f5);
                    return a02;
                }
            }, 5000L, null, this.f9635e, j());
            j6 = nextLong;
        }
        try {
            if (k5 == null) {
                try {
                    n22 = N2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    c0650j = m0.f9704c;
                    z5 = d5;
                    j9 = j5;
                } catch (CancellationException e7) {
                    e = e7;
                    j8 = j5;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    N2 n211 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C0650j c0650j9 = m0.f9712k;
                    r0(n211, 2, c0650j9, j0.a(e), j8, d5);
                    D0(c0650j9);
                    return c0650j9;
                } catch (TimeoutException e8) {
                    e = e8;
                    j8 = j5;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    N2 n2112 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C0650j c0650j92 = m0.f9712k;
                    r0(n2112, 2, c0650j92, j0.a(e), j8, d5);
                    D0(c0650j92);
                    return c0650j92;
                } catch (Exception e9) {
                    e = e9;
                    j7 = j5;
                }
                try {
                    q0(n22, 2, c0650j, j9, z5);
                    D0(c0650j);
                    return c0650j;
                } catch (CancellationException e10) {
                    e = e10;
                    d5 = z5;
                    j8 = j9;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    N2 n21122 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C0650j c0650j922 = m0.f9712k;
                    r0(n21122, 2, c0650j922, j0.a(e), j8, d5);
                    D0(c0650j922);
                    return c0650j922;
                } catch (TimeoutException e11) {
                    e = e11;
                    d5 = z5;
                    j8 = j9;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    N2 n211222 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C0650j c0650j9222 = m0.f9712k;
                    r0(n211222, 2, c0650j9222, j0.a(e), j8, d5);
                    D0(c0650j9222);
                    return c0650j9222;
                } catch (Exception e12) {
                    e = e12;
                    d5 = z5;
                    j7 = j9;
                    com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    N2 n212 = N2.LAUNCH_BILLING_FLOW_EXCEPTION;
                    C0650j c0650j10 = m0.f9711j;
                    r0(n212, 2, c0650j10, j0.a(e), j7, d5);
                    D0(c0650j10);
                    return c0650j10;
                }
            }
            j6 = j5;
            Bundle bundle2 = (Bundle) k5.get(5000L, TimeUnit.MILLISECONDS);
            int b7 = com.google.android.gms.internal.play_billing.Q.b(bundle2, "BillingClient");
            String i8 = com.google.android.gms.internal.play_billing.Q.i(bundle2, "BillingClient");
            if (b7 == 0) {
                Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", j6);
                intent2.putExtra("wasServiceAutoReconnected", d5);
                activity.startActivity(intent2);
                return m0.f9710i;
            }
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Unable to buy item, Error response code: " + b7);
            C0650j a6 = m0.a(b7, i8);
            try {
                if (bundle2 == null) {
                    n23 = N2.REASON_UNSPECIFIED;
                } else {
                    Object obj = bundle2.get("LOG_REASON");
                    if (obj == null) {
                        n23 = N2.REASON_UNSPECIFIED;
                    } else if (obj instanceof Integer) {
                        n23 = N2.b(((Integer) obj).intValue());
                    } else {
                        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                        n23 = N2.REASON_UNSPECIFIED;
                    }
                }
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                n23 = N2.REASON_UNSPECIFIED;
            }
            if (n23 == N2.REASON_UNSPECIFIED) {
                n23 = N2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            N2 n213 = n23;
            if (bundle2 != null) {
                try {
                    str2 = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                }
            }
            try {
                r0(n213, 2, a6, str2, j6, d5);
                D0(a6);
                return a6;
            } catch (CancellationException e13) {
                e = e13;
                j8 = j6;
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                N2 n2112222 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
                C0650j c0650j92222 = m0.f9712k;
                r0(n2112222, 2, c0650j92222, j0.a(e), j8, d5);
                D0(c0650j92222);
                return c0650j92222;
            } catch (TimeoutException e14) {
                e = e14;
                j8 = j6;
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                N2 n21122222 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
                C0650j c0650j922222 = m0.f9712k;
                r0(n21122222, 2, c0650j922222, j0.a(e), j8, d5);
                D0(c0650j922222);
                return c0650j922222;
            } catch (Exception e15) {
                e = e15;
                j7 = j6;
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                N2 n2122 = N2.LAUNCH_BILLING_FLOW_EXCEPTION;
                C0650j c0650j102 = m0.f9711j;
                r0(n2122, 2, c0650j102, j0.a(e), j7, d5);
                D0(c0650j102);
                return c0650j102;
            }
        } catch (CancellationException e16) {
            e = e16;
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
            N2 n211222222 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
            C0650j c0650j9222222 = m0.f9712k;
            r0(n211222222, 2, c0650j9222222, j0.a(e), j8, d5);
            D0(c0650j9222222);
            return c0650j9222222;
        } catch (TimeoutException e17) {
            e = e17;
            j8 = j6;
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
            N2 n2112222222 = N2.LAUNCH_BILLING_FLOW_TIMEOUT;
            C0650j c0650j92222222 = m0.f9712k;
            r0(n2112222222, 2, c0650j92222222, j0.a(e), j8, d5);
            D0(c0650j92222222);
            return c0650j92222222;
        } catch (Exception e18) {
            e = e18;
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
            N2 n21222 = N2.LAUNCH_BILLING_FLOW_EXCEPTION;
            C0650j c0650j1022 = m0.f9711j;
            r0(n21222, 2, c0650j1022, j0.a(e), j7, d5);
            D0(c0650j1022);
            return c0650j1022;
        }
    }

    @Override // com.android.billingclient.api.AbstractC0641e
    public void f(final C0659t c0659t, final InterfaceC0657q interfaceC0657q) {
        if (k(new Callable() { // from class: com.android.billingclient.api.E
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0645g.J0(C0645g.this, interfaceC0657q, c0659t);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.G
            @Override // java.lang.Runnable
            public final void run() {
                C0645g.o(C0645g.this, interfaceC0657q);
            }
        }, b0(), j()) == null) {
            C0650j e02 = e0();
            n0(N2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, e02);
            interfaceC0657q.a(e02, new C0660u(com.google.android.gms.internal.play_billing.J.l(), com.google.android.gms.internal.play_billing.J.l()));
        }
    }

    @Override // com.android.billingclient.api.AbstractC0641e
    public final void g(C0661v c0661v, final r rVar) {
        if (k(new J(this, rVar, c0661v.b(), false), 30000L, new Runnable() { // from class: com.android.billingclient.api.H
            @Override // java.lang.Runnable
            public final void run() {
                C0645g.m(C0645g.this, rVar);
            }
        }, b0(), j()) == null) {
            C0650j e02 = e0();
            n0(N2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, e02);
            rVar.a(e02, com.google.android.gms.internal.play_billing.J.l());
        }
    }

    @Override // com.android.billingclient.api.AbstractC0641e
    public void h(InterfaceC0647h interfaceC0647h) {
        I(interfaceC0647h, 0);
    }

    final synchronized ExecutorService j() {
        try {
            if (this.f9628H == null) {
                this.f9628H = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.Q.f15402a, new I(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9628H;
    }

    final S x0(C0659t c0659t) {
        InterfaceC1141d interfaceC1141d;
        int i5;
        int i6;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String c5 = c0659t.c();
        com.google.android.gms.internal.play_billing.J b5 = c0659t.b();
        int size = b5.size();
        int i7 = 0;
        while (i7 < size) {
            int i8 = i7 + 20;
            ArrayList arrayList3 = new ArrayList(b5.subList(i7, i8 > size ? size : i8));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                arrayList4.add(((C0659t.b) arrayList3.get(i9)).b());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f9633c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f9631a) {
                    interfaceC1141d = this.f9639i;
                }
                if (interfaceC1141d == null) {
                    return c0(m0.f9711j, N2.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z5 = this.f9653w && this.f9624D.b();
                h0(c0659t);
                h0(c0659t);
                h0(c0659t);
                h0(c0659t);
                Bundle k12 = interfaceC1141d.k1(true != this.f9654x ? 17 : 20, this.f9637g.getPackageName(), c5, bundle, com.google.android.gms.internal.play_billing.Q.f(str, this.f9634d, arrayList3, null, null, C1126a.a(z5, true, false, true, false, true), this.f9629I.longValue()));
                if (k12 == null) {
                    return c0(m0.f9697B, N2.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!k12.containsKey("DETAILS_LIST")) {
                    int b6 = com.google.android.gms.internal.play_billing.Q.b(k12, "BillingClient");
                    String i10 = com.google.android.gms.internal.play_billing.Q.i(k12, "BillingClient");
                    if (b6 == 0) {
                        return c0(m0.a(6, i10), N2.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return c0(m0.a(b6, i10), N2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + b6, null);
                }
                ArrayList<String> stringArrayList = k12.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return c0(m0.f9697B, N2.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    try {
                        C0656p c0656p = new C0656p(stringArrayList.get(i11));
                        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Got product details: ".concat(c0656p.toString()));
                        arrayList5.add(c0656p);
                    } catch (JSONException e5) {
                        return c0(m0.a(6, "Error trying to decode SkuDetails."), N2.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e5);
                    }
                }
                ArrayList<String> stringArrayList2 = k12.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 != null) {
                        int size4 = stringArrayList2.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            String str2 = stringArrayList2.get(i12);
                            i12++;
                            C0662w c0662w = new C0662w(str2);
                            com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Got unfetchedProduct: ".concat(c0662w.toString()));
                            arrayList6.add(c0662w);
                        }
                    } else {
                        int size5 = arrayList3.size();
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj = arrayList3.get(i13);
                            int i14 = i13 + 1;
                            C0659t.b bVar = (C0659t.b) obj;
                            int size6 = arrayList5.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 >= size6) {
                                    i5 = size5;
                                    i6 = i14;
                                    arrayList6.add(new C0662w(new JSONObject().put("productId", bVar.b()).put("type", bVar.c()).put("statusCode", 0).toString()));
                                    break;
                                }
                                Object obj2 = arrayList5.get(i15);
                                i15++;
                                C0656p c0656p2 = (C0656p) obj2;
                                i5 = size5;
                                i6 = i14;
                                if (!bVar.b().equals(c0656p2.e()) || !bVar.c().equals(c0656p2.f())) {
                                    size5 = i5;
                                    i14 = i6;
                                }
                            }
                            size5 = i5;
                            i13 = i6;
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i7 = i8;
                } catch (JSONException e6) {
                    return c0(m0.a(6, "Error trying to decode SkuDetails."), N2.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e6);
                }
            } catch (DeadObjectException e7) {
                return c0(m0.f9711j, N2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e7);
            } catch (Exception e8) {
                return c0(m0.f9709h, N2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e8);
            }
        }
        return new S(0, "", arrayList, arrayList2);
    }

    C0645g(String str, C0655o c0655o, Context context, r0 r0Var, k0 k0Var, ExecutorService executorService, AbstractC0641e.a aVar) {
        this.f9631a = new Object();
        this.f9632b = 0;
        this.f9635e = new Handler(Looper.getMainLooper());
        this.f9643m = 0;
        Long valueOf = Long.valueOf(new Random().nextLong());
        this.f9629I = valueOf;
        this.f9630J = AbstractC1196o.a();
        this.f9633c = C1453a.f18357a;
        String i02 = i0();
        this.f9634d = i02;
        this.f9637g = context.getApplicationContext();
        Z2 M5 = C1135b3.M();
        M5.B(C1453a.f18357a);
        if (i02 != null) {
            M5.D(i02);
        }
        M5.y(this.f9637g.getPackageName());
        M5.v(valueOf.longValue());
        M5.A(aVar.f9618f);
        M5.s(Build.VERSION.SDK_INT);
        M5.x(772604006L);
        try {
            M5.t(this.f9637g.getPackageManager().getPackageInfo(this.f9637g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error getting app version code.", th);
        }
        this.f9638h = new o0(this.f9637g, (C1135b3) M5.g());
        com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f9636f = new D0(this.f9637g, null, null, null, null, this.f9638h);
        this.f9624D = c0655o;
        this.f9637g.getPackageName();
        this.f9625E = aVar.f9618f;
    }

    C0645g(String str, C0655o c0655o, Context context, InterfaceC0658s interfaceC0658s, K k5, k0 k0Var, ExecutorService executorService, AbstractC0641e.a aVar) {
        this.f9631a = new Object();
        this.f9632b = 0;
        this.f9635e = new Handler(Looper.getMainLooper());
        this.f9643m = 0;
        this.f9629I = Long.valueOf(new Random().nextLong());
        this.f9630J = AbstractC1196o.a();
        this.f9633c = C1453a.f18357a;
        this.f9634d = i0();
        i(context, interfaceC0658s, c0655o, null, C1453a.f18357a, null, aVar);
    }
}
