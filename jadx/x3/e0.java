package x3;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f23952a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ f0 f23953b;

    e0(f0 f0Var, c0 c0Var) {
        this.f23953b = f0Var;
        this.f23952a = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f23953b.f23974b) {
            ConnectionResult b5 = this.f23952a.b();
            if (b5.M2()) {
                f0 f0Var = this.f23953b;
                f0Var.f23979a.startActivityForResult(GoogleApiActivity.a(f0Var.b(), (PendingIntent) AbstractC2546k.l(b5.L2()), this.f23952a.a(), false), 1);
                return;
            }
            f0 f0Var2 = this.f23953b;
            if (f0Var2.f23977e.getErrorResolutionIntent(f0Var2.b(), b5.J2(), null) != null) {
                f0 f0Var3 = this.f23953b;
                f0Var3.f23977e.zag(f0Var3.b(), f0Var3.f23979a, b5.J2(), 2, this.f23953b);
                return;
            }
            if (b5.J2() != 18) {
                this.f23953b.l(b5, this.f23952a.a());
                return;
            }
            f0 f0Var4 = this.f23953b;
            Dialog zab = f0Var4.f23977e.zab(f0Var4.b(), f0Var4);
            f0 f0Var5 = this.f23953b;
            f0Var5.f23977e.zac(f0Var5.b().getApplicationContext(), new d0(this, zab));
        }
    }
}
