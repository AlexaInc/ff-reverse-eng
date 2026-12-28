package androidx.lifecycle;

import O7.M0;
import O7.r0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0520p {
    public static final AbstractC0516l a(AbstractC0515k abstractC0515k) {
        C0517m c0517m;
        Intrinsics.checkNotNullParameter(abstractC0515k, "<this>");
        do {
            C0517m c0517m2 = (C0517m) abstractC0515k.c().get();
            if (c0517m2 != null) {
                return c0517m2;
            }
            c0517m = new C0517m(abstractC0515k, M0.b((r0) null, 1, (Object) null).h(O7.X.c().Q()));
        } while (!k.b.a(abstractC0515k.c(), null, c0517m));
        c0517m.i();
        return c0517m;
    }
}
