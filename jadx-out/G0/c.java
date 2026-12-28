package G0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final G0.c f1081a = new G0.c();

    private c() {
    }

    public static final android.net.Uri a(android.database.Cursor cursor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cursor, "cursor");
        android.net.Uri notificationUri = cursor.getNotificationUri();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(notificationUri, "cursor.notificationUri");
        return notificationUri;
    }

    public static final boolean b(android.app.ActivityManager activityManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityManager, "activityManager");
        return activityManager.isLowRamDevice();
    }
}
