package k4;

/* renamed from: k4.z9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2673z9 {

    /* renamed from: a, reason: collision with root package name */
    private final z3.o f27279a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicLong f27280b = new java.util.concurrent.atomic.AtomicLong(-1);

    C2673z9(android.content.Context context, java.lang.String str) {
        this.f27279a = z3.n.b(context, z3.p.a().b("mlkit:vision").a());
    }

    public static k4.C2673z9 a(android.content.Context context) {
        return new k4.C2673z9(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j9, java.lang.Exception exc) {
        this.f27280b.set(j9);
    }

    public final synchronized void c(int i9, int i10, long j9, long j10) {
        java.util.concurrent.atomic.AtomicLong atomicLong = this.f27280b;
        final long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && elapsedRealtime - this.f27280b.get() <= java.util.concurrent.TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f27279a.b(new com.google.android.gms.common.internal.TelemetryData(0, java.util.Arrays.asList(new com.google.android.gms.common.internal.MethodInvocation(i9, i10, 0, j9, j10, null, null, 0, -1)))).addOnFailureListener(new com.google.android.gms.tasks.OnFailureListener() { // from class: k4.y9
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(java.lang.Exception exc) {
                k4.C2673z9.this.b(elapsedRealtime, exc);
            }
        });
    }
}
