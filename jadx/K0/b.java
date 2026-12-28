package K0;

import android.os.Trace;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class b {
    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
