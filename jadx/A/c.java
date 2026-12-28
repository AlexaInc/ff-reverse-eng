package A;

import A.e;
import O7.H;
import O7.X;
import android.view.Choreographer;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import s7.q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final c f3a = new c();

    /* renamed from: b, reason: collision with root package name */
    private static final Choreographer f4b = (Choreographer) O7.g.e(X.c().Q(), new a(null));

    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f5a;

        a(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return new a(cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            w7.b.e();
            if (this.f5a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            return Choreographer.getInstance();
        }
    }

    private c() {
    }

    public Object G(Object obj, Function2 function2) {
        return e.a.a(this, obj, function2);
    }

    public CoroutineContext.Element b(CoroutineContext.b bVar) {
        return e.a.b(this, bVar);
    }

    public /* synthetic */ CoroutineContext.b getKey() {
        return d.a(this);
    }

    public CoroutineContext h(CoroutineContext coroutineContext) {
        return e.a.d(this, coroutineContext);
    }

    public CoroutineContext r(CoroutineContext.b bVar) {
        return e.a.c(this, bVar);
    }
}
