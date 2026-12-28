package z3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f24126a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f24127b;

    /* renamed from: c, reason: collision with root package name */
    private static String f24128c;

    /* renamed from: d, reason: collision with root package name */
    private static int f24129d;

    public static int a(Context context) {
        b(context);
        return f24129d;
    }

    private static void b(Context context) {
        Bundle bundle;
        synchronized (f24126a) {
            try {
                if (f24127b) {
                    return;
                }
                f24127b = true;
                try {
                    bundle = I3.e.a(context).c(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e5) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e5);
                }
                if (bundle == null) {
                    return;
                }
                f24128c = bundle.getString("com.google.app.id");
                f24129d = bundle.getInt("com.google.android.gms.version");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
