package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0303c implements D0.a {
    @Override // D0.a
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }
}
