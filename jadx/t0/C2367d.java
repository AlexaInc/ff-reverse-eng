package t0;

import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import kotlin.jvm.internal.Intrinsics;
import u0.C2410g;

/* renamed from: t0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2367d {

    /* renamed from: a, reason: collision with root package name */
    private final a0 f23067a;

    /* renamed from: b, reason: collision with root package name */
    private final X.c f23068b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC2364a f23069c;

    public C2367d(a0 a0Var, X.c cVar, AbstractC2364a abstractC2364a) {
        Intrinsics.checkNotNullParameter(a0Var, "store");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
        this.f23067a = a0Var;
        this.f23068b = cVar;
        this.f23069c = abstractC2364a;
    }

    public static /* synthetic */ V b(C2367d c2367d, L7.b bVar, String str, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str = C2410g.f23128a.c(bVar);
        }
        return c2367d.a(bVar, str);
    }

    public final V a(L7.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "modelClass");
        Intrinsics.checkNotNullParameter(str, "key");
        V b5 = this.f23067a.b(str);
        if (!bVar.c(b5)) {
            C2365b c2365b = new C2365b(this.f23069c);
            c2365b.c(C2410g.a.f23129a, str);
            V a5 = AbstractC2368e.a(this.f23068b, bVar, c2365b);
            this.f23067a.d(str, a5);
            return a5;
        }
        Object obj = this.f23068b;
        if (obj instanceof X.e) {
            Intrinsics.c(b5);
            ((X.e) obj).d(b5);
        }
        Intrinsics.d(b5, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return b5;
    }
}
