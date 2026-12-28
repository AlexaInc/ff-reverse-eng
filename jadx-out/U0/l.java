package U0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f4746a;

    static final class a extends x7.l implements kotlin.jvm.functions.Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f4747a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ U0.k f4748b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Y0.w f4749c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ U0.f f4750d;

        /* renamed from: U0.l$a$a, reason: collision with other inner class name */
        static final class C0102a implements R7.f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ U0.f f4751a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Y0.w f4752b;

            C0102a(U0.f fVar, Y0.w wVar) {
                this.f4751a = fVar;
                this.f4752b = wVar;
            }

            @Override // R7.f
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object e(U0.b bVar, v7.InterfaceC3351c interfaceC3351c) {
                this.f4751a.e(this.f4752b, bVar);
                return kotlin.Unit.f27331a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(U0.k kVar, Y0.w wVar, U0.f fVar, v7.InterfaceC3351c interfaceC3351c) {
            super(2, interfaceC3351c);
            this.f4748b = kVar;
            this.f4749c = wVar;
            this.f4750d = fVar;
        }

        @Override // x7.AbstractC3459a
        public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
            return new U0.l.a(this.f4748b, this.f4749c, this.f4750d, interfaceC3351c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(O7.H h9, v7.InterfaceC3351c interfaceC3351c) {
            return ((U0.l.a) create(h9, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object e9 = w7.b.e();
            int i9 = this.f4747a;
            if (i9 == 0) {
                s7.AbstractC3244q.b(obj);
                R7.e b9 = this.f4748b.b(this.f4749c);
                U0.l.a.C0102a c0102a = new U0.l.a.C0102a(this.f4750d, this.f4749c);
                this.f4747a = 1;
                if (b9.b(c0102a, this) == e9) {
                    return e9;
                }
            } else {
                if (i9 != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.AbstractC3244q.b(obj);
            }
            return kotlin.Unit.f27331a;
        }
    }

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("WorkConstraintsTracker");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f4746a = i9;
    }

    public static final U0.d a(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Object systemService = context.getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new U0.d((android.net.ConnectivityManager) systemService, 0L, 2, null);
    }

    public static final O7.InterfaceC0550r0 c(U0.k kVar, Y0.w spec, O7.E dispatcher, U0.f listener) {
        O7.InterfaceC0550r0 d9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kVar, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(spec, "spec");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        d9 = O7.AbstractC0532i.d(O7.I.a(dispatcher), null, null, new U0.l.a(kVar, spec, listener, null), 3, null);
        return d9;
    }
}
