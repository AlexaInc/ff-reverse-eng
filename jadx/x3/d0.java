package x3;

import android.app.Dialog;
import com.google.android.gms.common.api.internal.zabu;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d0 extends zabu {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f23950a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ e0 f23951b;

    d0(e0 e0Var, Dialog dialog) {
        this.f23950a = dialog;
        this.f23951b = e0Var;
    }

    @Override // com.google.android.gms.common.api.internal.zabu
    public final void a() {
        this.f23951b.f23953b.o();
        if (this.f23950a.isShowing()) {
            this.f23950a.dismiss();
        }
    }
}
