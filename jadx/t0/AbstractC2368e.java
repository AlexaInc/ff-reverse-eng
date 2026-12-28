package t0;

import androidx.lifecycle.V;
import androidx.lifecycle.X;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2368e {
    public static final V a(X.c cVar, L7.b bVar, AbstractC2364a abstractC2364a) {
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(bVar, "modelClass");
        Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
        try {
            try {
                return cVar.c(bVar, abstractC2364a);
            } catch (AbstractMethodError unused) {
                return cVar.a(E7.a.a(bVar));
            }
        } catch (AbstractMethodError unused2) {
            return cVar.b(E7.a.a(bVar), abstractC2364a);
        }
    }
}
