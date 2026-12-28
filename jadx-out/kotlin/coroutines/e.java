package kotlin.coroutines;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e implements kotlin.coroutines.CoroutineContext, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.coroutines.e f27367a = new kotlin.coroutines.e();
    private static final long serialVersionUID = 0;

    private e() {
    }

    private final java.lang.Object readResolve() {
        return f27367a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public java.lang.Object G(java.lang.Object obj, kotlin.jvm.functions.Function2 operation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operation, "operation");
        return obj;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext h(kotlin.coroutines.CoroutineContext context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return context;
    }

    public int hashCode() {
        return 0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return this;
    }

    public java.lang.String toString() {
        return "EmptyCoroutineContext";
    }
}
