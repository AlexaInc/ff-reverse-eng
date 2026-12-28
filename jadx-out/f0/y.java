package f0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class y {

    static final class a extends x7.l implements F7.n {

        /* renamed from: a, reason: collision with root package name */
        int f23869a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ java.lang.Object f23870b;

        a(v7.InterfaceC3351c interfaceC3351c) {
            super(3, interfaceC3351c);
        }

        @Override // F7.n
        public /* bridge */ /* synthetic */ java.lang.Object d(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
            return g((f0.r) obj, ((java.lang.Boolean) obj2).booleanValue(), (v7.InterfaceC3351c) obj3);
        }

        public final java.lang.Object g(f0.r rVar, boolean z9, v7.InterfaceC3351c interfaceC3351c) {
            f0.y.a aVar = new f0.y.a(interfaceC3351c);
            aVar.f23870b = rVar;
            return aVar.invokeSuspend(kotlin.Unit.f27331a);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object e9 = w7.b.e();
            int i9 = this.f23869a;
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.AbstractC3244q.b(obj);
                return obj;
            }
            s7.AbstractC3244q.b(obj);
            f0.r rVar = (f0.r) this.f23870b;
            this.f23869a = 1;
            java.lang.Object a9 = rVar.a(this);
            return a9 == e9 ? e9 : a9;
        }
    }

    public static final java.lang.Object a(f0.x xVar, v7.InterfaceC3351c interfaceC3351c) {
        return xVar.d(new f0.y.a(null), interfaceC3351c);
    }
}
