package t0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC2364a;

/* renamed from: t0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2365b extends AbstractC2364a {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2365b() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C2365b.<init>():void");
    }

    @Override // t0.AbstractC2364a
    public Object a(AbstractC2364a.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "key");
        return b().get(bVar);
    }

    public final void c(AbstractC2364a.b bVar, Object obj) {
        Intrinsics.checkNotNullParameter(bVar, "key");
        b().put(bVar, obj);
    }

    public C2365b(AbstractC2364a abstractC2364a) {
        Intrinsics.checkNotNullParameter(abstractC2364a, "initialExtras");
        b().putAll(abstractC2364a.b());
    }

    public /* synthetic */ C2365b(AbstractC2364a abstractC2364a, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? AbstractC2364a.C0251a.f23065b : abstractC2364a);
    }
}
