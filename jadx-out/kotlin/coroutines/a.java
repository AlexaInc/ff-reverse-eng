package kotlin.coroutines;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a implements kotlin.coroutines.CoroutineContext.Element {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext.b f27358a;

    public a(kotlin.coroutines.CoroutineContext.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        this.f27358a = key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public java.lang.Object G(java.lang.Object obj, kotlin.jvm.functions.Function2 function2) {
        return kotlin.coroutines.CoroutineContext.Element.a.a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b bVar) {
        return kotlin.coroutines.CoroutineContext.Element.a.b(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public kotlin.coroutines.CoroutineContext.b getKey() {
        return this.f27358a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext h(kotlin.coroutines.CoroutineContext coroutineContext) {
        return kotlin.coroutines.CoroutineContext.Element.a.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b bVar) {
        return kotlin.coroutines.CoroutineContext.Element.a.c(this, bVar);
    }
}
