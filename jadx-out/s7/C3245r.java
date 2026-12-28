package s7;

/* renamed from: s7.r, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3245r implements s7.InterfaceC3236i, java.io.Serializable {

    /* renamed from: d, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final s7.C3245r.a f30733d = new s7.C3245r.a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f30734e = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(s7.C3245r.class, java.lang.Object.class, "b");

    /* renamed from: a, reason: collision with root package name */
    private volatile kotlin.jvm.functions.Function0 f30735a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.Object f30736b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f30737c;

    /* renamed from: s7.r$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3245r(kotlin.jvm.functions.Function0 initializer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f30735a = initializer;
        s7.C3249v c3249v = s7.C3249v.f30744a;
        this.f30736b = c3249v;
        this.f30737c = c3249v;
    }

    private final java.lang.Object writeReplace() {
        return new s7.C3231d(getValue());
    }

    @Override // s7.InterfaceC3236i
    public java.lang.Object getValue() {
        java.lang.Object obj = this.f30736b;
        s7.C3249v c3249v = s7.C3249v.f30744a;
        if (obj != c3249v) {
            return obj;
        }
        kotlin.jvm.functions.Function0 function0 = this.f30735a;
        if (function0 != null) {
            java.lang.Object invoke = function0.invoke();
            if (androidx.concurrent.futures.b.a(f30734e, this, c3249v, invoke)) {
                this.f30735a = null;
                return invoke;
            }
        }
        return this.f30736b;
    }

    @Override // s7.InterfaceC3236i
    public boolean isInitialized() {
        return this.f30736b != s7.C3249v.f30744a;
    }

    public java.lang.String toString() {
        return isInitialized() ? java.lang.String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
