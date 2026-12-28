package x3;

import com.google.android.gms.common.ConnectionResult;

/* renamed from: x3.P, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC2469P implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BinderC2472T f23915a;

    RunnableC2469P(BinderC2472T binderC2472T) {
        this.f23915a = binderC2472T;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2471S interfaceC2471S;
        interfaceC2471S = this.f23915a.f23925m;
        interfaceC2471S.b(new ConnectionResult(4));
    }
}
