package s7;

/* renamed from: s7.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3246s implements s7.InterfaceC3236i, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private kotlin.jvm.functions.Function0 f30738a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.Object f30739b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f30740c;

    public C3246s(kotlin.jvm.functions.Function0 initializer, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f30738a = initializer;
        this.f30739b = s7.C3249v.f30744a;
        this.f30740c = obj == null ? this : obj;
    }

    private final java.lang.Object writeReplace() {
        return new s7.C3231d(getValue());
    }

    @Override // s7.InterfaceC3236i
    public java.lang.Object getValue() {
        java.lang.Object obj;
        java.lang.Object obj2 = this.f30739b;
        s7.C3249v c3249v = s7.C3249v.f30744a;
        if (obj2 != c3249v) {
            return obj2;
        }
        synchronized (this.f30740c) {
            obj = this.f30739b;
            if (obj == c3249v) {
                kotlin.jvm.functions.Function0 function0 = this.f30738a;
                kotlin.jvm.internal.Intrinsics.c(function0);
                obj = function0.invoke();
                this.f30739b = obj;
                this.f30738a = null;
            }
        }
        return obj;
    }

    @Override // s7.InterfaceC3236i
    public boolean isInitialized() {
        return this.f30739b != s7.C3249v.f30744a;
    }

    public java.lang.String toString() {
        return isInitialized() ? java.lang.String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C3246s(kotlin.jvm.functions.Function0 function0, java.lang.Object obj, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i9 & 2) != 0 ? null : obj);
    }
}
