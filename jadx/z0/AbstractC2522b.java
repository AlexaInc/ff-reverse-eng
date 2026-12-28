package z0;

import G7.n;
import O7.O;
import Y4.d;
import androidx.concurrent.futures.c;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: z0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2522b {

    /* renamed from: z0.b$a */
    static final class a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a f24079b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ O f24080c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c.a aVar, O o5) {
            super(1);
            this.f24079b = aVar;
            this.f24080c = o5;
        }

        public final void a(Throwable th) {
            if (th == null) {
                this.f24079b.c(this.f24080c.f());
            } else if (th instanceof CancellationException) {
                this.f24079b.d();
            } else {
                this.f24079b.f(th);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    public static final d b(final O o5, final Object obj) {
        Intrinsics.checkNotNullParameter(o5, "<this>");
        d a5 = c.a(new c.InterfaceC0089c() { // from class: z0.a
            @Override // androidx.concurrent.futures.c.InterfaceC0089c
            public final Object a(c.a aVar) {
                Object d5;
                d5 = AbstractC2522b.d(o5, obj, aVar);
                return d5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(a5, "getFuture { completer ->…      }\n        tag\n    }");
        return a5;
    }

    public static /* synthetic */ d c(O o5, Object obj, int i5, Object obj2) {
        if ((i5 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(o5, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(O o5, Object obj, c.a aVar) {
        Intrinsics.checkNotNullParameter(o5, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(aVar, "completer");
        o5.u(new a(aVar, o5));
        return obj;
    }
}
