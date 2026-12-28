package k0;

/* renamed from: k0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC2376b {
    private static void a(java.lang.AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                S.g.a(autoCloseable);
            } catch (java.lang.RuntimeException e9) {
                throw e9;
            } catch (java.lang.Exception unused) {
            }
        }
    }

    public static java.lang.String b(android.content.Context context, android.net.Uri uri) {
        return e(context, uri, "_display_name", null);
    }

    private static java.lang.String c(android.content.Context context, android.net.Uri uri) {
        return e(context, uri, "mime_type", null);
    }

    public static boolean d(android.content.Context context, android.net.Uri uri) {
        java.lang.String c9 = c(context, uri);
        return ("vnd.android.document/directory".equals(c9) || android.text.TextUtils.isEmpty(c9)) ? false : true;
    }

    private static java.lang.String e(android.content.Context context, android.net.Uri uri, java.lang.String str, java.lang.String str2) {
        android.content.ContentResolver contentResolver = context.getContentResolver();
        android.database.Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(uri, new java.lang.String[]{str}, null, null, null);
                if (!cursor.moveToFirst() || cursor.isNull(0)) {
                    a(cursor);
                    return str2;
                }
                java.lang.String string = cursor.getString(0);
                a(cursor);
                return string;
            } catch (java.lang.Exception e9) {
                android.util.Log.w("DocumentFile", "Failed query: " + e9);
                a(cursor);
                return str2;
            }
        } catch (java.lang.Throwable th) {
            a(cursor);
            throw th;
        }
    }
}
