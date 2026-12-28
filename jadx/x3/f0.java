package x3;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f0 extends AbstractC2481h implements DialogInterface.OnCancelListener {

    /* renamed from: b, reason: collision with root package name */
    protected volatile boolean f23974b;

    /* renamed from: c, reason: collision with root package name */
    protected final AtomicReference f23975c;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f23976d;

    /* renamed from: e, reason: collision with root package name */
    protected final GoogleApiAvailability f23977e;

    f0(LifecycleFragment lifecycleFragment, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment);
        this.f23975c = new AtomicReference(null);
        this.f23976d = new d4.g(Looper.getMainLooper());
        this.f23977e = googleApiAvailability;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, int i5) {
        this.f23975c.set(null);
        m(connectionResult, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f23975c.set(null);
        n();
    }

    private static final int p(c0 c0Var) {
        if (c0Var == null) {
            return -1;
        }
        return c0Var.a();
    }

    @Override // x3.AbstractC2481h
    public final void e(int i5, int i6, Intent intent) {
        c0 c0Var = (c0) this.f23975c.get();
        if (i5 != 1) {
            if (i5 == 2) {
                int isGooglePlayServicesAvailable = this.f23977e.isGooglePlayServicesAvailable(b());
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
        } else if (i6 == -1) {
            o();
            return;
        } else if (i6 == 0) {
            if (c0Var != null) {
                l(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c0Var.b().toString()), p(c0Var));
                return;
            }
            return;
        }
        if (c0Var != null) {
            l(c0Var.b(), c0Var.a());
        }
    }

    @Override // x3.AbstractC2481h
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f23975c.set(bundle.getBoolean("resolving_error", false) ? new c0(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // x3.AbstractC2481h
    public final void i(Bundle bundle) {
        super.i(bundle);
        c0 c0Var = (c0) this.f23975c.get();
        if (c0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c0Var.a());
        bundle.putInt("failed_status", c0Var.b().J2());
        bundle.putParcelable("failed_resolution", c0Var.b().L2());
    }

    @Override // x3.AbstractC2481h
    public void j() {
        super.j();
        this.f23974b = true;
    }

    @Override // x3.AbstractC2481h
    public void k() {
        super.k();
        this.f23974b = false;
    }

    protected abstract void m(ConnectionResult connectionResult, int i5);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new ConnectionResult(13, null), p((c0) this.f23975c.get()));
    }

    public final void s(ConnectionResult connectionResult, int i5) {
        AtomicReference atomicReference;
        c0 c0Var = new c0(connectionResult, i5);
        do {
            atomicReference = this.f23975c;
            if (k.b.a(atomicReference, null, c0Var)) {
                this.f23976d.post(new e0(this, c0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
