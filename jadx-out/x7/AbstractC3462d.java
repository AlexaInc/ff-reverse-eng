package x7;

/* renamed from: x7.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3462d extends x7.AbstractC3459a {
    private final kotlin.coroutines.CoroutineContext _context;
    private transient v7.InterfaceC3351c<java.lang.Object> intercepted;

    public AbstractC3462d(v7.InterfaceC3351c interfaceC3351c, kotlin.coroutines.CoroutineContext coroutineContext) {
        super(interfaceC3351c);
        this._context = coroutineContext;
    }

    @Override // v7.InterfaceC3351c
    @org.jetbrains.annotations.NotNull
    public kotlin.coroutines.CoroutineContext getContext() {
        kotlin.coroutines.CoroutineContext coroutineContext = this._context;
        kotlin.jvm.internal.Intrinsics.c(coroutineContext);
        return coroutineContext;
    }

    @org.jetbrains.annotations.NotNull
    public final v7.InterfaceC3351c<java.lang.Object> intercepted() {
        v7.InterfaceC3351c interfaceC3351c = this.intercepted;
        if (interfaceC3351c == null) {
            kotlin.coroutines.d dVar = (kotlin.coroutines.d) getContext().b(kotlin.coroutines.d.f27365D);
            if (dVar == null || (interfaceC3351c = dVar.n(this)) == null) {
                interfaceC3351c = this;
            }
            this.intercepted = interfaceC3351c;
        }
        return interfaceC3351c;
    }

    @Override // x7.AbstractC3459a
    protected void releaseIntercepted() {
        v7.InterfaceC3351c<java.lang.Object> interfaceC3351c = this.intercepted;
        if (interfaceC3351c != null && interfaceC3351c != this) {
            kotlin.coroutines.CoroutineContext.Element b9 = getContext().b(kotlin.coroutines.d.f27365D);
            kotlin.jvm.internal.Intrinsics.c(b9);
            ((kotlin.coroutines.d) b9).C(interfaceC3351c);
        }
        this.intercepted = x7.C3461c.f32765a;
    }

    public AbstractC3462d(v7.InterfaceC3351c interfaceC3351c) {
        this(interfaceC3351c, interfaceC3351c != null ? interfaceC3351c.getContext() : null);
    }
}
