package t3;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.AbstractC0817c;
import java.util.Iterator;
import z3.C2539d;

/* renamed from: t3.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2382g extends AbstractC0817c {

    /* renamed from: K, reason: collision with root package name */
    private final GoogleSignInOptions f23098K;

    public C2382g(Context context, Looper looper, C2539d c2539d, GoogleSignInOptions googleSignInOptions, c.a aVar, c.b bVar) {
        super(context, looper, 91, c2539d, aVar, bVar);
        GoogleSignInOptions.a aVar2 = googleSignInOptions != null ? new GoogleSignInOptions.a(googleSignInOptions) : new GoogleSignInOptions.a();
        aVar2.g(c4.b.a());
        if (!c2539d.d().isEmpty()) {
            Iterator it = c2539d.d().iterator();
            while (it.hasNext()) {
                aVar2.f((Scope) it.next(), new Scope[0]);
            }
        }
        this.f23098K = aVar2.a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return AbstractC0820j.f12944a;
    }

    public final GoogleSignInOptions o0() {
        return this.f23098K;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof C2394s ? (C2394s) queryLocalInterface : new C2394s(iBinder);
    }
}
