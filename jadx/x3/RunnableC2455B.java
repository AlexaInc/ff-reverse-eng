package x3;

import com.google.android.gms.common.api.a;

/* renamed from: x3.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC2455B implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2456C f23873a;

    RunnableC2455B(C2456C c2456c) {
        this.f23873a = c2456c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.f fVar;
        a.f fVar2;
        C2457D c2457d = this.f23873a.f23874a;
        fVar = c2457d.f23876h;
        fVar2 = c2457d.f23876h;
        fVar.c(fVar2.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
