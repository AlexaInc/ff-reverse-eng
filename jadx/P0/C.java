package P0;

import P0.y;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class C {
    public static final y c(final I i5, final String str, final Executor executor, final Function0 function0) {
        Intrinsics.checkNotNullParameter(i5, "tracer");
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(function0, "block");
        final androidx.lifecycle.A a5 = new androidx.lifecycle.A(y.f1902b);
        Y4.d a6 = androidx.concurrent.futures.c.a(new c.InterfaceC0089c() { // from class: P0.A
            @Override // androidx.concurrent.futures.c.InterfaceC0089c
            public final Object a(c.a aVar) {
                Unit d5;
                d5 = C.d(executor, i5, str, function0, a5, aVar);
                return d5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(a6, "getFuture { completer ->…}\n            }\n        }");
        return new z(a5, a6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Executor executor, final I i5, final String str, final Function0 function0, final androidx.lifecycle.A a5, final c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "completer");
        executor.execute(new Runnable() { // from class: P0.B
            @Override // java.lang.Runnable
            public final void run() {
                C.e(I.this, str, function0, a5, aVar);
            }
        });
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(I i5, String str, Function0 function0, androidx.lifecycle.A a5, c.a aVar) {
        boolean isEnabled = i5.isEnabled();
        if (isEnabled) {
            try {
                i5.a(str);
            } finally {
                if (isEnabled) {
                    i5.b();
                }
            }
        }
        try {
            function0.invoke();
            y.b.c cVar = y.f1901a;
            a5.m(cVar);
            aVar.c(cVar);
        } catch (Throwable th) {
            a5.m(new y.b.a(th));
            aVar.f(th);
        }
        Unit unit = Unit.a;
    }
}
