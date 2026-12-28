package p7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f {
    public static android.net.Uri a(java.lang.String str, android.content.Context context) {
        android.content.ContentResolver contentResolver = context.getContentResolver();
        android.net.Uri uri = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        android.database.Cursor query = contentResolver.query(uri, new java.lang.String[]{"_id"}, "_data=?", new java.lang.String[]{str}, null);
        if (query == null || !query.moveToFirst()) {
            return null;
        }
        return android.content.ContentUris.withAppendedId(uri, query.getLong(0));
    }

    public static java.lang.String b(android.content.Context context, android.net.Uri uri) {
        android.database.Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new java.lang.String[]{"_data"}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                java.lang.String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                cursor.close();
                return string;
            }
            if (cursor == null) {
                return "";
            }
            cursor.close();
            return "";
        } finally {
        }
    }
}
