package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract /* synthetic */ class l {

    /* renamed from: a, reason: collision with root package name */
    private static final kotlin.jvm.functions.Function1 f3870a = R7.l.b.f3873b;

    /* renamed from: b, reason: collision with root package name */
    private static final kotlin.jvm.functions.Function2 f3871b = R7.l.a.f3872b;

    static final class a extends G7.n implements kotlin.jvm.functions.Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final R7.l.a f3872b = new R7.l.a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Boolean invoke(java.lang.Object obj, java.lang.Object obj2) {
            return java.lang.Boolean.valueOf(kotlin.jvm.internal.Intrinsics.a(obj, obj2));
        }
    }

    public static final R7.e a(R7.e eVar) {
        return eVar instanceof R7.v ? eVar : b(eVar, f3870a, f3871b);
    }

    private static final R7.e b(R7.e eVar, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        if (eVar instanceof R7.d) {
            R7.d dVar = (R7.d) eVar;
            if (dVar.f3854b == function1 && dVar.f3855c == function2) {
                return eVar;
            }
        }
        return new R7.d(eVar, function1, function2);
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final R7.l.b f3873b = new R7.l.b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final java.lang.Object invoke(java.lang.Object obj) {
            return obj;
        }
    }
}
