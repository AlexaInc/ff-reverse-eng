package s7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class x implements s7.InterfaceC3236i, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private kotlin.jvm.functions.Function0 f30745a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object f30746b;

    public x(kotlin.jvm.functions.Function0 initializer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f30745a = initializer;
        this.f30746b = s7.C3249v.f30744a;
    }

    private final java.lang.Object writeReplace() {
        return new s7.C3231d(getValue());
    }

    @Override // s7.InterfaceC3236i
    public java.lang.Object getValue() {
        if (this.f30746b == s7.C3249v.f30744a) {
            kotlin.jvm.functions.Function0 function0 = this.f30745a;
            kotlin.jvm.internal.Intrinsics.c(function0);
            this.f30746b = function0.invoke();
            this.f30745a = null;
        }
        return this.f30746b;
    }

    @Override // s7.InterfaceC3236i
    public boolean isInitialized() {
        return this.f30746b != s7.C3249v.f30744a;
    }

    public java.lang.String toString() {
        return isInitialized() ? java.lang.String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
