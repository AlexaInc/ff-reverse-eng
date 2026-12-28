package Q0;

import C0.r;
import P0.InterfaceC0281b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0304d extends r.b {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0281b f2058a;

    public C0304d(InterfaceC0281b interfaceC0281b) {
        Intrinsics.checkNotNullParameter(interfaceC0281b, "clock");
        this.f2058a = interfaceC0281b;
    }

    private final long d() {
        return this.f2058a.a() - I.f1979a;
    }

    private final String e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // C0.r.b
    public void c(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        super.c(gVar);
        gVar.v();
        try {
            gVar.J(e());
            gVar.F0();
        } finally {
            gVar.b1();
        }
    }
}
