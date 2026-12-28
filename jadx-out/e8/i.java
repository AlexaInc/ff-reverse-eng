package e8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i extends java.lang.RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.IOException f23638a;

    /* renamed from: b, reason: collision with root package name */
    private java.io.IOException f23639b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(java.io.IOException firstConnectException) {
        super(firstConnectException);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firstConnectException, "firstConnectException");
        this.f23638a = firstConnectException;
        this.f23639b = firstConnectException;
    }

    public final void a(java.io.IOException e9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e9, "e");
        s7.AbstractC3228a.a(this.f23638a, e9);
        this.f23639b = e9;
    }

    public final java.io.IOException b() {
        return this.f23638a;
    }

    public final java.io.IOException c() {
        return this.f23639b;
    }
}
