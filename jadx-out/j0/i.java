package j0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {

    static final class a extends x7.l implements kotlin.jvm.functions.Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f25909a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ java.lang.Object f25910b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f25911c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.functions.Function2 function2, v7.InterfaceC3351c interfaceC3351c) {
            super(2, interfaceC3351c);
            this.f25911c = function2;
        }

        @Override // x7.AbstractC3459a
        public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
            j0.i.a aVar = new j0.i.a(this.f25911c, interfaceC3351c);
            aVar.f25910b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object invoke(j0.f fVar, v7.InterfaceC3351c interfaceC3351c) {
            return ((j0.i.a) create(fVar, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object e9 = w7.b.e();
            int i9 = this.f25909a;
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j0.C2295c c2295c = (j0.C2295c) this.f25910b;
                s7.AbstractC3244q.b(obj);
                return c2295c;
            }
            s7.AbstractC3244q.b(obj);
            j0.C2295c c9 = ((j0.f) this.f25910b).c();
            kotlin.jvm.functions.Function2 function2 = this.f25911c;
            this.f25910b = c9;
            this.f25909a = 1;
            return function2.invoke(c9, this) == e9 ? e9 : c9;
        }
    }

    public static final java.lang.Object a(f0.h hVar, kotlin.jvm.functions.Function2 function2, v7.InterfaceC3351c interfaceC3351c) {
        return hVar.a(new j0.i.a(function2, null), interfaceC3351c);
    }
}
