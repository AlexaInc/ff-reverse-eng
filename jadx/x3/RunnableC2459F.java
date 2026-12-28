package x3;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import java.util.Map;

/* renamed from: x3.F, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC2459F implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f23890a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2460G f23891b;

    RunnableC2459F(C2460G c2460g, ConnectionResult connectionResult) {
        this.f23890a = connectionResult;
        this.f23891b = c2460g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        C2475b c2475b;
        a.f fVar;
        a.f fVar2;
        a.f fVar3;
        a.f fVar4;
        C2460G c2460g = this.f23891b;
        map = c2460g.f23897f.f23968j;
        c2475b = c2460g.f23893b;
        C2457D c2457d = (C2457D) map.get(c2475b);
        if (c2457d == null) {
            return;
        }
        if (!this.f23890a.N2()) {
            c2457d.I(this.f23890a, null);
            return;
        }
        this.f23891b.f23896e = true;
        fVar = this.f23891b.f23892a;
        if (fVar.n()) {
            this.f23891b.i();
            return;
        }
        try {
            C2460G c2460g2 = this.f23891b;
            fVar3 = c2460g2.f23892a;
            fVar4 = c2460g2.f23892a;
            fVar3.b(null, fVar4.a());
        } catch (SecurityException e5) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e5);
            fVar2 = this.f23891b.f23892a;
            fVar2.c("Failed to get service from broker.");
            c2457d.I(new ConnectionResult(10), null);
        }
    }
}
