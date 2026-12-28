package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f0 extends x3.AbstractC3425h implements android.content.DialogInterface.OnCancelListener {

    /* renamed from: b, reason: collision with root package name */
    protected volatile boolean f32239b;

    /* renamed from: c, reason: collision with root package name */
    protected final java.util.concurrent.atomic.AtomicReference f32240c;

    /* renamed from: d, reason: collision with root package name */
    private final android.os.Handler f32241d;

    /* renamed from: e, reason: collision with root package name */
    protected final com.google.android.gms.common.GoogleApiAvailability f32242e;

    f0(com.google.android.gms.common.api.internal.LifecycleFragment lifecycleFragment, com.google.android.gms.common.GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment);
        this.f32240c = new java.util.concurrent.atomic.AtomicReference(null);
        this.f32241d = new d4.g(android.os.Looper.getMainLooper());
        this.f32242e = googleApiAvailability;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(com.google.android.gms.common.ConnectionResult connectionResult, int i9) {
        this.f32240c.set(null);
        m(connectionResult, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f32240c.set(null);
        n();
    }

    private static final int p(x3.c0 c0Var) {
        if (c0Var == null) {
            return -1;
        }
        return c0Var.a();
    }

    @Override // x3.AbstractC3425h
    public final void e(int i9, int i10, android.content.Intent intent) {
        x3.c0 c0Var = (x3.c0) this.f32240c.get();
        if (i9 != 1) {
            if (i9 == 2) {
                int isGooglePlayServicesAvailable = this.f32242e.isGooglePlayServicesAvailable(b());
                if (isGooglePlayServicesAvailable == 0) {
                    o();
                    return;
                } else {
                    if (c0Var == null) {
                        return;
                    }
                    if (c0Var.b().J2() == 18 && isGooglePlayServicesAvailable == 18) {
                        return;
                    }
                }
            }
        } else if (i10 == -1) {
            o();
            return;
        } else if (i10 == 0) {
            if (c0Var != null) {
                l(new com.google.android.gms.common.ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c0Var.b().toString()), p(c0Var));
                return;
            }
            return;
        }
        if (c0Var != null) {
            l(c0Var.b(), c0Var.a());
        }
    }

    @Override // x3.AbstractC3425h
    public final void f(android.os.Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f32240c.set(bundle.getBoolean("resolving_error", false) ? new x3.c0(new com.google.android.gms.common.ConnectionResult(bundle.getInt("failed_status"), (android.app.PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // x3.AbstractC3425h
    public final void i(android.os.Bundle bundle) {
        super.i(bundle);
        x3.c0 c0Var = (x3.c0) this.f32240c.get();
        if (c0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c0Var.a());
        bundle.putInt("failed_status", c0Var.b().J2());
        bundle.putParcelable("failed_resolution", c0Var.b().L2());
    }

    @Override // x3.AbstractC3425h
    public void j() {
        super.j();
        this.f32239b = true;
    }

    @Override // x3.AbstractC3425h
    public void k() {
        super.k();
        this.f32239b = false;
    }

    protected abstract void m(com.google.android.gms.common.ConnectionResult connectionResult, int i9);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface dialogInterface) {
        l(new com.google.android.gms.common.ConnectionResult(13, null), p((x3.c0) this.f32240c.get()));
    }

    public final void s(com.google.android.gms.common.ConnectionResult connectionResult, int i9) {
        java.util.concurrent.atomic.AtomicReference atomicReference;
        x3.c0 c0Var = new x3.c0(connectionResult, i9);
        do {
            atomicReference = this.f32240c;
            if (k.b.a(atomicReference, null, c0Var)) {
                this.f32241d.post(new x3.e0(this, c0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
