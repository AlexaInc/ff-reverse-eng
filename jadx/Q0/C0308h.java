package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0308h extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0308h f2061c = new C0308h();

    private C0308h() {
        super(12, 13);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        gVar.J("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
