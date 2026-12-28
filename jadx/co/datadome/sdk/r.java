package co.datadome.sdk;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class r {

    /* renamed from: a, reason: collision with root package name */
    static AtomicBoolean f9476a = new AtomicBoolean(false);

    static void a(String str) {
        if (f9476a.get()) {
            Log.d("DataDome", str);
        }
    }
}
