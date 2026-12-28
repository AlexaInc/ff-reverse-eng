package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0315o extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0315o f2068c = new C0315o();

    private C0315o() {
        super(7, 8);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
