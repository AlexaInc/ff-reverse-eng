package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0307g extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0307g f2060c = new C0307g();

    private C0307g() {
        super(11, 12);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
