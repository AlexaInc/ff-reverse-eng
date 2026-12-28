package U0;

import O7.E;
import O7.H;
import O7.I;
import O7.J;
import O7.r0;
import P0.AbstractC0299u;
import Y0.w;
import android.content.Context;
import android.net.ConnectivityManager;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s7.q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2685a;

    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f2686a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f2687b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ w f2688c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f2689d;

        /* renamed from: U0.l$a$a, reason: collision with other inner class name */
        static final class C0057a implements R7.f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f2690a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ w f2691b;

            C0057a(f fVar, w wVar) {
                this.f2690a = fVar;
                this.f2691b = wVar;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object e(b bVar, v7.c cVar) {
                this.f2690a.e(this.f2691b, bVar);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, w wVar, f fVar, v7.c cVar) {
            super(2, cVar);
            this.f2687b = kVar;
            this.f2688c = wVar;
            this.f2689d = fVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return new a(this.f2687b, this.f2688c, this.f2689d, cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f2686a;
            if (i5 == 0) {
                q.b(obj);
                R7.e b5 = this.f2687b.b(this.f2688c);
                C0057a c0057a = new C0057a(this.f2689d, this.f2688c);
                this.f2686a = 1;
                if (b5.b(c0057a, this) == e5) {
                    return e5;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.a;
        }
    }

    static {
        String i5 = AbstractC0299u.i("WorkConstraintsTracker");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f2685a = i5;
    }

    public static final d a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new d((ConnectivityManager) systemService, 0L, 2, null);
    }

    public static final r0 c(k kVar, w wVar, E e5, f fVar) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(wVar, "spec");
        Intrinsics.checkNotNullParameter(e5, "dispatcher");
        Intrinsics.checkNotNullParameter(fVar, "listener");
        return O7.g.d(I.a(e5), (CoroutineContext) null, (J) null, new a(kVar, wVar, fVar, null), 3, (Object) null);
    }
}
