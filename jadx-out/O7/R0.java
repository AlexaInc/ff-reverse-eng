package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class R0 implements kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext.b {

    /* renamed from: a, reason: collision with root package name */
    public static final O7.R0 f3107a = new O7.R0();

    private R0() {
    }

    @Override // kotlin.coroutines.CoroutineContext
    public java.lang.Object G(java.lang.Object obj, kotlin.jvm.functions.Function2 function2) {
        return kotlin.coroutines.CoroutineContext.Element.a.a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b bVar) {
        return kotlin.coroutines.CoroutineContext.Element.a.b(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext h(kotlin.coroutines.CoroutineContext coroutineContext) {
        return kotlin.coroutines.CoroutineContext.Element.a.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b bVar) {
        return kotlin.coroutines.CoroutineContext.Element.a.c(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public kotlin.coroutines.CoroutineContext.b getKey() {
        return this;
    }
}
