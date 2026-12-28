package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class s {
    private s() {
    }

    public static java.io.File a(java.lang.String str, java.lang.String str2) {
        java.io.File file = new java.io.File(str);
        if (!file.exists() && !file.mkdirs()) {
            throw new java.io.IOException("can't create" + file.getAbsolutePath());
        }
        java.io.File file2 = new java.io.File(str, str2);
        if (file2.exists() && !file2.delete()) {
            throw new java.io.IOException("can't delete " + file2.getAbsolutePath());
        }
        if (file2.createNewFile()) {
            return file2;
        }
        throw new java.io.IOException("can't create" + file2.getAbsolutePath());
    }

    public static android.net.Uri b(android.content.Context context, java.io.File file) {
        return androidx.core.content.d.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
    }
}
