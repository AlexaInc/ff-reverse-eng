package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0316p extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0316p f2069c = new C0316p();

    private C0316p() {
        super(8, 9);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
