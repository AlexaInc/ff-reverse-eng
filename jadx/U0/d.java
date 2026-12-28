package U0;

import G7.n;
import O7.H;
import O7.J;
import O7.S;
import O7.r0;
import P0.AbstractC0299u;
import P0.C0283d;
import Q7.p;
import Q7.r;
import Q7.u;
import U0.b;
import Y0.w;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s7.q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements V0.d {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectivityManager f2654a;

    /* renamed from: b, reason: collision with root package name */
    private final long f2655b;

    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f2656a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f2657b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ C0283d f2658c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f2659d;

        /* renamed from: U0.d$a$a, reason: collision with other inner class name */
        static final class C0055a extends n implements Function0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0 f2660b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0055a(Function0 function0) {
                super(0);
                this.f2660b = function0;
            }

            public final void c() {
                this.f2660b.invoke();
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                c();
                return Unit.a;
            }
        }

        static final class b extends n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f2661b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f2662c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(r0 r0Var, r rVar) {
                super(1);
                this.f2661b = r0Var;
                this.f2662c = rVar;
            }

            public final void a(U0.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "it");
                r0.a.a(this.f2661b, (CancellationException) null, 1, (Object) null);
                this.f2662c.B(bVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((U0.b) obj);
                return Unit.a;
            }
        }

        static final class c extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f2663a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f2664b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f2665c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d dVar, r rVar, v7.c cVar) {
                super(2, cVar);
                this.f2664b = dVar;
                this.f2665c = rVar;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return new c(this.f2664b, this.f2665c, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                String str;
                Object e5 = w7.b.e();
                int i5 = this.f2663a;
                if (i5 == 0) {
                    q.b(obj);
                    long j5 = this.f2664b.f2655b;
                    this.f2663a = 1;
                    if (S.a(j5, this) == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                AbstractC0299u e6 = AbstractC0299u.e();
                str = l.f2685a;
                e6.a(str, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.f2664b.f2655b + " ms");
                this.f2665c.B(new b.C0053b(7));
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0283d c0283d, d dVar, v7.c cVar) {
            super(2, cVar);
            this.f2658c = c0283d;
            this.f2659d = dVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            a aVar = new a(this.f2658c, this.f2659d, cVar);
            aVar.f2657b = obj;
            return aVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r rVar, v7.c cVar) {
            return create(rVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f2656a;
            if (i5 == 0) {
                q.b(obj);
                r rVar = (r) this.f2657b;
                NetworkRequest d5 = this.f2658c.d();
                if (d5 == null) {
                    u.a.a(rVar.o(), (Throwable) null, 1, (Object) null);
                    return Unit.a;
                }
                b bVar = new b(O7.g.d(rVar, (CoroutineContext) null, (J) null, new c(this.f2659d, rVar, null), 3, (Object) null), rVar);
                C0055a c0055a = new C0055a(Build.VERSION.SDK_INT >= 30 ? j.f2670a.c(this.f2659d.f2654a, d5, bVar) : U0.c.f2649b.a(this.f2659d.f2654a, d5, bVar));
                this.f2656a = 1;
                if (p.a(rVar, c0055a, this) == e5) {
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

    public d(ConnectivityManager connectivityManager, long j5) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connManager");
        this.f2654a = connectivityManager;
        this.f2655b = j5;
    }

    @Override // V0.d
    public boolean a(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        if (b(wVar)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return wVar.f3467j.d() != null;
    }

    @Override // V0.d
    public R7.e c(C0283d c0283d) {
        Intrinsics.checkNotNullParameter(c0283d, "constraints");
        return R7.g.c(new a(c0283d, this, null));
    }

    public /* synthetic */ d(ConnectivityManager connectivityManager, long j5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i5 & 2) != 0 ? 1000L : j5);
    }
}
