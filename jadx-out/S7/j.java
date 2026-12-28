package S7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class j implements kotlin.coroutines.CoroutineContext {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Throwable f4243a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ kotlin.coroutines.CoroutineContext f4244b;

    public j(java.lang.Throwable th, kotlin.coroutines.CoroutineContext coroutineContext) {
        this.f4243a = th;
        this.f4244b = coroutineContext;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public java.lang.Object G(java.lang.Object obj, kotlin.jvm.functions.Function2 function2) {
        return this.f4244b.G(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b bVar) {
        return this.f4244b.b(bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext h(kotlin.coroutines.CoroutineContext coroutineContext) {
        return this.f4244b.h(coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b bVar) {
        return this.f4244b.r(bVar);
    }
}
