package x3;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import z3.AbstractC2546k;

/* renamed from: x3.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2495v extends f0 {

    /* renamed from: f, reason: collision with root package name */
    private final y.b f24003f;

    /* renamed from: g, reason: collision with root package name */
    private final C2479f f24004g;

    C2495v(LifecycleFragment lifecycleFragment, C2479f c2479f, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment, googleApiAvailability);
        this.f24003f = new y.b();
        this.f24004g = c2479f;
        this.f23979a.d("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C2479f c2479f, C2475b c2475b) {
        LifecycleFragment c5 = AbstractC2481h.c(activity);
        C2495v c2495v = (C2495v) c5.a("ConnectionlessLifecycleHelper", C2495v.class);
        if (c2495v == null) {
            c2495v = new C2495v(c5, c2479f, GoogleApiAvailability.getInstance());
        }
        AbstractC2546k.m(c2475b, "ApiKey cannot be null");
        c2495v.f24003f.add(c2475b);
        c2479f.b(c2495v);
    }

    private final void v() {
        if (this.f24003f.isEmpty()) {
            return;
        }
        this.f24004g.b(this);
    }

    @Override // x3.AbstractC2481h
    public final void h() {
        super.h();
        v();
    }

    @Override // x3.f0, x3.AbstractC2481h
    public final void j() {
        super.j();
        v();
    }

    @Override // x3.f0, x3.AbstractC2481h
    public final void k() {
        super.k();
        this.f24004g.c(this);
    }

    @Override // x3.f0
    protected final void m(ConnectionResult connectionResult, int i5) {
        this.f24004g.F(connectionResult, i5);
    }

    @Override // x3.f0
    protected final void n() {
        this.f24004g.G();
    }

    final y.b t() {
        return this.f24003f;
    }
}
