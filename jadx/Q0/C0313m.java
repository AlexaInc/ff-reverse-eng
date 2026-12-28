package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0313m extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0313m f2066c = new C0313m();

    private C0313m() {
        super(4, 5);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        gVar.J("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
