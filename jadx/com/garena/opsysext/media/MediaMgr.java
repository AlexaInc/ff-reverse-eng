package com.garena.opsysext.media;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.garena.opsysext.media.MediaMgr;
import com.unity3d.player.UnityPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MediaMgr {
    private static final String LOG_TAG = "MediaMgr";
    private static IMediaMgrCallback _Callback;
    private static ThreadPoolExecutor _Executor = new ThreadPoolExecutor(0, 4, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static /* synthetic */ void a(String str, long j5) {
        String message;
        boolean z5 = false;
        try {
            Activity activity = UnityPlayer.currentActivity;
            if (activity == null) {
                message = "UnityPlayer.currentActivity is null";
            } else {
                Cursor query = activity.getContentResolver().query(Uri.parse(str), null, null, null, null);
                if (query != null) {
                    z5 = query.moveToFirst();
                    query.close();
                }
                message = "";
            }
        } catch (Exception e5) {
            Log.w(LOG_TAG, "isImageInAlbum: " + str, e5);
            message = e5.getMessage();
        }
        String str2 = message;
        boolean z6 = z5;
        IMediaMgrCallback iMediaMgrCallback = _Callback;
        if (iMediaMgrCallback != null) {
            iMediaMgrCallback.onIsImageInAlbumResult(j5, str, z6, str2);
        }
    }

    public static /* synthetic */ void b(String str, long j5) {
        String message;
        String str2 = "";
        try {
            Activity activity = UnityPlayer.currentActivity;
            if (activity == null) {
                message = "UnityPlayer.currentActivity is null";
            } else {
                ContentResolver contentResolver = activity.getContentResolver();
                Uri parse = Uri.parse(str);
                String filePathFromUri = getFilePathFromUri(contentResolver, parse);
                if (filePathFromUri == null || !new File(filePathFromUri).exists()) {
                    InputStream openInputStream = contentResolver.openInputStream(parse);
                    if (openInputStream != null) {
                        String uuid = UUID.randomUUID().toString();
                        File file = new File(UnityPlayer.currentActivity.getCacheDir(), uuid + ".tmp");
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = openInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, read);
                            }
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        openInputStream.close();
                        str2 = file.getAbsolutePath();
                        message = "";
                    } else {
                        message = "InputStream is null";
                    }
                } else {
                    message = "";
                    str2 = filePathFromUri;
                }
            }
        } catch (Exception e5) {
            Log.w(LOG_TAG, "loadImageFromAlbum: " + str, e5);
            message = e5.getMessage();
        }
        String str3 = message;
        String str4 = str2;
        IMediaMgrCallback iMediaMgrCallback = _Callback;
        if (iMediaMgrCallback != null) {
            iMediaMgrCallback.onLoadImageFromAlbumResult(j5, str, str4, str3);
        }
    }

    public static /* synthetic */ void c(String[] strArr, long j5) {
        if (strArr == null) {
            IMediaMgrCallback iMediaMgrCallback = _Callback;
            if (iMediaMgrCallback != null) {
                iMediaMgrCallback.onQueryImagesInAlbumResult(j5, "identifiers is null", 0, null, null, null, null, null, null);
                return;
            }
            return;
        }
        int length = strArr.length;
        String[] strArr2 = new String[length];
        long[] jArr = new long[length];
        long[] jArr2 = new long[length];
        long[] jArr3 = new long[length];
        String[] strArr3 = new String[length];
        String[] strArr4 = new String[length];
        for (int i5 = 0; i5 < length; i5++) {
            strArr2[i5] = "";
            jArr[i5] = -1;
            jArr2[i5] = -1;
            jArr3[i5] = -1;
            strArr3[i5] = "";
            strArr4[i5] = "";
            try {
                Cursor query = UnityPlayer.currentActivity.getContentResolver().query(Uri.parse(strArr[i5]), null, null, null, null);
                if (query != null && query.moveToFirst()) {
                    strArr2[i5] = cursorGetString_Safe(query, "_display_name");
                    jArr[i5] = cursorGetLong_Safe(query, "_size", -1L);
                    jArr2[i5] = cursorGetLong_Safe(query, "date_added", -1L);
                    jArr3[i5] = cursorGetLong_Safe(query, "date_modified", -1L);
                    strArr3[i5] = cursorGetString_Safe(query, "mime_type");
                    strArr4[i5] = cursorGetString_Safe(query, "description");
                    long j6 = jArr2[i5];
                    if (j6 > 0) {
                        jArr2[i5] = j6 * 1000;
                    }
                    long j7 = jArr3[i5];
                    if (j7 > 0) {
                        jArr3[i5] = j7 * 1000;
                    }
                    query.close();
                }
            } catch (Exception e5) {
                Log.w(LOG_TAG, "queryImagesInAlbum: " + strArr[i5], e5);
            }
        }
        IMediaMgrCallback iMediaMgrCallback2 = _Callback;
        if (iMediaMgrCallback2 != null) {
            iMediaMgrCallback2.onQueryImagesInAlbumResult(j5, "", length, strArr2, jArr, jArr2, jArr3, strArr3, strArr4);
        }
    }

    private static long cursorGetLong_Safe(Cursor cursor, String str, long j5) {
        int columnIndex;
        return (cursor == null || str == null || (columnIndex = cursor.getColumnIndex(str)) < 0) ? j5 : cursor.getLong(columnIndex);
    }

    private static String cursorGetString_Safe(Cursor cursor, String str) {
        int columnIndex;
        return (cursor == null || str == null || (columnIndex = cursor.getColumnIndex(str)) < 0) ? "" : cursor.getString(columnIndex);
    }

    public static /* synthetic */ void d(byte[] bArr, long j5, String str, String str2) {
        String insertImage;
        try {
            if (UnityPlayer.currentActivity == null) {
                Log.w(LOG_TAG, "saveImageToAlbum: UnityPlayer.currentActivity is null!!!");
                return;
            }
            if (bArr != null && bArr.length != 0) {
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/png");
                    contentValues.put("relative_path", "DCIM/FreeFire");
                    Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                    openOutputStream.write(bArr);
                    openOutputStream.flush();
                    openOutputStream.close();
                    insertImage = insert.toString();
                } else {
                    insertImage = MediaStore.Images.Media.insertImage(UnityPlayer.currentActivity.getContentResolver(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str, str2);
                }
                IMediaMgrCallback iMediaMgrCallback = _Callback;
                if (iMediaMgrCallback != null) {
                    iMediaMgrCallback.onSaveImageToAlbumResult(j5, insertImage, "");
                    return;
                }
                return;
            }
            IMediaMgrCallback iMediaMgrCallback2 = _Callback;
            if (iMediaMgrCallback2 != null) {
                iMediaMgrCallback2.onSaveImageToAlbumResult(j5, "", "data is null or empty");
            }
        } catch (Exception e5) {
            Log.w(LOG_TAG, "saveImageToAlbum", e5);
            IMediaMgrCallback iMediaMgrCallback3 = _Callback;
            if (iMediaMgrCallback3 != null) {
                iMediaMgrCallback3.onSaveImageToAlbumResult(j5, "", e5.getMessage());
            }
        }
    }

    public static void deleteImagesFromAlbum(final long j5, final String[] strArr) {
        _Executor.execute(new Runnable() { // from class: T2.b
            @Override // java.lang.Runnable
            public final void run() {
                MediaMgr.e(strArr, j5);
            }
        });
    }

    public static /* synthetic */ void e(String[] strArr, long j5) {
        String str;
        boolean[] zArr = strArr != null ? new boolean[strArr.length] : null;
        Activity activity = UnityPlayer.currentActivity;
        if (activity == null) {
            str = "UnityPlayer.currentActivity is null";
        } else {
            ContentResolver contentResolver = activity.getContentResolver();
            String str2 = "";
            if (strArr != null) {
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    String str3 = strArr[i5];
                    try {
                        zArr[i5] = contentResolver.delete(Uri.parse(str3), null, null) > 0;
                    } catch (Exception e5) {
                        Log.w(LOG_TAG, "deleteImagesFromAlbum: " + str3, e5);
                        str2 = e5.getMessage();
                        zArr[i5] = false;
                    }
                }
            }
            str = str2;
        }
        IMediaMgrCallback iMediaMgrCallback = _Callback;
        if (iMediaMgrCallback != null) {
            iMediaMgrCallback.onDeleteImagesFromAlbumResult(j5, str, zArr);
        }
    }

    public static /* synthetic */ void f(String str, long j5, String str2, String str3) {
        String insertImage;
        if (UnityPlayer.currentActivity == null) {
            Log.w(LOG_TAG, "saveImageFileToAlbum: UnityPlayer.currentActivity is null!!!");
            return;
        }
        if (str == null || str.isEmpty()) {
            IMediaMgrCallback iMediaMgrCallback = _Callback;
            if (iMediaMgrCallback != null) {
                iMediaMgrCallback.onSaveImageToAlbumResult(j5, "", "filePath is null or empty");
                return;
            }
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                File file = new File(str);
                if (!file.exists()) {
                    IMediaMgrCallback iMediaMgrCallback2 = _Callback;
                    if (iMediaMgrCallback2 != null) {
                        iMediaMgrCallback2.onSaveImageToAlbumResult(j5, "", "file not exists");
                        return;
                    }
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str2);
                contentValues.put("mime_type", "image/png");
                contentValues.put("relative_path", "DCIM/FreeFire");
                Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                openOutputStream.write(bArr);
                openOutputStream.flush();
                openOutputStream.close();
                insertImage = insert.toString();
            } else {
                Bitmap decodeFile = BitmapFactory.decodeFile(str);
                if (decodeFile == null) {
                    IMediaMgrCallback iMediaMgrCallback3 = _Callback;
                    if (iMediaMgrCallback3 != null) {
                        iMediaMgrCallback3.onSaveImageToAlbumResult(j5, "", "bitmap is null");
                        return;
                    }
                    return;
                }
                insertImage = MediaStore.Images.Media.insertImage(UnityPlayer.currentActivity.getContentResolver(), decodeFile, str2, str3);
            }
            IMediaMgrCallback iMediaMgrCallback4 = _Callback;
            if (iMediaMgrCallback4 != null) {
                iMediaMgrCallback4.onSaveImageToAlbumResult(j5, insertImage, "");
            }
        } catch (Exception e5) {
            Log.w(LOG_TAG, "saveImageToAlbum: " + str, e5);
            IMediaMgrCallback iMediaMgrCallback5 = _Callback;
            if (iMediaMgrCallback5 != null) {
                iMediaMgrCallback5.onSaveImageToAlbumResult(j5, "", e5.getMessage());
            }
        }
    }

    private static String getFilePathFromUri(ContentResolver contentResolver, Uri uri) {
        try {
            Cursor query = contentResolver.query(uri, new String[]{"_data"}, null, null, null);
            if (query == null || !query.moveToFirst()) {
                return null;
            }
            String string = query.getString(query.getColumnIndex("_data"));
            query.close();
            return string;
        } catch (Exception e5) {
            Log.w(LOG_TAG, "getFilePathFromUri", e5);
            return null;
        }
    }

    public static void isImageInAlbum(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: T2.a
            @Override // java.lang.Runnable
            public final void run() {
                MediaMgr.a(str, j5);
            }
        });
    }

    public static void loadImageFromAlbum(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: T2.f
            @Override // java.lang.Runnable
            public final void run() {
                MediaMgr.b(str, j5);
            }
        });
    }

    public static void queryImagesInAlbum(final long j5, final String[] strArr) {
        _Executor.execute(new Runnable() { // from class: T2.c
            @Override // java.lang.Runnable
            public final void run() {
                MediaMgr.c(strArr, j5);
            }
        });
    }

    public static void saveImageFileToAlbum(final long j5, final String str, final String str2, final String str3) {
        _Executor.execute(new Runnable() { // from class: T2.d
            @Override // java.lang.Runnable
            public final void run() {
                MediaMgr.f(str, j5, str2, str3);
            }
        });
    }

    public static void saveImageToAlbum(final long j5, final byte[] bArr, final String str, final String str2) {
        _Executor.execute(new Runnable() { // from class: T2.e
            @Override // java.lang.Runnable
            public final void run() {
                MediaMgr.d(bArr, j5, str, str2);
            }
        });
    }

    public static void setCallback(IMediaMgrCallback iMediaMgrCallback) {
        _Callback = iMediaMgrCallback;
    }
}
