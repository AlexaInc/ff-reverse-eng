package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class f extends java.util.logging.Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final k8.f f27307a = new k8.f();

    private f() {
    }

    @Override // java.util.logging.Handler
    public void publish(java.util.logging.LogRecord record) {
        int b9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(record, "record");
        k8.C2691e c2691e = k8.C2691e.f27304a;
        java.lang.String loggerName = record.getLoggerName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(loggerName, "record.loggerName");
        b9 = k8.g.b(record);
        java.lang.String message = record.getMessage();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(message, "record.message");
        c2691e.a(loggerName, b9, message, record.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
