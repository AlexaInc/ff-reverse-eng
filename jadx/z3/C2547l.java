package z3;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* renamed from: z3.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2547l {

    /* renamed from: b, reason: collision with root package name */
    private static C2547l f24159b;

    /* renamed from: c, reason: collision with root package name */
    private static final RootTelemetryConfiguration f24160c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private RootTelemetryConfiguration f24161a;

    private C2547l() {
    }

    public static synchronized C2547l b() {
        C2547l c2547l;
        synchronized (C2547l.class) {
            try {
                if (f24159b == null) {
                    f24159b = new C2547l();
                }
                c2547l = f24159b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2547l;
    }

    public RootTelemetryConfiguration a() {
        return this.f24161a;
    }

    public final synchronized void c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f24161a = f24160c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f24161a;
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.M2() < rootTelemetryConfiguration.M2()) {
            this.f24161a = rootTelemetryConfiguration;
        }
    }
}
