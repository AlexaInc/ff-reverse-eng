package m4;

import j$.util.Objects;

/* renamed from: m4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2183l extends AbstractRunnableC2176e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC2184m f21889b;

    C2183l(ServiceConnectionC2184m serviceConnectionC2184m) {
        Objects.requireNonNull(serviceConnectionC2184m);
        this.f21889b = serviceConnectionC2184m;
    }

    @Override // m4.AbstractRunnableC2176e
    public final void b() {
        o oVar = this.f21889b.f21890a;
        o.s(oVar);
        oVar.f21904m = null;
        oVar.f21898g = false;
    }
}
