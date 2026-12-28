package b3;

import f3.AbstractC1483a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {
    public static void a(Z2.i iVar, Z2.f fVar) {
        if (!(iVar instanceof s)) {
            AbstractC1483a.g("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", iVar);
        } else {
            u.c().e().l(((s) iVar).d().f(fVar), 1);
        }
    }
}
