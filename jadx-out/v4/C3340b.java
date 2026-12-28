package v4;

/* renamed from: v4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3340b extends java.lang.IllegalStateException {
    private C3340b(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
    }

    public static java.lang.IllegalStateException a(com.google.android.gms.tasks.Task task) {
        if (!task.isComplete()) {
            return new java.lang.IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        java.lang.Exception exception = task.getException();
        return new v4.C3340b("Complete with: ".concat(exception != null ? "failure" : task.isSuccessful() ? "result ".concat(java.lang.String.valueOf(task.getResult())) : task.isCanceled() ? "cancellation" : "unknown issue"), exception);
    }
}
