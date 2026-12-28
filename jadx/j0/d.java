package j0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s7.q;
import x7.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements f0.h {

    /* renamed from: a, reason: collision with root package name */
    private final f0.h f19383a;

    static final class a extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f19384a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f19385b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f19386c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, v7.c cVar) {
            super(2, cVar);
            this.f19386c = function2;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            a aVar = new a(this.f19386c, cVar);
            aVar.f19385b = obj;
            return aVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, v7.c cVar) {
            return create(fVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f19384a;
            if (i5 == 0) {
                q.b(obj);
                f fVar = (f) this.f19385b;
                Function2 function2 = this.f19386c;
                this.f19384a = 1;
                obj = function2.invoke(fVar, this);
                if (obj == e5) {
                    return e5;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            f fVar2 = (f) obj;
            Intrinsics.d(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((C1606c) fVar2).f();
            return fVar2;
        }
    }

    public d(f0.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "delegate");
        this.f19383a = hVar;
    }

    @Override // f0.h
    public Object a(Function2 function2, v7.c cVar) {
        return this.f19383a.a(new a(function2, null), cVar);
    }

    @Override // f0.h
    public R7.e getData() {
        return this.f19383a.getData();
    }
}
