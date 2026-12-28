package t3;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* renamed from: t3.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BinderC2395t extends AbstractBinderC2390o {

    /* renamed from: g, reason: collision with root package name */
    private final Context f23106g;

    public BinderC2395t(Context context) {
        this.f23106g = context;
    }

    private final void g() {
        if (com.google.android.gms.common.util.s.a(this.f23106g, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // t3.InterfaceC2391p
    public final void L() {
        g();
        C2377b b5 = C2377b.b(this.f23106g);
        GoogleSignInAccount c5 = b5.c();
        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.f12573l;
        if (c5 != null) {
            googleSignInOptions = b5.d();
        }
        com.google.android.gms.auth.api.signin.b a5 = com.google.android.gms.auth.api.signin.a.a(this.f23106g, googleSignInOptions);
        if (c5 != null) {
            a5.x();
        } else {
            a5.y();
        }
    }

    @Override // t3.InterfaceC2391p
    public final void s() {
        g();
        C2389n.b(this.f23106g).c();
    }
}
