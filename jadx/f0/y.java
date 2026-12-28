package f0;

import kotlin.Unit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class y {

    static final class a extends x7.l implements F7.n {

        /* renamed from: a, reason: collision with root package name */
        int f18712a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18713b;

        a(v7.c cVar) {
            super(3, cVar);
        }

        public /* bridge */ /* synthetic */ Object d(Object obj, Object obj2, Object obj3) {
            return g((r) obj, ((Boolean) obj2).booleanValue(), (v7.c) obj3);
        }

        public final Object g(r rVar, boolean z5, v7.c cVar) {
            a aVar = new a(cVar);
            aVar.f18713b = rVar;
            return aVar.invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f18712a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
                return obj;
            }
            s7.q.b(obj);
            r rVar = (r) this.f18713b;
            this.f18712a = 1;
            Object a5 = rVar.a(this);
            return a5 == e5 ? e5 : a5;
        }
    }

    public static final Object a(x xVar, v7.c cVar) {
        return xVar.d(new a(null), cVar);
    }
}
