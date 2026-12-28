package x3;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X extends a0 {

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.a f23928b;

    public X(int i5, com.google.android.gms.common.api.internal.a aVar) {
        super(i5);
        this.f23928b = (com.google.android.gms.common.api.internal.a) AbstractC2546k.m(aVar, "Null methods are not runnable.");
    }

    @Override // x3.a0
    public final void a(Status status) {
        try {
            this.f23928b.a(status);
        } catch (IllegalStateException e5) {
            Log.w("ApiCallRunner", "Exception reporting failure", e5);
        }
    }

    @Override // x3.a0
    public final void b(Exception exc) {
        try {
            this.f23928b.a(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e5) {
            Log.w("ApiCallRunner", "Exception reporting failure", e5);
        }
    }

    @Override // x3.a0
    public final void c(C2457D c2457d) {
        try {
            this.f23928b.p(c2457d.w());
        } catch (RuntimeException e5) {
            b(e5);
        }
    }

    @Override // x3.a0
    public final void d(C2494u c2494u, boolean z5) {
        c2494u.c(this.f23928b, z5);
    }
}
