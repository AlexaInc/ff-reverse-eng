package b;

/* renamed from: b.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0885b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f11837a = "_COROUTINE";

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.StackTraceElement b(java.lang.Throwable th, java.lang.String str) {
        java.lang.StackTraceElement stackTraceElement = th.getStackTrace()[0];
        return new java.lang.StackTraceElement(f11837a + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + str, "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }
}
