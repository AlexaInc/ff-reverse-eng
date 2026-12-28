package h8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n extends java.io.IOException {

    /* renamed from: a, reason: collision with root package name */
    public final h8.EnumC2088b f24765a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h8.EnumC2088b errorCode) {
        super("stream was reset: " + errorCode);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f24765a = errorCode;
    }
}
