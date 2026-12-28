package Q0;

/* renamed from: Q0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0583a {

    /* renamed from: a, reason: collision with root package name */
    public static final Q0.C0583a f3457a = new Q0.C0583a();

    private C0583a() {
    }

    public final java.io.File a(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File noBackupFilesDir = context.getNoBackupFilesDir();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
