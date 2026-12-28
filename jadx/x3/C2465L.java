package x3;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0816b;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import w3.C2438a;
import z3.C2547l;

/* renamed from: x3.L, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2465L implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    private final C2479f f23900a;

    /* renamed from: b, reason: collision with root package name */
    private final int f23901b;

    /* renamed from: c, reason: collision with root package name */
    private final C2475b f23902c;

    /* renamed from: d, reason: collision with root package name */
    private final long f23903d;

    /* renamed from: e, reason: collision with root package name */
    private final long f23904e;

    C2465L(C2479f c2479f, int i5, C2475b c2475b, long j5, long j6, String str, String str2) {
        this.f23900a = c2479f;
        this.f23901b = i5;
        this.f23902c = c2475b;
        this.f23903d = j5;
        this.f23904e = j6;
    }

    static C2465L a(C2479f c2479f, int i5, C2475b c2475b) {
        boolean z5;
        if (!c2479f.e()) {
            return null;
        }
        RootTelemetryConfiguration a5 = C2547l.b().a();
        if (a5 == null) {
            z5 = true;
        } else {
            if (!a5.K2()) {
                return null;
            }
            z5 = a5.L2();
            C2457D t5 = c2479f.t(c2475b);
            if (t5 != null) {
                if (!(t5.w() instanceof AbstractC0816b)) {
                    return null;
                }
                AbstractC0816b abstractC0816b = (AbstractC0816b) t5.w();
                if (abstractC0816b.J() && !abstractC0816b.d()) {
                    ConnectionTelemetryConfiguration b5 = b(t5, abstractC0816b, i5);
                    if (b5 == null) {
                        return null;
                    }
                    t5.H();
                    z5 = b5.M2();
                }
            }
        }
        return new C2465L(c2479f, i5, c2475b, z5 ? System.currentTimeMillis() : 0L, z5 ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static ConnectionTelemetryConfiguration b(C2457D c2457d, AbstractC0816b abstractC0816b, int i5) {
        int[] J22;
        int[] K22;
        ConnectionTelemetryConfiguration H5 = abstractC0816b.H();
        if (H5 == null || !H5.L2() || ((J22 = H5.J2()) != null ? !com.google.android.gms.common.util.b.a(J22, i5) : !((K22 = H5.K2()) == null || !com.google.android.gms.common.util.b.a(K22, i5))) || c2457d.t() >= H5.I2()) {
            return null;
        }
        return H5;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        C2457D t5;
        int i5;
        int i6;
        int i7;
        int i8;
        int J22;
        long j5;
        long j6;
        int i9;
        if (this.f23900a.e()) {
            RootTelemetryConfiguration a5 = C2547l.b().a();
            if ((a5 == null || a5.K2()) && (t5 = this.f23900a.t(this.f23902c)) != null && (t5.w() instanceof AbstractC0816b)) {
                AbstractC0816b abstractC0816b = (AbstractC0816b) t5.w();
                boolean z5 = this.f23903d > 0;
                int z6 = abstractC0816b.z();
                if (a5 != null) {
                    z5 &= a5.L2();
                    int I22 = a5.I2();
                    int J23 = a5.J2();
                    i5 = a5.M2();
                    if (abstractC0816b.J() && !abstractC0816b.d()) {
                        ConnectionTelemetryConfiguration b5 = b(t5, abstractC0816b, this.f23901b);
                        if (b5 == null) {
                            return;
                        }
                        boolean z7 = b5.M2() && this.f23903d > 0;
                        J23 = b5.I2();
                        z5 = z7;
                    }
                    i6 = I22;
                    i7 = J23;
                } else {
                    i5 = 0;
                    i6 = 5000;
                    i7 = 100;
                }
                C2479f c2479f = this.f23900a;
                if (task.isSuccessful()) {
                    i8 = 0;
                    J22 = 0;
                } else {
                    if (task.isCanceled()) {
                        i8 = 100;
                    } else {
                        Exception exception = task.getException();
                        if (exception instanceof C2438a) {
                            Status a6 = ((C2438a) exception).a();
                            int K22 = a6.K2();
                            ConnectionResult I23 = a6.I2();
                            if (I23 == null) {
                                i8 = K22;
                            } else {
                                J22 = I23.J2();
                                i8 = K22;
                            }
                        } else {
                            i8 = 101;
                        }
                    }
                    J22 = -1;
                }
                if (z5) {
                    long j7 = this.f23903d;
                    long j8 = this.f23904e;
                    j5 = j7;
                    j6 = System.currentTimeMillis();
                    i9 = (int) (SystemClock.elapsedRealtime() - j8);
                } else {
                    j5 = 0;
                    j6 = 0;
                    i9 = -1;
                }
                c2479f.E(new MethodInvocation(this.f23901b, i8, J22, j5, j6, null, null, z6, i9), i5, i6, i7);
            }
        }
    }
}
