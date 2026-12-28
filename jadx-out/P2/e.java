package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {
    public static boolean a(java.io.File file) {
        java.io.File[] listFiles;
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (java.io.File file2 : listFiles) {
                if (!a(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }
}
