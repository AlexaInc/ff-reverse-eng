package K0;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class c {
    public static void a(java.lang.String str, int i9) {
        android.os.Trace.beginAsyncSection(str, i9);
    }

    public static void b(java.lang.String str, int i9) {
        android.os.Trace.endAsyncSection(str, i9);
    }

    public static boolean c() {
        return android.os.Trace.isEnabled();
    }
}
