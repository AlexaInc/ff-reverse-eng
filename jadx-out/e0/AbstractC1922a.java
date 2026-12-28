package e0;

/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1922a {
    public static final java.io.File a(android.content.Context context, java.lang.String fileName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new java.io.File(context.getApplicationContext().getFilesDir(), "datastore/" + fileName);
    }
}
