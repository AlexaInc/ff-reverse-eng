package V0;

import G7.n;
import P0.C0283d;
import Q7.p;
import Q7.r;
import U0.b;
import Y0.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s7.q;
import x7.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private final W0.h f2908a;

    /* renamed from: V0.a$a, reason: collision with other inner class name */
    static final class C0061a extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f2909a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f2910b;

        /* renamed from: V0.a$a$a, reason: collision with other inner class name */
        static final class C0062a extends n implements Function0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f2912b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f2913c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0062a(a aVar, b bVar) {
                super(0);
                this.f2912b = aVar;
                this.f2913c = bVar;
            }

            public final void c() {
                this.f2912b.f2908a.f(this.f2913c);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                c();
                return Unit.a;
            }
        }

        /* renamed from: V0.a$a$b */
        public static final class b implements U0.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f2914a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ r f2915b;

            b(a aVar, r rVar) {
                this.f2914a = aVar;
                this.f2915b = rVar;
            }

            @Override // U0.a
            public void a(Object obj) {
                this.f2915b.o().B(this.f2914a.f(obj) ? new b.C0053b(this.f2914a.e()) : b.a.f2647a);
            }
        }

        C0061a(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            C0061a c0061a = a.this.new C0061a(cVar);
            c0061a.f2910b = obj;
            return c0061a;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r rVar, v7.c cVar) {
            return create(rVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f2909a;
            if (i5 == 0) {
                q.b(obj);
                r rVar = (r) this.f2910b;
                b bVar = new b(a.this, rVar);
                a.this.f2908a.c(bVar);
                C0062a c0062a = new C0062a(a.this, bVar);
                this.f2909a = 1;
                if (p.a(rVar, c0062a, this) == e5) {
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

    public a(W0.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.f2908a = hVar;
    }

    @Override // V0.d
    public boolean a(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return b(wVar) && f(this.f2908a.e());
    }

    @Override // V0.d
    public R7.e c(C0283d c0283d) {
        Intrinsics.checkNotNullParameter(c0283d, "constraints");
        return R7.g.c(new C0061a(null));
    }

    protected abstract int e();

    protected abstract boolean f(Object obj);
}
