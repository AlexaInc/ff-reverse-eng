package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K implements InterfaceC0519o {

    /* renamed from: a, reason: collision with root package name */
    private final N f7278a;

    public K(N n5) {
        Intrinsics.checkNotNullParameter(n5, "provider");
        this.f7278a = n5;
    }

    @Override // androidx.lifecycle.InterfaceC0519o
    public void d(r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(rVar, "source");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == AbstractC0515k.a.ON_CREATE) {
            rVar.getLifecycle().d(this);
            this.f7278a.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
