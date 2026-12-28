package k0;

import S.g;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* renamed from: k0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1676b {
    private static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                g.a(autoCloseable);
            } catch (RuntimeException e5) {
                throw e5;
            } catch (Exception unused) {
            }
        }
    }

    public static String b(Context context, Uri uri) {
        return e(context, uri, "_display_name", null);
    }

    private static String c(Context context, Uri uri) {
        return e(context, uri, "mime_type", null);
    }

    public static boolean d(Context context, Uri uri) {
        String c5 = c(context, uri);
        return ("vnd.android.document/directory".equals(c5) || TextUtils.isEmpty(c5)) ? false : true;
    }

    private static String e(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(uri, new String[]{str}, null, null, null);
                if (!cursor.moveToFirst() || cursor.isNull(0)) {
                    a(cursor);
                    return str2;
                }
                String string = cursor.getString(0);
                a(cursor);
                return string;
            } catch (Exception e5) {
                Log.w("DocumentFile", "Failed query: " + e5);
                a(cursor);
                return str2;
            }
        } catch (Throwable th) {
            a(cursor);
            throw th;
        }
    }
}
