package U3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC0816b;
import com.google.android.gms.common.internal.AbstractC0817c;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.internal.games_v2.zzan;
import com.google.android.gms.tasks.TaskCompletionSource;
import h4.AbstractC1547f;
import h4.AbstractC1579v0;
import java.util.Set;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.AbstractC2546k;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends AbstractC0817c {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f2862T = 0;

    /* renamed from: K, reason: collision with root package name */
    private final AbstractC1547f f2863K;

    /* renamed from: L, reason: collision with root package name */
    private final String f2864L;

    /* renamed from: M, reason: collision with root package name */
    private PlayerEntity f2865M;

    /* renamed from: N, reason: collision with root package name */
    private GameEntity f2866N;

    /* renamed from: O, reason: collision with root package name */
    private final i f2867O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f2868P;

    /* renamed from: Q, reason: collision with root package name */
    private final long f2869Q;

    /* renamed from: R, reason: collision with root package name */
    private final T3.u f2870R;

    /* renamed from: S, reason: collision with root package name */
    private final j f2871S;

    public c(Context context, Looper looper, C2539d c2539d, T3.u uVar, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j, j jVar) {
        super(context, looper, 1, c2539d, interfaceC2478e, interfaceC2483j);
        this.f2863K = new u(this);
        this.f2868P = false;
        this.f2864L = c2539d.g();
        this.f2871S = (j) AbstractC2546k.l(jVar);
        i d5 = i.d(this, c2539d.f());
        this.f2867O = d5;
        this.f2869Q = hashCode();
        this.f2870R = uVar;
        boolean z5 = uVar.f2578h;
        if (c2539d.i() != null || (context instanceof Activity)) {
            d5.f(c2539d.i());
        }
    }

    private static void u0(RemoteException remoteException) {
        AbstractC1579v0.g("GamesGmsClientImpl", "service died", remoteException);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Bundle A() {
        String locale = y().getResources().getConfiguration().locale.toString();
        Bundle a5 = this.f2870R.a();
        a5.putString("com.google.android.gms.games.key.gamePackageName", this.f2864L);
        a5.putString("com.google.android.gms.games.key.desiredLocale", locale);
        a5.putParcelable("com.google.android.gms.games.key.popupWindowToken", new BinderWrapper(this.f2867O.c()));
        if (!a5.containsKey("com.google.android.gms.games.key.API_VERSION")) {
            a5.putInt("com.google.android.gms.games.key.API_VERSION", 9);
        }
        a5.putBundle("com.google.android.gms.games.key.signInOptions", com.google.android.gms.signin.internal.a.o0(k0()));
        return a5;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.games.internal.IGamesService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.games.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final /* bridge */ /* synthetic */ void K(IInterface iInterface) {
        h hVar = (h) iInterface;
        super.K(hVar);
        if (this.f2868P) {
            this.f2867O.g();
            this.f2868P = false;
        }
        boolean z5 = this.f2870R.f2571a;
        try {
            hVar.M1(new v(new zzan(this.f2867O.e())), this.f2869Q);
        } catch (RemoteException e5) {
            u0(e5);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final void L(ConnectionResult connectionResult) {
        super.L(connectionResult);
        this.f2868P = false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final void N(int i5, IBinder iBinder, Bundle bundle, int i6) {
        if (i5 == 0) {
            i5 = 0;
            if (bundle != null) {
                bundle.setClassLoader(c.class.getClassLoader());
                this.f2868P = bundle.getBoolean("show_welcome_popup");
                this.f2865M = (PlayerEntity) bundle.getParcelable("com.google.android.gms.games.current_player");
                this.f2866N = (GameEntity) bundle.getParcelable("com.google.android.gms.games.current_game");
            }
        }
        super.N(i5, iBinder, bundle, i6);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final boolean O() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0817c, com.google.android.gms.common.api.a.f
    public final Set a() {
        return C();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final void f(AbstractC0816b.c cVar) {
        this.f2865M = null;
        this.f2866N = null;
        super.f(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final void g() {
        this.f2868P = false;
        if (i()) {
            try {
                this.f2863K.a();
                ((h) D()).W1(this.f2869Q);
            } catch (RemoteException unused) {
                AbstractC1579v0.f("GamesGmsClientImpl", "Failed to notify client disconnect.");
            }
        }
        super.g();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final void h(AbstractC0816b.e eVar) {
        try {
            w wVar = new w(eVar);
            this.f2863K.a();
            try {
                ((h) D()).R1(new x(wVar));
            } catch (SecurityException unused) {
                wVar.a(T3.e.b(4));
            }
        } catch (RemoteException unused2) {
            eVar.a();
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return AbstractC0820j.f12944a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final boolean n() {
        if (this.f2870R.f2586y.b()) {
            return false;
        }
        String str = this.f2870R.f2582l;
        return true;
    }

    public final void o0(TaskCompletionSource taskCompletionSource, String str, boolean z5) {
        ((h) D()).N1(new B(taskCompletionSource), str, z5);
    }

    public final void p0(TaskCompletionSource taskCompletionSource, String str) {
        try {
            ((h) D()).O1(taskCompletionSource == null ? null : new z(taskCompletionSource), str, this.f2867O.c(), this.f2867O.b());
        } catch (SecurityException e5) {
            T3.g.b(taskCompletionSource, e5);
        }
    }

    public final void q0(TaskCompletionSource taskCompletionSource, String str, int i5) {
        try {
            ((h) D()).P1(taskCompletionSource == null ? null : new y(taskCompletionSource), str, i5, this.f2867O.c(), this.f2867O.b());
        } catch (SecurityException e5) {
            T3.g.b(taskCompletionSource, e5);
        }
    }

    final void r0(IBinder iBinder, Bundle bundle) {
        if (i()) {
            if (this.f2870R.f2586y.d() && this.f2871S.c()) {
                return;
            }
            try {
                ((h) D()).Q1(iBinder, bundle);
                this.f2871S.b();
            } catch (RemoteException e5) {
                u0(e5);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.IGamesService");
        return queryLocalInterface instanceof h ? (h) queryLocalInterface : new h(iBinder);
    }

    public final void s0(p pVar) {
        pVar.e(this.f2867O);
    }

    public final void t0(TaskCompletionSource taskCompletionSource, String str) {
        try {
            ((h) D()).S1(taskCompletionSource == null ? null : new z(taskCompletionSource), str, this.f2867O.c(), this.f2867O.b());
        } catch (SecurityException e5) {
            T3.g.b(taskCompletionSource, e5);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Feature[] v() {
        return T3.m.f2564h;
    }

    final void v0() {
        if (i()) {
            try {
                ((h) D()).V1();
            } catch (RemoteException e5) {
                u0(e5);
            }
        }
    }

    public final void w0(TaskCompletionSource taskCompletionSource, String str, int i5) {
        try {
            ((h) D()).X1(taskCompletionSource == null ? null : new y(taskCompletionSource), str, i5, this.f2867O.c(), this.f2867O.b());
        } catch (SecurityException e5) {
            T3.g.b(taskCompletionSource, e5);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Bundle x() {
        return null;
    }

    public final void x0(TaskCompletionSource taskCompletionSource, boolean z5) {
        try {
            ((h) D()).Y1(new A(taskCompletionSource), z5);
        } catch (SecurityException e5) {
            T3.g.b(taskCompletionSource, e5);
        }
    }
}
