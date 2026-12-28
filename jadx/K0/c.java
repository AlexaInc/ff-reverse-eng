package K0;

import android.os.Trace;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class c {
    public static void a(String str, int i5) {
        Trace.beginAsyncSection(str, i5);
    }

    public static void b(String str, int i5) {
        Trace.endAsyncSection(str, i5);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
