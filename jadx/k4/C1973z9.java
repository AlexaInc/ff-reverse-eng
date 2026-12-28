package k4;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: k4.z9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1973z9 {

    /* renamed from: a, reason: collision with root package name */
    private final z3.o f20641a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicLong f20642b = new AtomicLong(-1);

    C1973z9(Context context, String str) {
        this.f20641a = z3.n.b(context, z3.p.a().b("mlkit:vision").a());
    }

    public static C1973z9 a(Context context) {
        return new C1973z9(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j5, Exception exc) {
        this.f20642b.set(j5);
    }

    public final synchronized void c(int i5, int i6, long j5, long j6) {
        AtomicLong atomicLong = this.f20642b;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && elapsedRealtime - this.f20642b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f20641a.b(new TelemetryData(0, Arrays.asList(new MethodInvocation(i5, i6, 0, j5, j6, null, null, 0, -1)))).addOnFailureListener(new OnFailureListener() { // from class: k4.y9
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                C1973z9.this.b(elapsedRealtime, exc);
            }
        });
    }
}
