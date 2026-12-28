package x3;

import x3.ComponentCallbacks2C2476c;

/* renamed from: x3.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2498y implements ComponentCallbacks2C2476c.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2479f f24007a;

    C2498y(C2479f c2479f) {
        this.f24007a = c2479f;
    }

    @Override // x3.ComponentCallbacks2C2476c.a
    public final void a(boolean z5) {
        C2479f c2479f = this.f24007a;
        c2479f.f23972n.sendMessage(c2479f.f23972n.obtainMessage(1, Boolean.valueOf(z5)));
    }
}
