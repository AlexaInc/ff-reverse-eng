package z3;

/* renamed from: z3.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3520l {

    /* renamed from: b, reason: collision with root package name */
    private static z3.C3520l f33077b;

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.RootTelemetryConfiguration f33078c = new com.google.android.gms.common.internal.RootTelemetryConfiguration(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.common.internal.RootTelemetryConfiguration f33079a;

    private C3520l() {
    }

    public static synchronized z3.C3520l b() {
        z3.C3520l c3520l;
        synchronized (z3.C3520l.class) {
            try {
                if (f33077b == null) {
                    f33077b = new z3.C3520l();
                }
                c3520l = f33077b;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c3520l;
    }

    public com.google.android.gms.common.internal.RootTelemetryConfiguration a() {
        return this.f33079a;
    }

    public final synchronized void c(com.google.android.gms.common.internal.RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f33079a = f33078c;
            return;
        }
        com.google.android.gms.common.internal.RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f33079a;
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.M2() < rootTelemetryConfiguration.M2()) {
            this.f33079a = rootTelemetryConfiguration;
        }
    }
}
