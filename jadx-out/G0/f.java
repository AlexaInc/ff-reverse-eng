package G0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final G0.f f1084a = new G0.f();

    private f() {
    }

    public static final java.util.List a(android.database.Cursor cursor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cursor, "cursor");
        java.util.List<android.net.Uri> notificationUris = cursor.getNotificationUris();
        kotlin.jvm.internal.Intrinsics.c(notificationUris);
        return notificationUris;
    }

    public static final void b(android.database.Cursor cursor, android.content.ContentResolver cr, java.util.List uris) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cursor, "cursor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cr, "cr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uris, "uris");
        cursor.setNotificationUris(cr, uris);
    }
}
