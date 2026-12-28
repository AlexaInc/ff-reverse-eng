package G0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final G0.d f1082a = new G0.d();

    private d() {
    }

    public static final java.io.File a(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File noBackupFilesDir = context.getNoBackupFilesDir();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
