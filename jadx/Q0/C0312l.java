package Q0;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0312l extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0312l f2065c = new C0312l();

    private C0312l() {
        super(3, 4);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        if (Build.VERSION.SDK_INT >= 23) {
            gVar.J("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
        }
    }
}
