package x3;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import w3.C2438a;

/* renamed from: x3.K, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2464K extends f0 {

    /* renamed from: f, reason: collision with root package name */
    private TaskCompletionSource f23899f;

    private C2464K(LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment, GoogleApiAvailability.getInstance());
        this.f23899f = new TaskCompletionSource();
        this.f23979a.d("GmsAvailabilityHelper", this);
    }

    public static C2464K t(Activity activity) {
        LifecycleFragment c5 = AbstractC2481h.c(activity);
        C2464K c2464k = (C2464K) c5.a("GmsAvailabilityHelper", C2464K.class);
        if (c2464k == null) {
            return new C2464K(c5);
        }
        if (c2464k.f23899f.a().isComplete()) {
            c2464k.f23899f = new TaskCompletionSource();
        }
        return c2464k;
    }

    @Override // x3.AbstractC2481h
    public final void g() {
        super.g();
        this.f23899f.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // x3.f0
    protected final void m(ConnectionResult connectionResult, int i5) {
        String K22 = connectionResult.K2();
        if (K22 == null) {
            K22 = "Error connecting to Google Play services";
        }
        this.f23899f.b(new C2438a(new Status(connectionResult, K22, connectionResult.J2())));
    }

    @Override // x3.f0
    protected final void n() {
        Activity c5 = this.f23979a.c();
        if (c5 == null) {
            this.f23899f.d(new C2438a(new Status(8)));
            return;
        }
        int isGooglePlayServicesAvailable = this.f23977e.isGooglePlayServicesAvailable(c5);
        if (isGooglePlayServicesAvailable == 0) {
            this.f23899f.e(null);
        } else {
            if (this.f23899f.a().isComplete()) {
                return;
            }
            s(new ConnectionResult(isGooglePlayServicesAvailable, null), 0);
        }
    }

    public final Task u() {
        return this.f23899f.a();
    }
}
