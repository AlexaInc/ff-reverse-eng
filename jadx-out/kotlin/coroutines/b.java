package kotlin.coroutines;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b implements kotlin.coroutines.CoroutineContext.b {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f27359a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext.b f27360b;

    public b(kotlin.coroutines.CoroutineContext.b baseKey, kotlin.jvm.functions.Function1 safeCast) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        this.f27359a = safeCast;
        this.f27360b = baseKey instanceof kotlin.coroutines.b ? ((kotlin.coroutines.b) baseKey).f27360b : baseKey;
    }

    public final boolean a(kotlin.coroutines.CoroutineContext.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return key == this || this.f27360b == key;
    }

    public final kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.Element element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        return (kotlin.coroutines.CoroutineContext.Element) this.f27359a.invoke(element);
    }
}
