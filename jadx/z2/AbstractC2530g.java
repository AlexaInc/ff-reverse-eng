package z2;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import n2.C2214a;

/* renamed from: z2.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2530g {

    /* renamed from: a, reason: collision with root package name */
    private final R1.g f24101a;

    public AbstractC2530g(R1.g gVar) {
        this.f24101a = gVar;
    }

    public void a(C2214a c2214a) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        R1.g gVar = this.f24101a;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void b(C2214a c2214a, R1.j jVar) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        Intrinsics.checkNotNullParameter(jVar, "error");
        R1.g gVar = this.f24101a;
        if (gVar != null) {
            gVar.b(jVar);
        }
    }

    public abstract void c(C2214a c2214a, Bundle bundle);
}
