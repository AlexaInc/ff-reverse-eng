package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.AbstractC0816b;
import com.google.android.gms.common.internal.AbstractC0817c;
import com.google.android.gms.common.internal.zat;
import t3.C2377b;
import t4.InterfaceC2400c;
import z3.AbstractC2546k;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends AbstractC0817c implements s4.e {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f16775O = 0;

    /* renamed from: K, reason: collision with root package name */
    private final boolean f16776K;

    /* renamed from: L, reason: collision with root package name */
    private final C2539d f16777L;

    /* renamed from: M, reason: collision with root package name */
    private final Bundle f16778M;

    /* renamed from: N, reason: collision with root package name */
    private final Integer f16779N;

    public a(Context context, Looper looper, boolean z5, C2539d c2539d, Bundle bundle, c.a aVar, c.b bVar) {
        super(context, looper, 44, c2539d, aVar, bVar);
        this.f16776K = true;
        this.f16777L = c2539d;
        this.f16778M = bundle;
        this.f16779N = c2539d.k();
    }

    public static Bundle o0(C2539d c2539d) {
        c2539d.j();
        Integer k5 = c2539d.k();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c2539d.a());
        if (k5 != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", k5.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Bundle A() {
        if (!y().getPackageName().equals(this.f16777L.g())) {
            this.f16778M.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f16777L.g());
        }
        return this.f16778M;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return AbstractC0820j.f12944a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final boolean n() {
        return this.f16776K;
    }

    @Override // s4.e
    public final void o(InterfaceC2400c interfaceC2400c) {
        AbstractC2546k.m(interfaceC2400c, "Expecting a valid ISignInCallbacks");
        try {
            Account c5 = this.f16777L.c();
            ((c) D()).M1(new zai(1, new zat(c5, ((Integer) AbstractC2546k.l(this.f16779N)).intValue(), "<<default account>>".equals(c5.name) ? C2377b.b(y()).c() : null)), interfaceC2400c);
        } catch (RemoteException e5) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                interfaceC2400c.M(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e5);
            }
        }
    }

    @Override // s4.e
    public final void p() {
        f(new AbstractC0816b.d(this));
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof c ? (c) queryLocalInterface : new c(iBinder);
    }
}
