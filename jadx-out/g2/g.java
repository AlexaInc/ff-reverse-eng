package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g extends java.lang.RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(java.lang.Exception e9) {
        super("An exception was thrown by an Executor", e9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e9, "e");
    }
}
