package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class y {

    static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function1 f4676b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f4677c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlin.coroutines.CoroutineContext f4678d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.functions.Function1 function1, java.lang.Object obj, kotlin.coroutines.CoroutineContext coroutineContext) {
            super(1);
            this.f4676b = function1;
            this.f4677c = obj;
            this.f4678d = coroutineContext;
        }

        public final void a(java.lang.Throwable th) {
            T7.y.b(this.f4676b, this.f4677c, this.f4678d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.lang.Throwable) obj);
            return kotlin.Unit.f27331a;
        }
    }

    public static final kotlin.jvm.functions.Function1 a(kotlin.jvm.functions.Function1 function1, java.lang.Object obj, kotlin.coroutines.CoroutineContext coroutineContext) {
        return new T7.y.a(function1, obj, coroutineContext);
    }

    public static final void b(kotlin.jvm.functions.Function1 function1, java.lang.Object obj, kotlin.coroutines.CoroutineContext coroutineContext) {
        T7.P c9 = c(function1, obj, null);
        if (c9 != null) {
            O7.G.a(coroutineContext, c9);
        }
    }

    public static final T7.P c(kotlin.jvm.functions.Function1 function1, java.lang.Object obj, T7.P p9) {
        try {
            function1.invoke(obj);
            return p9;
        } catch (java.lang.Throwable th) {
            if (p9 != null && p9.getCause() != th) {
                s7.AbstractC3228a.a(p9, th);
                return p9;
            }
            return new T7.P("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ T7.P d(kotlin.jvm.functions.Function1 function1, java.lang.Object obj, T7.P p9, int i9, java.lang.Object obj2) {
        if ((i9 & 2) != 0) {
            p9 = null;
        }
        return c(function1, obj, p9);
    }
}
