package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class E extends kotlin.coroutines.a implements kotlin.coroutines.d {

    /* renamed from: b, reason: collision with root package name */
    public static final O7.E.a f3084b = new O7.E.a(null);

    public static final class a extends kotlin.coroutines.b {

        /* renamed from: O7.E$a$a, reason: collision with other inner class name */
        static final class C0056a extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final O7.E.a.C0056a f3085b = new O7.E.a.C0056a();

            C0056a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final O7.E invoke(kotlin.coroutines.CoroutineContext.Element element) {
                if (element instanceof O7.E) {
                    return (O7.E) element;
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(kotlin.coroutines.d.f27365D, O7.E.a.C0056a.f3085b);
        }
    }

    public E() {
        super(kotlin.coroutines.d.f27365D);
    }

    @Override // kotlin.coroutines.d
    public final void C(v7.InterfaceC3351c interfaceC3351c) {
        kotlin.jvm.internal.Intrinsics.d(interfaceC3351c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((T7.C0645k) interfaceC3351c).s();
    }

    public O7.E P(int i9) {
        T7.AbstractC0649o.a(i9);
        return new T7.C0648n(this, i9);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b bVar) {
        return kotlin.coroutines.d.a.a(this, bVar);
    }

    @Override // kotlin.coroutines.d
    public final v7.InterfaceC3351c n(v7.InterfaceC3351c interfaceC3351c) {
        return new T7.C0645k(this, interfaceC3351c);
    }

    public abstract void o(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable);

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b bVar) {
        return kotlin.coroutines.d.a.b(this, bVar);
    }

    public void s(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        o(coroutineContext, runnable);
    }

    public boolean t(kotlin.coroutines.CoroutineContext coroutineContext) {
        return true;
    }

    public java.lang.String toString() {
        return O7.L.a(this) + '@' + O7.L.b(this);
    }
}
