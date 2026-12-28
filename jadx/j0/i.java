package j0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import s7.q;
import x7.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class i {

    static final class a extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f19390a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f19391b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f19392c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, v7.c cVar) {
            super(2, cVar);
            this.f19392c = function2;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            a aVar = new a(this.f19392c, cVar);
            aVar.f19391b = obj;
            return aVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, v7.c cVar) {
            return create(fVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f19390a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1606c c1606c = (C1606c) this.f19391b;
                q.b(obj);
                return c1606c;
            }
            q.b(obj);
            C1606c c5 = ((f) this.f19391b).c();
            Function2 function2 = this.f19392c;
            this.f19391b = c5;
            this.f19390a = 1;
            return function2.invoke(c5, this) == e5 ? e5 : c5;
        }
    }

    public static final Object a(f0.h hVar, Function2 function2, v7.c cVar) {
        return hVar.a(new a(function2, null), cVar);
    }
}
