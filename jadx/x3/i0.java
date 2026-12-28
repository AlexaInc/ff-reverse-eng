package x3;

import android.os.Bundle;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2481h f23982a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f23983b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ j0 f23984c;

    i0(j0 j0Var, AbstractC2481h abstractC2481h, String str) {
        this.f23982a = abstractC2481h;
        this.f23983b = str;
        Objects.requireNonNull(j0Var);
        this.f23984c = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        j0 j0Var = this.f23984c;
        if (j0Var.k() > 0) {
            AbstractC2481h abstractC2481h = this.f23982a;
            if (j0Var.l() != null) {
                bundle = j0Var.l().getBundle(this.f23983b);
            } else {
                bundle = null;
            }
            abstractC2481h.f(bundle);
        }
        if (j0Var.k() >= 2) {
            this.f23982a.j();
        }
        if (j0Var.k() >= 3) {
            this.f23982a.h();
        }
        if (j0Var.k() >= 4) {
            this.f23982a.k();
        }
        if (j0Var.k() >= 5) {
            this.f23982a.g();
        }
    }
}
