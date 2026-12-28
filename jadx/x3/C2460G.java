package x3;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.AbstractC0816b;
import com.google.android.gms.common.internal.InterfaceC0819e;
import java.util.Map;
import java.util.Set;

/* renamed from: x3.G, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2460G implements AbstractC0816b.c, InterfaceC2471S {

    /* renamed from: a, reason: collision with root package name */
    private final a.f f23892a;

    /* renamed from: b, reason: collision with root package name */
    private final C2475b f23893b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0819e f23894c = null;

    /* renamed from: d, reason: collision with root package name */
    private Set f23895d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23896e = false;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2479f f23897f;

    public C2460G(C2479f c2479f, a.f fVar, C2475b c2475b) {
        this.f23897f = c2479f;
        this.f23892a = fVar;
        this.f23893b = c2475b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        InterfaceC0819e interfaceC0819e;
        if (!this.f23896e || (interfaceC0819e = this.f23894c) == null) {
            return;
        }
        this.f23892a.b(interfaceC0819e, this.f23895d);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b.c
    public final void a(ConnectionResult connectionResult) {
        this.f23897f.f23972n.post(new RunnableC2459F(this, connectionResult));
    }

    @Override // x3.InterfaceC2471S
    public final void b(ConnectionResult connectionResult) {
        Map map;
        map = this.f23897f.f23968j;
        C2457D c2457d = (C2457D) map.get(this.f23893b);
        if (c2457d != null) {
            c2457d.J(connectionResult);
        }
    }

    @Override // x3.InterfaceC2471S
    public final void c(InterfaceC0819e interfaceC0819e, Set set) {
        if (interfaceC0819e == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new ConnectionResult(4));
        } else {
            this.f23894c = interfaceC0819e;
            this.f23895d = set;
            i();
        }
    }

    @Override // x3.InterfaceC2471S
    public final void d(int i5) {
        Map map;
        boolean z5;
        map = this.f23897f.f23968j;
        C2457D c2457d = (C2457D) map.get(this.f23893b);
        if (c2457d != null) {
            z5 = c2457d.f23883o;
            if (z5) {
                c2457d.J(new ConnectionResult(17));
            } else {
                c2457d.f(i5);
            }
        }
    }
}
