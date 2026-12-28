package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class I implements java.lang.Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public volatile java.lang.Thread.UncaughtExceptionHandler f1121a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f1122b;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
        try {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("FATAL EXCEPTION [" + thread.getName() + "]\n");
            sb.append("Unity version     : 2018.4.12f1\n");
            sb.append("Device model      : " + android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL + "\n");
            java.lang.String str = android.os.Build.FINGERPRINT;
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder("Device fingerprint: ");
            sb2.append(str);
            sb2.append("\n");
            sb.append(sb2.toString());
            sb.append("CPU supported ABI : " + java.util.Arrays.toString(android.os.Build.SUPPORTED_ABIS) + "\n");
            sb.append("Build Type        : Release\nScripting Backend : IL2CPP\n");
            sb.append("Libs loaded from  : " + this.f1122b + "\n");
            sb.append("Strip Engine Code : " + java.lang.Boolean.FALSE + "\n");
            java.lang.Error error = new java.lang.Error(sb.toString());
            error.setStackTrace(new java.lang.StackTraceElement[0]);
            error.initCause(th);
            this.f1121a.uncaughtException(thread, error);
        } catch (java.lang.Throwable unused) {
            this.f1121a.uncaughtException(thread, th);
        }
    }
}
